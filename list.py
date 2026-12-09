# def is_cons_list(value):
#     return callable(value)
#
#
# def cons(value, next):
#     return lambda f: f(value, next)
#
#
# fst = lambda value, next: value
# snd = lambda value, next: next
#
#
# def car(list):
#     if is_nil(list):
#         raise ValueError("car от пустого списка")
#     return list(fst)
#
#
# def cdr(list):
#     if is_nil(list):
#         raise ValueError("cdr от пустого списка")
#     return list(snd)
#
#
# nil = cons(None, None)
#
#
# def is_nil(value):
#     return value == nil
#

import errors


class LazyCDR:
    def __init__(self, v, e, f):
        self.v = v
        self.e = e
        self.f = f


class ConsList:
    def __init__(self, car, cdr):
        self.car = car
        self.cdr = cdr


def is_cons_list(value):
    return isinstance(value, ConsList)
    # return type(value) is tuple


def cons(value, next):
    return ConsList(value, next)
    # return (value, next)


def car(list):
    if is_nil(list):
        errors.raise_error_log("car от пустого списка")
    return list.car


def cdr(list):
    if is_nil(list):
        errors.raise_error_log("cdr от пустого списка")
    cdr = list.cdr
    if isinstance(cdr, LazyCDR):
        r = cdr.f(cdr.v, cdr.e)
        list.cdr = r
        return r
    return list.cdr


nil = cons(None, None)


def is_nil(value):
    return value == nil
