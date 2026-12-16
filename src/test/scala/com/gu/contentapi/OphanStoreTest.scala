package com.gu.contentapi

import com.gu.contentapi.mostviewedvideo.OphanStore
import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class OphanStoreTest extends AnyFlatSpec with Matchers {

  behavior of "OphanStore request building"

  it should "build a URL without api-key in the query string" in {
    val url = OphanStore.buildUrl("https://dashboard.ophan.co.uk", "/api/video/mostviewed", Some("uk"), "60")
    url should be("https://dashboard.ophan.co.uk/api/video/mostviewed?country=gb&mins=60")
  }

  it should "build a URL without country when edition is None" in {
    val url = OphanStore.buildUrl("https://dashboard.ophan.co.uk", "/api/video/mostviewed/sections", None, "60")
    url should be("https://dashboard.ophan.co.uk/api/video/mostviewed/sections?mins=60")
  }

  it should "set the Authorization Bearer header on the request" in {
    val request = OphanStore.buildRequest("https://dashboard.ophan.co.uk/api/video/mostviewed?mins=60", "secret-key")
    request.header("Authorization") should be("Bearer secret-key")
    Option(request.url.queryParameter("api-key")) should be(None)
  }
}
