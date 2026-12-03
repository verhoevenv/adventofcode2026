(ns adventofcode2026.day3-test
  (:require [adventofcode2026.day3 :refer :all]
            [clojure.test :refer :all]))

(def map11
"#...#
.....
.....
.....
#...#
")
(def map12
".#..#
.....
.....
.#..#
.....
")
(def map13
".....
.....
.##..
.##..
.....
")
(def map14
"#.###
.##.#
##.##
.#.#.
.##.#
")

(def map21
"#..#
.##.
.##.
#..#
")
(def map22
"#...#
.....
..#.#
.....
#.#.#
")
(def map23
"#...#..
.......
..#...#
.......
#...#..
.......
..#...#
")
(def map24
".##..
.##.#
.....
#.##.
..##.
")
(def map5
"#.#.#
.....
#.#.#
.....
#.#.#
")
(def map30
"#####
#####
#####
#####
#####
")

(deftest part1-test
  (testing "Examples"
    (are [in out]
      (= out (part1 in))
      map11 1
      map12 1
      map13 1
      map14 1
      map21 2
      map22 2
      map23 2
      map24 2
      map5  5
      map30 30)))


(def part2-map11
"#...#
.....
.....
.....
#...#
")
(def part2-map12
".#...
....#
.....
#....
...#.
")
(def part2-map13
"..#..
.....
#...#
.....
..#..
")
(def part2-map14
"....#..
.......
#......
.......
......#
.......
..#....
")
(def part2-map61
"#..#..#
.......
.......
#..#..#
.......
.......
#..#..#
")
(def part2-map62
"..#....
....#..
.#....#
...#...
#....#.
..#....
....#..
")
(def part2-map5
"#.###
.##.#
##.##
.#.#.
.##.#
")
(def part2-map196
"#######
#######
#######
#######
#######
#######
#######
")

(deftest part2-test
  (testing "Examples"
    (are [in out]
      (= out (part2 in))
      part2-map11 1
      part2-map12 1
      part2-map13 1
      part2-map14 1
      part2-map61 6
      part2-map62 6
      part2-map5 5
      part2-map196 196)))
