(def player-name "Hero")
(def max-hp 100)

(defn greet [name]
   (str "Welcome, " name "!"))

(print (greet player-name) "\n")

(defn take-damage [hp amount]
  (let [new-hp (- hp amount)]
    (if (neg? new-hp) 0 new-hp)))

(defn heal [hp amount max-hp]
  (min max-hp (+ hp amount)))

(print (take-damage 100 50) "\n")
(print (heal 10 50 100) "\n")