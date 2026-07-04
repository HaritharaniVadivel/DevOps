package TestNG;


import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class D_13_6_DataProviders {

	/*@Test(dataProvider="supplydata")
	public void getdata(Object UN , Object PWD , Object Contact , Object Gender){
		System.out.print("|" + UN + "|" + PWD +"|"+ Contact + " |" + Gender +" |" );
		System.out.println(" ");
	}
	
	@DataProvider
	public Object[][] supplydata() {
		Object[][] data = new Object[3][4];		//row,coloum
				
			//1sr row
		data[0][0] ="UserName";
		data[0][1] ="PassWord";
		data[0][3] ="Contact";
		data[0][4] = "Gender";
		
		//2nd Row
		data[1][0] ="Helan";
		data[1][1] ="H123";
		data[1][3] ="2116545315";
		data[1][4] = "male";
	
	
		//3rd Row
		data[2][0] ="Sathish";
		data[2][1] ="S32324324";
		data[2][3] ="676875468765";
		data[2][4] = "male";
		
		return data;*/
	//}
	
@Test(dataProvider = "supplyData")
public void getData(Object UN, Object pwd, Object contact) {

	System.out.print("| " + UN + " | " + pwd + " | " + contact + " | ");
	System.out.println("");

}

@DataProvider
public Object[][] supplyData() {

	Object[][] data = new Object[4][3]; // row, column

	// data row 1, 0

	data[0][0] = "Username";
	data[0][1] = "Password";
	data[0][2] = "Contact";

	// data row 2
	data[1][0] = "Nitin";
	data[1][1] = "@@@@@";
	data[1][2] = "123456789";

	// row 3
	data[2][0] = "John";
	data[2][1] = "*****";
	data[2][2] = "987654321";

	// row 4
	data[3][0] = "Ketaki";
	data[3][1] = "UUYTREW";
	data[3][2] = "43454756";

	return data;
}
}
	

