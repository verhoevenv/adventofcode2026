(ns adventofcode2026.day3
  (:require [clojure.string :as str]))

(defn coord-map [x]
  (->> (str/split x #"\n")
       (map-indexed
         (fn [line-idx line]
           (map-indexed
             (fn [c-idx c] [{:x c-idx :y line-idx} c])
             line))
         )
       (flatten)
       (apply hash-map))
  )

(defn generate-corners [{x :x y :y} dx dy]
  [{:x x :y y}
   {:x (+ x dx) :y (+ y dy)}
   {:x (+ x dx (- dy)) :y (+ y dy dx)}
   {:x (- x dy) :y (+ y dx)}
   ])

(defn square?
  "Does the map contain a square, starting from position, with first side along the vector (dx dy)"
  [{x :x y :y} dx dy m]
  (let [corners (generate-corners {:x x :y y} dx dy)]
    (->> corners
         (map #(get m %))
         (every? #(= \# %)))))

(defn part1
  [x]
  (let [m (coord-map x)
        map-size (long (Math/sqrt (count m)))
        squares (for [[pos _] m
                    square-size (range 1 map-size)
                    :when (square? pos square-size 0 m)]
                [pos square-size])]
    (count squares)))

(defn part2
  [x]
  (let [m (coord-map x)
        map-size (long (Math/sqrt (count m)))
        squares (for [[{x :x y :y} _] m
                      dx (range 0 (- map-size x))
                      dy (range 1 (- map-size y))
                      :when (and
                              (> (+ dx dy) 0)
                              (< (+ dx dy) map-size)
                              (square? {:x x :y y} dx dy m))]
                  [{:x x :y y} [dx dy]])]
    (count squares)))