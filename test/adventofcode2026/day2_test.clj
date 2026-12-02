(ns adventofcode2026.day2-test
  (:require [adventofcode2026.day2 :refer :all]
            [clojure.test :refer :all]))

(deftest part1-test
  (testing "Examples"
    (are [in out]
      (= out (part1 in))
      "obbvb" 16
      "roygbv" 11
      "vbgyor" 30
      "vvvvvv" 35)))

(deftest part2-test
  (testing "Examples"
    (are [in out]
      (= out (part2 in))
      "rybryb" 32
      "vrvbvg" 33
      "groovyyoyo" 55
      "roygbvroygbvroygbv" 103)))
