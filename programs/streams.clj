(defn memo-lambda (lam)
    (def result 42)
    (def evaluated? false)
    (lambda ()
        (cond
            evaluated? result
            (do (set! evaluated? true result (lam)) result))))

(defracro s-cons (a b) (list a (memo-lambda (lambda () b))))
;; (defn s-car (l) (car l)) // s-car === car
(defn s-cdr (l) ((car (cdr l))))
(def a '(1 2))
(def s (s-cons 3 4))

;; ones = 1 : ones
(def ones (s-cons 1 ones))

(defn s-take (n s) (cond (<= n 0) nil (cons (car s) (s-take (- n 1) (s-cdr s)))))
(defn s-map (f s) (s-cons (f (car s)) (s-map  f (s-cdr s))))
(defn s-zipwith (f a b) (s-cons (f (car a) (car b)) (s-zipwith f (s-cdr a) (s-cdr b))))
(defn s-merge (a b) (cond
                        (> (car a) (car b))
                            (s-cons (car b) (s-merge a (s-cdr b)))
                        (< (car a) (car b))
                            (s-cons (car a) (s-merge (s-cdr a) b))
                        (s-cons (car a) (s-merge (s-cdr a) (s-cdr b)))))
(defn s-filter (f s) (cond
                    (f (car s))
                        (s-cons (car s) (s-filter f (s-cdr s)))
                    (s-filter f (s-cdr s))))


(defn int-from (n) (s-cons n (int-from (+ n 1))))
(def nats (int-from 1))

(defn fibbonaci (a b) (s-cons a (fibbonaci b (+ a b))))
(def fibs1 (fibbonaci 0 1))
(def fibs2 (s-cons 0 (s-cons 1 (s-zipwith + fibs2 (s-cdr fibs2)))))

(defn s-scale (x s) (s-map (lambda (a) (* a x)) s))
(def hamming (s-cons 1 (s-merge (s-merge (s-scale 2 hamming) (s-scale 3 hamming)) (s-scale 5 hamming))))


(defn prime? (n)
    (defn iter (s)
            (cond (< n (* (car s) (car s))) true
                  (= 0 (% n (car s))) false
                  (iter (s-cdr s))))
    (iter primes-bert))
(def primes-bert (s-cons 2 (s-filter prime? (int-from 3))))