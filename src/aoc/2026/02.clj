(ns aoc.2026.02
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def pattern "roygbv")

(defn sum-hops [input within acc]
  (if (empty? input)
    acc
    (let [i (+ 1 (str/index-of (subs within 1) (first input)))]
      (sum-hops (subs input 1) (subs within i) (+ acc i)))))

(defn part-1 [input]
  (sum-hops (str/trimr input)
            (str/join (take (count input) (repeat pattern)))
            0))

(defn part-2 [input]
  (let [letters (-> (str/trimr input)
                    (frequencies))
        new-input (str/join
                   (concat (repeat (get letters \r 0) "r")
                           (repeat (get letters \v 0) "v")
                           (repeat (get letters \b 0) "b")
                           (repeat (get letters \g 0) "g")
                           (repeat (get letters \y 0) "y")
                           (repeat (get letters \o 0) "o")))]
    (sum-hops (str/trimr new-input)
              (str/join (take (count input) (repeat pattern)))
              0)))

(defn run [& _]
  (let [data (-> "2026/02.txt"
                 (io/resource)
                 (slurp))]
    (println "Solving 2026 day 02.")
    (println (part-1 data))
    (println (part-2 data))))

(comment
  (sum-hops "gg" (str/join (take 10 (repeat pattern))) 0)
  (println "hello")
  (subs "hellox" 1)
  (str/join (take 10 (repeat pattern)))
  (subs (str/join (take 3 (repeat pattern))) 3)
  (count "vvvvv")
  (str pattern pattern)
  (str/join (concat (repeat 3 "r") (repeat 0 "v") (repeat 1 "g")))
  (get {} :z 0)
;;
  )

