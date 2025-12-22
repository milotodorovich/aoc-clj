(ns aoc.2025.02
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn part-1 [input]
  (let [ranges (->> (str/split input #",")
                    (map #(str/split % #"-"))
                    (map (fn [[a b]] [(parse-long a) (parse-long b)]))
                    (mapcat #(range (first %) (inc (last %))))
                    (map str)
                    (filter #(even? (count %)))
                    (map #(split-at (/ (count %) 2) %))
                    (filter #(= (first %) (last %)))
                    (map #(apply concat %))
                    (map str/join)
                    (map parse-long)
                    (reduce +))]
    ranges))

(defn invalid? [s]
  (re-matches #"^(\w+\s*?)\1+$" s))

(defn part-2 [input]
  (let [ranges (->> (str/split input #",")
                    (map #(str/split % #"-"))
                    (map (fn [[a b]] [(parse-long a) (parse-long b)]))
                    (mapcat #(range (first %) (inc (last %))))
                    (map str)
                    (filter invalid?)
                    (map parse-long)
                    (reduce +))]
    ranges))

(defn run [& _]
  (let [data (-> "2025/02.txt"
                 (io/resource)
                 (slurp)
                 (str/trim-newline))]
    (println "Solving 2025 day 02.")
    (println (part-1 data))
    (println (part-2 data))))


