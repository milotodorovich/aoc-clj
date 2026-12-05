(ns aoc.2026.01
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn solve [input sort-fn]
  (->> (str/split input #"\n")
       (map parse-long)
       (frequencies)
       (sort-by val)
       (sort-fn)
       (take 3)
       (map (fn [[k _]] k))
       (apply *)))

(defn part-1 [input]
  (solve input reverse))

(defn part-2 [input]
  (solve input identity))

(defn run [& _]
  (let [data (-> "2026/01.txt"
                 (io/resource)
                 (slurp))]
    (println "Solving 2026 day 01.")
    (println (part-1 data))
    (println (part-2 data))))


