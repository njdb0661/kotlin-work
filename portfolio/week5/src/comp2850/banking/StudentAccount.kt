package comp2850.banking

class StudentAccount(holder: String) : BankAccount(holder) {
    var overdraft: Int = 0
        set(value) {
            require(value >= 0 && value <= 100) { "Overdraft must be in range 0 to 100" }
            field = value
        }
    
    override fun withdraw(amount: Int) {
        require(amount > 0) { "Withdrawal amount must be greater than 0" }

        require(balance - amount >= -overdraft) { "Insufficient funds for withdrawal" }

        balance = balance - amount
    }

    override fun withdrawalsAllowed() : Boolean {
        if (balance > -overdraft) {
            return true
        }
        else {
            return false
        }
    }

    override fun toString() : String {
        return "Account for $holder, balance = $balance (overdraft = $overdraft)"
    }
}