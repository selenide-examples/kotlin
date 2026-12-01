import com.codeborne.selenide.Selectors.byText

object SelenideOrgPage {
  private val footerLinks get() = s(".site-footer")

  fun openPage(page: String) {
    footerLinks.find(byText(page)).click()
  }
}
