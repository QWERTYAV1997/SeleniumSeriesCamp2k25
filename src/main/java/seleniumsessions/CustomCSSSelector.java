package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomCSSSelector {
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		Thread.sleep(4000);

		// CSS : Cascaded style sheet
		// IN CYPRESS CSS IS USED ONLY

		// CSS selector locator to identify element on the page
		// 1. #id
		// By.cssSelector("#input-email");

		// 2. tagname#id --> input#input-email

		// 3. class : (.classname)= .img-responsive

		// 3.1 id.class = #input-email.form-control
		// >>input.form-control#input-email
		// .class#id
		// input.form-control#input-email
		// input.class#id

		By.cssSelector("input.form-control#input-email");

		// 3.2 class1 space class2
		// c1.c2.c3....
		// >>input.c1.c2
		// tagname.c1.c2#id
		// tagname#id.c1.c2

		// ABOVE PRIVELAGE GIVEN TO id & class only
		// For other attributes:

		// CSS : tagname[attr='value']
		// CSS : input[name='email']
		// XPATH : //input[@name='email']
		// input[name='email' ]#input-email

		// >> tagname[attr1='value'][attr2='value'][attr3='value']
		// input[name='email' ][placeholder='E-Mail Address' ][id='input-email' ]
		// input[name='email' ][placeholder='E-Mail Address' ]#input-email
		// input[name='email' ][placeholder='E-Mail Address' ]#input-email[class =
		// 'form-control' ]

		// >>input[id][placeholder][class]

		// By.cssSelector("input[id][placeholder][class]");

		// text in CSS : no support for element text

		// 4. contains :
		// tagname[attr *= address] >>input[placeholder*=
		// 'Address'][name=email][id*=email]

		// 5. Starts with :
		// tagname[attr^='value']
		// >input[placeholder^='E-Mail']

		// 6. endswith :
		// tagname[attr $ = "value"]
		// input[placeholder $='Address']

		// 7. Parent to child
		// parenttag childtag --> direct + indirect child elements
		// div.form-group input#input-password

		// footer li a

		// By.cssSelector("footer li a");

		// footer a
		// parenttag > childtag--> direct child elements
		// footer>div ul a

		// https://www.orangehrm.com/en/contact-sales
		// select#Form_getForm_Country > option

		// 8. Indexing in css :
		// select#Form_getForm_Country >option:nth-of-type(2) : 2nd index
		// select#Form_getForm_Country >option:nth-of-type(n) : all 233 countries
		// select#Form_getForm_Country >option:first-child
		// select#Form_getForm_Country>option:last-child
		// select#Form_getForm_Country>option:nth-last-child(2) : SECOND LAST CHILD
		// FETCHED
		// select#Form_getForm_Country>option:nth-last-child(3) : THIRD LAST CHILD
		// FETCHED
		// select#Form_getForm_Country>option:nth-last-child(n) : All elements

		// select#Form_getForm_Country>option:nth-child(even) //116 --FEs
		// select#Form_getForm_Country>option:nth-child(odd) //117 --FEs

		// 9. ODD/EVEN IN XPATH :

		// 10%2 = 0 even
		// 9%2 = 1 odd
		// select[@id='Form_getForm_Country' ]/option[position() mod 2 = 0] --even
		// select[@id='Form_getForm_Country' ]/option[position() mod 2 = 1] --odd
		// select#Form_getForm_Country>option:nth-last-child(4n) : multiples of 4
		// select#Form_getForm_Country>option:nth-last-child(4n-1) : 4th position -1

		// 10. child to parent : //child to ancestor No support in CSS

		// 11. Sibling support only following immediate sibling allowed here no backward
		// traversing
		// label[for='input-email']+input#input-email

		// select#Form_getForm_Country>[value='Afghanistan'] + option :
		// select#Form_getForm_Country>[value='Afghanistan'] ~ option : all 231
		// following siblings

		// 12. Comma in CSS :
		String impCSS = "img.img-responsive,input#input-email,input#input-password,input[value='login']";

		int impfieldscount = driver.findElements(By.cssSelector(impCSS)).size();

		if (impfieldscount == 4) {
			System.out.println("All imp fields are present on the page");
		} else {
			System.out.println("Not present");
		}

		// Not in CSS
		// input.form-control:not([name='search'])

		// ???Do we have Not in XPATH ?

	}

}
