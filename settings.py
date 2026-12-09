class Settings:
    def __init__(self, immutable_mode, eval_iter, lazy_list):
        self.immutable_mode = immutable_mode
        self.eval_iter = eval_iter
        self.lazy_list = lazy_list


settings = Settings(immutable_mode=False, eval_iter=False, lazy_list=True)
