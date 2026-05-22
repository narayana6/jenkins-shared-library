def getAccountID(String environment){
    switch(environment) { 
        case 'dev': 
            return "655431895664"
        case 'qa':
            return "655431895664"
        case 'uat':
            return "655431895664"
        case 'pre-prod':
            return "655431895664"
        case 'prod':
            return "655431895664"
        default:
            return "nothing"
    } 
}