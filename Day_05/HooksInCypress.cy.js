
/* 
  before/After is similar to before/After Test in selenium
  before/After Each is similar to before/After Method inselenium
    1. before(): this block of code run once before all testcases runs are present inside the describe - test suite
    2. after(): this block of code runs once after all testcases runs are present inside the describe - test suits
    3. beforeEach(): Runs before each testcases (it block) which are present inside the describe suites
    4. afterEach(): Runs After each testcases (it block) which are present inside the describe suites
 */

    describe("Handling Hooks",()=>{

        before("Lunchbrowser",()=>{
            cy.log("Browser Lunched Sucessfully")
        })

        beforeEach("LunchURL",()=>{
            cy.log("Application URL Lunched Sucessfully")
        })
        after("Close Browser",()=>{
            cy.log("Browser Closed")
        })

         afterEach("Release allObjects",()=>{
            cy.log("shutdown application")
        })

        it("Test FaceBook Application",()=>{
        cy.log("FaceBook Application Is Executed")
        })

        it("Test Google Application",()=>{
        cy.log("Google Application Is Executed")
        })

        it("Test Meesho Application",()=>{
        cy.log("Meesho Application Is Executed")
        })
    })