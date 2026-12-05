(ns aoc.2026.02
  (:require [clojure.java.io :as io]
            [clojure.pprint]
            [clojure.string :as str]))

(def pattern "roygbv")

(defn sum-hops [input within acc]
  #_(clojure.pprint/pprint {:i input
                            :w within
                            :a acc})
  (if (empty? input)
    acc
    (let [i (+ 1 (str/index-of (subs within 1) (first input)))]
      (sum-hops (subs input 1) (subs within i) (+ acc i)))))

(defn part-1 [input]
  (sum-hops (str/trimr input) (str/join (take (count input) (repeat pattern))) 0))

(defn part-2 [input]
  0)

(defn run [& _]
  (let [data (-> "2026/02.txt"
                 (io/resource)
                 (slurp))]
    (println "Solving 2026 day 02.")
    (println (part-1 data))
    (println (part-2 data))))



