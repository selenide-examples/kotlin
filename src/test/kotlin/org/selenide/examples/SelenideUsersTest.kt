package org.selenide.examples

import SelenideOrgPage
import SelenideUsersPage
import shouldBe
import shouldHave
import com.codeborne.selenide.CollectionCondition.*
import com.codeborne.selenide.Condition.text
import com.codeborne.selenide.Condition.visible
import com.codeborne.selenide.Selectors.byText
import com.codeborne.selenide.Selenide.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import s
import ss

/*
 * I tried to create a sample Selenide test in Kotlin, but encountered few problems:
 *
 * 1. Selenide.$(By.name("q")); // $ doesn't compile in Kotlin :(
 * 2. Selenide.getElement(By.name("q")).val("selenide+kotlin"); // val doesn't compile in Kotlin :(
 */
class SelenideUsersTest {

  @BeforeEach
  fun setUp() {
    open("https://selenide.org/")
  }

  @Test
  fun `using dollars with backticks`() {
    `$`(".site-footer") shouldBe visible
    `$`(".site-footer").find(byText("Who uses Selenide")).click()
    `$$`("#selenide-users .user-card") shouldHave sizeGreaterThan(150)

    `$$`("#user-tags a") shouldHave sizeGreaterThan(10)
    `$$`("#user-tags a").findBy(text("ukraine")).click()
    `$$`("#selenide-users .user-card:not([hidden])").shouldHave(
      sizeGreaterThan(15),
      sizeLessThan(100)
    )
  }

  @Test
  fun `using methods 'element' and 'elements'`() {
    element(".site-footer").find(byText("Who uses Selenide")).click()
    elements("#user-tags a").findBy(text("australia")).click()
    elements("#selenide-users .user-card:not([hidden])").shouldHave(size(1))
  }

  @Test
  fun `using aliases`() {
    s(".site-footer").find(byText("Who uses Selenide")).click()
    ss("#user-tags a").findBy(text("finances")).click()
    ss("#selenide-users .user-card:not([hidden])").shouldHave(
      sizeGreaterThan(40),
      sizeLessThan(60)
    )
  }

  @Test
  fun `using page object`() {
    SelenideOrgPage.apply {
      openPage("Who uses Selenide")
    }

    SelenideUsersPage.apply {
      filterByTag("finances")

      shownUsers.shouldHave(
        sizeGreaterThan(40),
        sizeLessThan(60)
      )
    }
  }
}
