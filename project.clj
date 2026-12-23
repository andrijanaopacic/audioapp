(defproject audioapp "0.1.0-SNAPSHOT"
  :description "Cleans up recorded Serbian speech by removing silences and filler sounds."
  :url "https://github.com/andrijanaopacic/audioapp"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}
  :dependencies [[org.clojure/clojure "1.12.8"]
                 [org.uncomplicate/clojure-sound "0.3.0"]]
  :main ^:skip-aot audioapp.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}
             :dev {:dependencies [[midje "1.10.10"]]
                   :plugins [[lein-midje "3.2.2"]]}})