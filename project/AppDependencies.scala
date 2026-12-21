import play.core.PlayVersion
import sbt.*

object AppDependencies {

  private val bootstrapVersion = "10.10.0"
  private val hmrcMongoVersion = "2.15.0"

  val compile = Seq(
    "uk.gov.hmrc"       %% "bootstrap-backend-play-30"  % bootstrapVersion,
    "uk.gov.hmrc.mongo" %% "hmrc-mongo-play-30"         % hmrcMongoVersion,
    "uk.gov.hmrc"       %% "domain-play-30"             % "13.0.0"
  )

  val test = Seq(
    "uk.gov.hmrc"             %% "bootstrap-test-play-30"   % bootstrapVersion,
    "uk.gov.hmrc.mongo"       %% "hmrc-mongo-test-play-30"  % hmrcMongoVersion,
    "org.scalatestplus"       %% "scalacheck-1-15"          % "3.2.11.0",
  ).map(_ % "test, it")
}
