(ns aoc.2026.01
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn part-1 [input]
  (->> (str/split input #"\n")
       (map parse-long)
       (frequencies)
       (sort-by val)
       (reverse)
       (take 3)
       (map (fn [[k _]] k))
       (apply *)))

(defn part-2 [input]
  0)

(defn run [& _]
  (let [data (-> "2026/01.txt"
                 (io/resource)
                 (slurp))]
    (println "Solving 2026 day 01.")
    (println (part-1 data))
    (println (part-2 data))))


