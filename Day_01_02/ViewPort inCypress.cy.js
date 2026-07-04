



describe("Application Viewport", ()=>{
    it("Mobile Application Viewport", ()=>{
        cy.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login") // deskotp browser  viewport
        cy.log("Application URL Lunched ")
        cy.wait(5000)       //similar as thread.sleep |Milisecond format
        cy.viewport(1280,800)
        cy.wait(4000)
        cy.viewport("macbook-16")
        cy.wait(4000)

    })
})







