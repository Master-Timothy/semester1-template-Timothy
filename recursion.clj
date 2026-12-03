(defn countdown [n]
  (if (<= n 0)
    (println "Liftoff!")
    (do 
      (println n)
      (countdown (- n 1)))))

(countdown 10)

(defn sum-list [items]
  (if (empty? items)
    0
    (+ (first items) (sum-list (rest items)))))

(println (sum-list '(1 2 3 4))) ;=> 10
; (sum-list '(1 2 3 4))
;    (+ 1 (sum-list '(2 3 4)))
;         (+ 2 (sum-list '(3 4)))