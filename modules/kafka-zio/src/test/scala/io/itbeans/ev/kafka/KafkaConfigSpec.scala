package io.itbeans.ev.kafka

import zio._
import zio.test._

object KafkaConfigSpec extends ZIOSpecDefault:

  def spec = suite("KafkaConfig")(
    test("reads keys nested under `kafka` and splits comma-separated brokers") {
      val provider = ConfigProvider.fromMap(
        Map("kafka.bootstrapServers" -> "k1:9092, k2:9092", "kafka.groupId" -> "ev-test")
      )
      for cfg <- provider.load(summon[Config[KafkaConfig]])
      yield assertTrue(cfg == KafkaConfig(List("k1:9092", "k2:9092"), "ev-test", "earliest"))
    }
  )
