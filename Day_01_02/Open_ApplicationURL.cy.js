/*
describe() --> Represent the Suite block (Collection of TestCases)
    (One Suite can have many TestCases)
   describe() block have two parameter -> Suite Name, Function(Any type of function)
it() --> It's our TestCase.This block also haveing 2 block (TastCaseName, Function)

In Selenium--> driver.get()-->It's open or lunch the URL
In Cypress --> cy.visite() --> It's lunch the URl
*/

describe("Lunch Application URL ", function(){

    it("Lunch Google URl", function(){

        cy.visit("https://www.google.co.in")
        cy.log("Sucessfully Lunch The URL");
        
})

    it("Lunch OrangeHRM URL", function(){
        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
        cy.log("OrangeHRM URL Succesfully lunched")
    })
})

















