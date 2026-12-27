def getAccountID(String environment){
    switch(environment) { 
        case 'dev': 
            return "170010888296"
        case 'qa':
            return "170010888296"
        case 'uat':
            return "170010888296"
        case 'pre-prod':
            return "170010888296"
        case 'prod':
            return "170010888296"
        default:
            return "nothing"
    } 
}
