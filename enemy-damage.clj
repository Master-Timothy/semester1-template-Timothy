(def enemy {:name "goblin" :hp 10 :attack 3})


(defn damage-enemy [enemy amount]

  (assoc enemy :hp (- (get enemy :hp) amount)))



(println (damage-enemy enemy 4))