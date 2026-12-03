; Treat a vector as a queue using rest
(def spawn-queue ["goblin" "goblin" "slime" "dragon"])

(defn queue-peek [q] (first q))
(defn queue-pop [q] (rest q))
(defn queue-push [q item] (conj q item))

(defn take-turn [q]
  (let [taker (queue-peek q)]
    (println taker "is taking turnes")
    (queue-push (queue-pop q) taker))
  )

(println (queue-push ["two" "three"] "one" ))

