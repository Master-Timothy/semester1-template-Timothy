(def v1 [1 2 3])
(def v2 (conj v1 4))



(println v1)
(println v2)

(def big-vector (vec (range 100000)))
(time (conj big-vector 100000))


(def small-vector (vec (range 100)))
(def medium-vector (vec (range 10000)))
(def large-vector (vec (range 10000000)))

(time (conj small-vector :x))
(time (conj medium-vector :x))
(time (conj large-vector :x))