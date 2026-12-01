import com.codeborne.selenide.Condition.text

object SelenideUsersPage {
  private val tags get() = ss("#user-tags a")
  // cards excluded by the tag filter get the "hidden" attribute.
  // Can't use filter(visible): cards outside the viewport have opacity 0 until scrolled into view (fade-in animation).
  val shownUsers get() = ss("#selenide-users .user-card:not([hidden])")

  fun filterByTag(tag: String) {
    tags.findBy(text(tag)).click()
  }
}
