import time

def time_it(func, *args):
    start = time.perf_counter()
    func(*args)
    end = time.perf_counter()
    return end - start

def linear_work(n):
    total = 0
    for i in range(n):
        total += i
    return total

def quadratic_work(n):
    total = 0 
    for i in range(n):
        for j in range(n):
            total += i
    return total

for n in [1000, 2000, 4000, 8000]:
    linear_time = time_it(linear_work, n)
    quadratic_time = time_it(quadratic_work, n)
    print(f"n={n}: linear={linear_time:.5f}s quadratic={quadratic_time:.5f}s")