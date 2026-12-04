(defproject metosin/reagent-dev-tools "1.2.0"
  ;; :url ""
  :license {:name "Eclipse Public License"}
  :description "Reagent dev tools"

  :dependencies []

  :plugins [[lein-codox "0.10.8"]]

  :source-paths ["src"]

  :profiles {:dev {:dependencies [[org.clojure/clojure "1.12.8"]
                                  [org.clojure/clojurescript "1.12.145"]

                                  [reagent "2.0.1"]

                                  [frankiesardo/linked "1.3.0" :scope "test"]]
                   :source-paths ["example-src/cljs"]
                   :resource-paths ["example-src/html"]}}

  :clean-targets ^{:protect false} [:target-path :compile-path "out"])
