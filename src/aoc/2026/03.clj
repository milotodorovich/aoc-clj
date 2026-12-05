(ns aoc.2026.03
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(defn corner? [x]
  (= "#" x))

(defn value [grid x y]
  (get (get grid y) x))

(defn square? [grid x y len]
  (and (not= 0 len)
       (corner? (value grid x y))
       (corner? (value grid x (+ y len)))
       (corner? (value grid (+ x len) y))
       (corner? (value grid (+ x len) (+ y len)))))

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

(defn part-2 [input]
  0)

(defn run [& _]
  (let [data (-> "2026/03.txt"
                 (io/resource)
                 (slurp))]
    (println "Solving 2026 day 03.")
    (println (part-1 data))
    (println (part-2 data))))

(comment

  (str/split "..#" #"")

  (square? [["#" "#"] ["#" "#"]] 0 0 1)
  (square? [["#" "#" "#"]
            ["#" "#" "#"]
            ["#" "#" "#"]] 0 0 1)

  (range 1 0)
  (range 1 1)
  (range 1 -1)
  (range 1 2)
  (range 1)

  (num-squares [["#" "#"]
                ["#" "#"]] 0 0)

  (num-squares [["#" "." "#"]
                ["." "." "."]
                ["#" "." "#"]] 0 0)

  (num-squares [["#" "." "#"]
                ["." "#" "#"]
                ["#" "#" "#"]] 1 1)

  (num-squares [["#" "#" "#"]
                ["#" "#" "."]
                ["#" "." "#"]] 0 0)

  (num-squares [["." "." "#"]
                ["." "." "."]
                ["#" "." "#"]] 0 0)

  (num-squares [["#" "#" "#"]
                ["#" "#" "#"]
                ["#" "#" "#"]] 2 2)

  (num-squares [["#" "#" "#" "#"]
                ["#" "#" "#" "#"]
                ["#" "#" "#" "#"]
                ["#" "#" "#" "#"]] 0 0)

  (part-1 "##\n##")
  (part-1 "#.#\n.##\n###")
  (apply + [0 1 0 1])

  (type [["#" "#"] ["#" "#"]])
  (type (map #(str/split % #"") ["##" "##"]))

;; Then compare these two:

  (get [:a :b] 0)
  (get (map identity [:a :b]) 0)

  (map #(- % 1) (range 1 (count [1 2 3])))

  (type (str/split "##" #""))
  ;;
  )
