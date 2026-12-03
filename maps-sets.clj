(def player {:name "hero" :hp 100 :level 1})

(println (:hp player))

(println (get player :name))

(def damaged-player  (assoc player :hp 70))

(println damaged-player)
(println player)

(def seen-enemies #{"goblin" "slime"})
(println (contains? seen-enemies "goblin"))