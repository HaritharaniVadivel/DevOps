
describe("Autimation Login Testing", ()=>{
    it("Xpath Scenario",()=>{

        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
         cy.xpath("//input[@name='username']").screenshot("UserName_Field") //It's take the particulae field or element
        cy.xpath("//input[@name='username']").type("Admin")
        cy.xpath("//input[@name='password']").type("admin123")
        cy.screenshot("Login")
        cy.xpath("//button[@type='submit']").click()
        cy.wait(4000)
        cy.xpath("//div[@id='app']/div[1]/div[1]/header/div[1]/div[3]/ul/li/span").click()
        cy.xpath("//a[@href='/web/index.php/auth/logout']").click()

    })


})