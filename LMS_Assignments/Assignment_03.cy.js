
//Write a test to log in with valid credentials. Verify that the user is redirected to a dashboard page.

describe("Login With Valid Credentials", function(){
    it("Validate DashBoard Page", ()=>{
        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")
        cy.get("input[name='username']").type("Admin")
        cy.get("input[name='password']").type("admin123")
        cy.get("button[type='submit']").click()
        
        //Verify that the user is redirected to a dashboard page by using url
        cy.url()
        .should('include','dashboard')
        cy.log("Sucessfully Login And Redirected To ashboard Page")
        // cy.get(".oxd-topbar-header-breadcrumb>h6").then((dashboardname)=>{
        //     let actname = dashboardname.text()
        //     cy.log("Navigate To DashBoard Name: "+actname)
        // })
    })

})


