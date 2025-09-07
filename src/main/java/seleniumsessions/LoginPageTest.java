package seleniumsessions;

public class LoginPageTest {

	public static void main(String[] args) {
		
		BrowserUtils brUtil = new BrowserUtils();
		brUtil.initDriver("chrome");
		brUtil.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		String title = brUtil.getPageTitle();
		VerificationUtils.verify(title,"Account Login");
		
		String appUrl = brUtil.getPageUrl();
		VerificationUtils.verifyContains(appUrl , "route=account/login");
		brUtil.quitBrowser();
		
		
		
		
		
		
		

	}

}
