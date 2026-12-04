(defproject metosin/reagent-dev-tools "1.2.0"
  ;; :url ""
  :license {:name "Eclipse Public License"}
  :description "Reagent dev tools"

  :dependencies []

  :plugins [[lein-codox "0.10.8"]]

  :source-paths ["src"]

  :profiles {:dev {:dependencies [[org.clojure/clojure "1.12.3"]
                                  [org.clojure/clojurescript "1.11.132"]

                                  [reagent "2.0.0"]

                                  [frankiesardo/linked "1.3.0" :scope "test"]]
                   :source-paths ["example-src/cljs"]
                   :resource-paths ["example-src/html"]}}

  :clean-targets ^{:protect false} [:target-path :compile-path "out"])
