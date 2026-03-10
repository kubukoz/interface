package coursierapi

import coursier.internal.api.ApiHelper
import utest._

object CredentialsTests extends TestSuite {

  val tests = Tests {

    test("directCredentials") {

      test("construction") {
        val creds = DirectCredentials.of("example.com", "user", "pass")
        assert(creds.getHost == "example.com")
        assert(creds.getUsername == "user")
        assert(creds.getPassword == "pass")
        assert(creds.getRealm == null)
        assert(creds.isOptional == true)
        assert(creds.isMatchHost == true)
        assert(creds.isHttpsOnly == false)
        assert(creds.isPassOnRedirect == false)
      }

      test("empty") {
        val creds = DirectCredentials.of()
        assert(creds.getHost == "")
        assert(creds.getUsername == null)
        assert(creds.getPassword == null)
      }

      test("withMethods") {
        val creds = DirectCredentials.of()
          .withHost("host.com")
          .withUsername("u")
          .withPassword("p")
          .withRealm("r")
          .withOptional(false)
          .withMatchHost(false)
          .withHttpsOnly(true)
          .withPassOnRedirect(true)
        assert(creds.getHost == "host.com")
        assert(creds.getUsername == "u")
        assert(creds.getPassword == "p")
        assert(creds.getRealm == "r")
        assert(creds.isOptional == false)
        assert(creds.isMatchHost == false)
        assert(creds.isHttpsOnly == true)
        assert(creds.isPassOnRedirect == true)
      }

      test("equality") {
        val a = DirectCredentials.of("h", "u", "p")
        val b = DirectCredentials.of("h", "u", "p")
        assert(a == b)
        assert(a.hashCode == b.hashCode)
      }

      test("toStringMasksPassword") {
        val creds = DirectCredentials.of("h", "u", "secret")
        val s = creds.toString
        assert(!s.contains("secret"))
        assert(s.contains("****"))
      }

      test("roundTrip") {
        val creds = DirectCredentials.of("example.com", "user", "pass")
          .withRealm("realm")
          .withOptional(false)
          .withMatchHost(false)
          .withHttpsOnly(true)
          .withPassOnRedirect(true)
        val converted = ApiHelper.directCredentials(creds)
        val back = ApiHelper.directCredentials(converted)
        assert(creds == back)
      }
    }

    test("fileCredentials") {

      test("construction") {
        val creds = FileCredentials.of("/path/to/file")
        assert(creds.getPath == "/path/to/file")
        assert(creds.isOptional == true)
      }

      test("nonOptional") {
        val creds = FileCredentials.of("/path", false)
        assert(creds.isOptional == false)
      }

      test("equality") {
        val a = FileCredentials.of("/path")
        val b = FileCredentials.of("/path")
        assert(a == b)
        assert(a.hashCode == b.hashCode)
      }

      test("roundTrip") {
        val creds = FileCredentials.of("/path/to/file", false)
        val converted = ApiHelper.fileCredentials(creds)
        val back = ApiHelper.fileCredentials(converted)
        assert(creds == back)
      }
    }

    test("cache") {

      test("withCredentials") {
        val cache = Cache.create()
          .withCredentials(
            DirectCredentials.of("host1", "u1", "p1"),
            FileCredentials.of("/path/to/creds")
          )
        assert(cache.getCredentials.size == 2)
      }

      test("addCredentials") {
        val cache = Cache.create()
          .withCredentials()
          .addCredentials(DirectCredentials.of("host1", "u1", "p1"))
          .addCredentials(FileCredentials.of("/path"))
        assert(cache.getCredentials.size == 2)
      }
    }

    test("credentialsList") {

      test("roundTrip") {
        val list = new java.util.ArrayList[CredentialSource]
        list.add(DirectCredentials.of("host", "u", "p").withRealm("r"))
        list.add(FileCredentials.of("/path", false))

        val converted = ApiHelper.credentialsList(list)
        assert(converted.size == 2)

        val back = ApiHelper.credentialSourceList(converted)
        assert(back.size == 2)
        assert(back.get(0) == list.get(0))
        assert(back.get(1) == list.get(1))
      }
    }
  }
}
