(ns adventofcode2026.day1-test
  (:require [clojure.test :refer :all]
            [adventofcode2026.day1 :refer :all]))

(def input
"57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76")

(deftest part1-test
  (testing "Example input"
    (is (= (part1 input) 186276))))

(deftest part2-test
  (testing "Example input"
    (is (= (part2 input) 193050))))