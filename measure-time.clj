(defn linear-work [n]
  (reduce + (range n)))

(defn quadratic-work [n] 
  (reduce + (for [i (range n) j (range n)] 1)))


;(println (time (linear-work 10000000)))
;(println (time (quadratic-work 3000)))

(println (time (linear-work 250000)))
(println (time (linear-work 500000)))
(println (time (linear-work 1000000)))

(println (time (quadratic-work 1500)))
(println (time (quadratic-work 3000)))
(println (time (quadratic-work 6000)))