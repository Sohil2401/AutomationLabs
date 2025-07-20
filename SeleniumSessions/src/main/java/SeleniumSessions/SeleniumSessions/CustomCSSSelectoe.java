package SeleniumSessions.SeleniumSessions;

public class CustomCSSSelectoe {

	public static void main(String[] args) {
		
		// CSS - Cascaded Style Sheet
		//cssSelector is a locator
		
		//1. ID
		//#id
		// EX --> #input-email
		
		// tagname#id
		//  EX --> input#input-email
		
		//2. Class
		// .ClassName
		// Ex --> .img-responsive
		// Tagname.className
		// img.img-responsive
		
		
		//3.id+ ClassName
		//#id.ClassName
		//.ClassName#id
		// EX - .form-control#input-email
		// EX - #input-email.form-control
		//tagName.ClassName#Id
		// EX - input.form-control#input-email
		
		
		//4. Multiple Class Name
		//.c1.c2.c3...cn
		//tagName.c1.c2.c3...cn
	    //tagname.c1.c2.c3#id
		// EX --> a.btn.btn-primary
		// Ex --> 
		
		//5. Other Attribute
		//tagName[attribute='value']
		// Ex --> input[name='email']
		//tagName[attribute='value']#id.ClassName
		// EX --> input[name='email']#input-email.form-control
		// input[id='input-email']
		//tagName[attri1='Value'][Attri2='Value'][Attri3='Value']
		// EX --> input[name='email'][placeholder='E-Mail Address'][type='text']
		
		//6.  Text in CSS --> No support for text
		
		//7 Contain *
		// tagname[attribute*='Value']
		// a[href*='https://naveenautomationlabs.com/']
		//input[placeholder*='Address']
		
		//8 Starts With ^
		//tagname[attribute^='Value']
		//input[placeholder^='E-Mail']
		
		
		//9 Ending with $
		// tagname[attribute $= 'Value']
		// input[placeholder $= 'Address']
		
		//10 Parent to Child
		// parentTag ChildTag -> direct + indirect child element
		// Ex --> div[class='form-group'] input[name='email']
		// EX --> div[class='list-group'] a.list-group-item
		
		// 11. ParentTag > Child Tag --> parentnt to direct child element
		
		//footer div[class='col-sm-3']>h5
		// Ex --> select#Form_getForm_Country>option
		
		//12. Indexing in CSS
		
		//select#Form_getForm_Country>option:nth-of-type(97) --> 97th Index
		//select#Form_getForm_Country>option:nth-of-type(n) --> all the elemnts
		
		//select#Form_getForm_Country>option:nth-of-type(4n) --> 4 8 12 16...
		
		// select#Form_getForm_Country>option:first-child --> 1st Child element 
		
		// select#Form_getForm_Country>option:last-child --> Last Child Element
		
		// select#Form_getForm_Country>option:nth-child(97)
		
		//select#Form_getForm_Country>option:nth-last-child(10) --> From  10th element from the last 
		
		// select#Form_getForm_Country>option:nth-child(odd) --> odd 
		// select#Form_getForm_Country>option:nth-child(even) --> 
		
		// **** Odd And Even in Xpath
		
		//select[@id ='Form_getForm_Country']/option[position() mod 2 = 0] --> Even
		
		//select[@id ='Form_getForm_Country']/option[position() mod 2 = 1] --> Odd
		
		// 13. Child to parent and child to ansister --> No support available
		
		// 14 Sibling --> Only following sibling is available
		// Example --> label[for='input-email'] + input#input-email --> immidiate fallowing sibling
		
		// select#Form_getForm_Country>option[value='Afghanistan'] + option -- > Only immediate sibling
		
		//select#Form_getForm_Country>option[value='Afghanistan'] ~ option --> All following siblings
		
		
		
		
		
		
		

	}

}
