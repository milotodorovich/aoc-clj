(ns aoc.2026.03
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn corner? [x]
  (= "#" x))

(defn value [grid x y]
  (get (get grid y) x))

(defn square?
  ([grid x y dx dy]
   (and (not= 0 dx)
        (corner? (value grid x y))
        (corner? (value grid x (+ y dy)))
        (corner? (value grid (+ x dx) y))
        (corner? (value grid (+ x dx) (+ y dy)))))
  ([grid x y dx]
   (square? grid x y dx dx)))

(defn num-squares [grid x y]
  (let [rangers (range x (count grid))
        answer (->> rangers
                    (map #(square? grid x y (- % x)))
                    (filter true?)
                    count)]
    answer))

(defn part-1 [input]
  (let [lines (str/split-lines input)
        grid (mapv #(str/split % #"") lines)]
    (->> (map-indexed (fn [iy line]
                        (->> (map-indexed (fn [ix v]
                                            (if (corner? v)
                                              (num-squares grid ix iy)
                                              0)) line)
                             (apply +)))
                      grid)
         (apply +))))

(defn num-any-squares [grid x y]
  (let [range-1 (range 1 (- (count grid) x))
        range-2 (range 0 (- (count grid) y))
        answer (->> (for [r1 range-1
                          r2 range-2]
                      [r1 r2])
                    (map (fn [[dx dy]]
                           (and (corner? (value grid x y))
                                (corner? (value grid (+ x dx) (+ y dy)))
                                (corner? (value grid (- (+ x dx) dy) (+ y dx dy)))
                                (corner? (value grid (- x dy) (+ y dx))))))
                    (filter true?)
                    count)]
    answer))

(defn part-2 [input]
  (let [lines (str/split-lines input)
        grid (mapv #(str/split % #"") lines)]
    (->> (map-indexed (fn [iy line]
                        (->> (map-indexed (fn [ix v]
                                            (if (corner? v)
                                              (num-any-squares grid ix iy)
                                              0)) line)
                             (apply +)))
                      grid)
         (apply +))))

(defn run [& _]
  (let [data (-> "2026/03.txt"
                 (io/resource)
                 (slurp))]
    (println "Solving 2026 day 03.")
    (println (part-1 data))
    (println (part-2 data))))

