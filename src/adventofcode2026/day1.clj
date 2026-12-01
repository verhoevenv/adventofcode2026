(ns adventofcode2026.day1
  (:require [clojure.string :as str]))

(defn part1
  [x]
  (as-> x v
        (str/split v #"\n")
        (map parse-long v)
        (frequencies v)
        (sort-by (fn [x] (- (val x))) v)
        (map key v)
        (take 3 v)
        (apply * v)
        ))

(defn part2
  [x]
  (as-> x v
        (str/split v #"\n")
        (map parse-long v)
        (frequencies v)
        (sort-by val v)
        (map key v)
        (take 3 v)
        (apply * v)
        ))