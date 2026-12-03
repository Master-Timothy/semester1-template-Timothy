(def enemies
  [{:name "cheese" :hp 10}
   {:name "dragon" :hp 30}
   {:name "bob" :hp 10}]
  )

(println
 (map :name enemies))
 
(println
 (filter #(< (:hp %) 50) enemies))