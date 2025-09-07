package seleniumsessions;

import org.openqa.selenium.By;

public class XpathConcepts {

	public static void main(String[] args) {

		//USE FOR PRACTICE :https://www.orangehrm.com/en/contact-sales
		
		// xml path - xpath
		// its not an attribute
		// its address of element in html DOM
		// sequence not matters in it

		// 1.absolute xpath : Bad practice
		// html/body/div[2]/div/div/div/div[2]/div/form/div[1]/input
		// Having performance issues - fragile
//----------------------------------------------------------
		// 2. Relative/Custom xpath
		// *[@id="input-email"]
		// not much performance issues
//----------------------------------------------------------
		// Formulating Xpaths
//----------------------------------------------------------
		// 2.1.With Single attribute :

		// PATH://htmltag[@attr='value']
		// input[@name='email']
		// input[@placeholder='E-Mail Address']
		// input[@id]
		// img[@title='naveenopencart']
//----------------------------------------------------------
		// 2.2.With Multiple attributes :

		// PATH ://htmltag[@attr1='value' and @attr2 = 'value']
		// img[@title='naveenopencart' and @class='img-responsive']
		// img[@title='naveenopencart' and @class='img-responsive' and
		// @alt='naveenopencart']
		// input[@type='text' and @placeholder='E-Mail Address']
		// input[@type='text' or @placeholder]
//----------------------------------------------------------		
		// 2.3.With the text() : button , header , link , label , para

		// PATH : //htmltag[text()='value']
		// h2[text()='New Customer']
		// h2[text()='Returning Customer']
		// a[text()='Register']
//----------------------------------------------------------		
		// 2.4.With Text function and attribute together

		// PATH : //html[text()='value' and @attr='value']
		// a[text()='Register' and @class='list-group-item']
		// label[text()='E-Mail Address' and @for='input-email']
//----------------------------------------------------------
		// 5. contains() : with attribute
		// PATH : //htmltag[contains(@attr,'value')]
		// input[contains(@placeholder,'E-Mail Address')]
		// input[contains(@placeholder,'E-mai')]
//----------------------------------------------------------
		// 6. contains() with one attr and another attribute without contains
		// htmltag[contains(@attr,'value') and @attr2='value']
		// input[contains(@placeholder,'E') and @id='input-password']
		// input[contains(@placeholder,'E') and @id='input-password' and @class
		// ='form-control']

		// <input><id='firstname_123'/>
		// after refresh page : //<input><id='firstname_783'/>
		// ID IS DYNAMIC HENCE WRON WAY (By.id(null))

		// SOLUTION : //input[contains(@id,'firstname_']
// ----------------------------------------------------------
		// 7. contains() with text();
		// htmltag[contains ((text() , 'value'))]
		// h2[contains(text() , 'New Customer')]

		// 8. contains() with text() and contains with attr.
		// htmltag[contains(text(),'value') and contains(@attr,'value')]
		// a[contains(text(),'Forgotten') and contains(@class,'list-group-item')]

		// 9.starts-with():
		// htmltag[starts-with(text(),'value')]
		// a[starts-with(text(),'Password')] --0 result
		// a[starts-with(text(),'Forgotten')] --1

		// 10.
		// input[starts-with(@placeholder,'E-Mail') and contains(@id , email)]

		// 11.
		// ends-with : Not available

//---------------------------------------------------------------------------------------------
		// 12 .
		// Parent to child combination
		// a. direct child element : /
		// b. indirect child : //
		// <--- two slashes gives direct+indirect both

		// div[@class='form-group']/input[@id='input-email']
		// div[@class='form-group']/label[@for='input-email']
		// div[@class='list-group']/a

		// URL : https://www.orangehrm.com/en/contact-sales
		// select[@id='Form_getForm_Country']//option
		// div[@class='well']/form//a

		// xpath axes
		// div[@class='form-group']//child::input[@id='input-email']
		// child keyword is called axes....
		// div[@class='list-group']//child::a
		// footer//child::a

		// child to parent : yes
		// called backward traversing
		// input[@id='input-email']/../../../../../../../../../../. --> move to html tag
		// goes to immediate parent

		// input[@id='input-email']/parent::div[@class='form-group']

		// child to grandparent ancestor keyword
		// input[@id='input-email']//ancestor::form
		// input[@id='input-email']//ancestor::div

//---------------------------------------------------------------------------------------------
		// 13.
		// sibling to sibling
		// label[@for='input-email']
		// following sibling of label in DOM is input
		// backward sibling is label itself
		// label[@for='input-email']//following-sibling::input
		// label[@for='input-email']//preceding-sibling::label
		// input[@id='input-email']/preceding-sibling::label
		// option[@value='Andorra']//preceding-sibling::option
		
//---------------------------------------------------------------------------------------------
		// 14.
		//INDEXING IN XPATH
		//..(capture group)[index] = (//a[text()='Forgotten Password'])[1]
		//..(capture group)[index] = (//a[text()='Forgotten Password'])[2]
		//..(//form//input[@id])[3]
		//..(//form//input[@id])[position()=3]
		//..(//form//input[@id])[last()]
		//..(//form//input[@id])[last()-1]
		//AMAZON.COM
		//(//div[@class='navFooterVerticalRow navAccessibility']/div[contains(@class,'navFooterLinkCol')])[4]/ul//li[7]		
		//(//div[@class='navFooterVerticalRow navAccessibility']/div[contains(@class,'navFooterLinkCol')])[4]/ul//li[7]
		//((//div[@class='navFooterVerticalRow navAccessibility']/div[contains(@class,'navFooterLinkCol')])[last()]//a)[last()]
		//or
		//(//div[text()='Let Us Help You']//following-sibling::ul//a)[last()]
		//div[text()='Let Us Help You']//following-sibling::ul//li
		
		
		
		
	}

}
