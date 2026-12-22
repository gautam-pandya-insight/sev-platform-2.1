package io.itbeans.ev.mongo

import zio._
import zio.test._

object MongoConfigSpec extends ZIOSpecDefault:

  def spec = suite("MongoConfig")(
    test("reads keys nested under `mongo`, as laid out in application.conf") {
      val provider = ConfigProvider.fromMap(
        Map("mongo.uri" -> "mongodb://db:27017", "mongo.databaseName" -> "evserver", "mongo.maxPoolSize" -> "5")
      )
      for cfg <- provider.load(summon[Config[MongoConfig]])
      yield assertTrue(cfg == MongoConfig("mongodb://db:27017", "evserver", 5))
    }
  )
