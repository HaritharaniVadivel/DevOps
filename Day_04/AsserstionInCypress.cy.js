
describe("Implicit And Explicit Asserstion", ()=>{

    it("Implicit Asserstion", ()=>{
        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
        // //Approach 1
        // //include-->used to validate some text in givven url
        // cy.url().should('include','orangehrmlive')  
        // //eq --> used to validate end-to-end url
        // cy.url().should('eq','https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')
        // //contain --> same act as include
        // cy.url().should('contain','opensource')
        // cy.url().should('not.contain','pinkhrm')

        //Approach 2
        //We can validate several valudation in single line
        cy.url()
            .should('not.contain','greenhrm')
            .and('include','orangehrmlive')
            .and('eq','https://opensource-demo.orangehrmlive.com/web/index.php/auth/login')
            .and('contain','orangehrm')
    })

    it("Implicit Assertion On UI Element", ()=>{
        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
        // cy.title().should('eq','OrangeHRM') //Strict Validation
        // cy.title().should('include','HRM')  //Partial Validation
        // cy.title().should('contain','Orange')
        cy.title()
            .should('eq','OrangeHRM')
            .and('contain','Orange')
            .and('include','HRM')

        //Check the visiblity of element
        cy.get(".orangehrm-login-branding>img").should('be.visible').and('exist')
        //Check entred value
        cy.get("[name='username']").type("Admin").should('be.value','Admin')
    })
    it.only("Explicit Asserstion", ()=>{
        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
        cy.get("[name='username']").type("Admin")
        cy.get("[name='password']").type("admin123")
        cy.get("[type='submit']").click()

        let expname= "Naazmi Hyvikk"
        cy.get(".oxd-userdropdown-name").then((strusername)=>{
            let actname= strusername.text()

            expect(actname).to.equal(expname)   //BDD
            assert(actname,expname) //TDD
            cy.log(actname)

    })


    })

})






