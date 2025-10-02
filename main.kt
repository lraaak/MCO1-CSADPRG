import java.util.Scanner

var userDetails: MutableMap<String, String> = mutableMapOf()
var userBalances: MutableMap<String, Double> = mutableMapOf()

// Exchange rates relative to PHP (Philippine Peso) 
val exchangeRates: MutableMap<String, Double> = mutableMapOf(
    "PHP" to 1.0,  // Philippine Peso as the base currency
    "USD" to 0.0,  // United States Dollar
    "JPY" to 0.0,   // Japanese Yen
    "GBP" to 0.0,  // British Pound Sterling
    "EUR" to 0.0,  // Euro
    "CNY" to 0.0   // Chinese Yuan Renminbi
)

fun main() {
    val scanner = Scanner(System.`in`)
    var loggedInUser: String? = null
    var userLoggedIn = false

    // Main menu loop
    while (!userLoggedIn) {
        println("\n--- Main Menu ---")
        println("Select Transaction:")
        println("[1] Register Account Name")
        println("[2] Login")
        println("[3] Exit")

        print("Enter your choice: ")
        when (scanner.nextInt()) {
            1 -> {
                scanner.nextLine() // Consume the newline
                registerAccountName()
            }
            2 -> {
                scanner.nextLine() // Consume the newline
                loggedInUser = login()
                if (loggedInUser != null) {
                    println("Login successful!")
                    println("Welcome, $loggedInUser!")
                    userLoggedIn = true
                } else {
                    println("Invalid username or password.")
                }
            }
            3 -> {
                println("Exiting the program. Goodbye!")
                return
            }
            else -> println("Invalid choice. Please try again.")
        }
    }

    // User menu loop
    while (userLoggedIn) {
        println("\n--- User Menu ---")
        println("Select Transaction:")
        println("[1] Deposit Amount")
        println("[2] Withdraw Amount")
        println("[3] Currency Exchange")
        println("[4] Record Exchange Rates")
        println("[5] Show Interest Computation")
        println("[6] Logout")

        print("Enter your choice: ")
        when (scanner.nextInt()) {
            1 -> {
                scanner.nextLine()
                depositAmount(loggedInUser!!)
            }
            2 -> {
                scanner.nextLine()
                withdrawAmount(loggedInUser!!)
            }
            3 -> {
                scanner.nextLine()
                currencyExchange()
            }
            4 -> {
                scanner.nextLine()
                recordExchangeRates()
            }
            5 -> {
                scanner.nextLine()
                showInterestComputation(loggedInUser!!)
            }
            6 -> {
                println("Logging out. Goodbye, $loggedInUser!")
                userLoggedIn = false
                loggedInUser = null
            }
            else -> println("Invalid choice. Please try again.")
        }
    }
}

fun registerAccountName() {
    println("\n--- Register Account Name ---")
    do {
        print("\nEnter your name: ")
        val username = readLine()?.trim() ?: ""
        if (username.isBlank()) {
            println("Name cannot be empty. Please try again.")
            continue
        }
         
        if (userDetails.containsKey(username)) {
            println("Username already exists. Please choose a different name.")
            continue
        }

        print("Enter your password: ")
        val password = readLine()?.trim() ?: ""
        if (password.isBlank()) {
            println("Password cannot be empty. Please try again.")
            continue
        }
        userDetails[username] = password
        userBalances[username] = 0.0
        println("Account registered successfully!")
        break
    } while (true)
}

fun login(): String? {
    print("Enter your name: ")
    val username = readLine()?.trim() ?: ""
    print("Enter your password: ")
    val password = readLine()?.trim() ?: ""

    if (userDetails[username] == password) {
        return username
    }

    return null
}

fun CurrencyConverter(balance: Double, fromCurrency: String, toCurrency: String): Double {
    println("Currency conversion logic goes here.")

    val fromRate = exchangeRates[fromCurrency] ?: return balance
    val toRate = exchangeRates[toCurrency] ?: return balance
    return (balance * fromRate) / toRate
}

fun depositAmount(loggedInUser: String) {
    println("\n--- Deposit Amount ---")
    println("Deposit logic goes here.")

    println("Account Name: $loggedInUser")
    println("Current Balance: ${userBalances[loggedInUser]}")
    println("Currency: PHP (Philippine Peso)")

    var amount: Double
    do {
        print("Enter amount to deposit: ")
        amount = readLine()?.toDoubleOrNull() ?: 0.0
        if (amount <= 0) {
            println("Invalid amount. Please enter a positive number.")
        }
    } while (amount <= 0)

    userBalances[loggedInUser] = userBalances.getOrDefault(loggedInUser, 0.0) + amount
    println("New Balance: ${"%.2f".format(userBalances[loggedInUser])}")
    println("Deposit successful!")

    do {
        print("Would you like to go back to the main menu? (y/n)")
        val response = readLine()?.trim()?.lowercase()
        if (response == "y") {
            return
        } else if (response == "n") {
            println("Thank you for using the banking system. Goodbye!")
            return
        } else {
            println("Invalid input. Please enter 'y' or 'n'.")
        }
    } while (true)
}

fun withdrawAmount(loggedInUser: String) {
    println("\n--- Withdraw Amount ---")
    println("Withdrawal logic goes here.")

    println("Account Name: $loggedInUser")
    println("Current Balance: ${userBalances[loggedInUser]}")
    println("Currency: PHP (Philippine Peso)")

    var amount: Double
    do {
        print("Enter amount to withdraw: ")
        amount = readLine()?.toDoubleOrNull() ?: 0.0
        if (amount <= 0) {
            println("Invalid amount. Please enter a positive number.")
        } else if (amount > userBalances.getOrDefault(loggedInUser, 0.0)) {
            println("Insufficient balance. Please enter a smaller amount.")
        }
    } while (amount <= 0 || amount > userBalances.getOrDefault(loggedInUser, 0.0))

    userBalances[loggedInUser] = userBalances.getOrDefault(loggedInUser, 0.0) - amount
    println("New Balance: ${"%.2f".format(userBalances[loggedInUser])}")
    println("Withdrawal successful!")

    do {
        print("Would you like to go back to the main menu? (y/n)")
        val response = readLine()?.trim()?.lowercase()
        if (response == "y") {
            return
        } else if (response == "n") {
            println("Thank you for using the banking system. Goodbye!")
            return
        } else {
            println("Invalid input. Please enter 'y' or 'n'.")
        }
    } while (true)
}

fun currencyExchange() {
    println("\n--- Currency Exchange ---")
    println("Currency exchange logic goes here.")

    var currencies = exchangeRates.keys.toList()
    println("Available currencies:")
    for ((index, currency) in currencies.withIndex()) {
        println("[${index + 1}] $currency")
    }

    var fromIndex: Int
    do {
        print("Select the currency you want to convert from (1-${currencies.size}): ")
        fromIndex = (readLine()?.toIntOrNull() ?: -1) - 1
        if (fromIndex !in currencies.indices) {
            println("Invalid selection. Please try again.")
        }
    } while (fromIndex !in currencies.indices)

    var fromCurrency = currencies.getOrElse(fromIndex) { "PHP" }

    if (exchangeRates[fromCurrency] == 0.0) {
        println("Exchange rate for $fromCurrency is not set. Please record the exchange rate first.")
        return
    }

    var amount: Double
    do {
        print("Please enter the amount in $fromCurrency: ")
        amount = readLine()?.toDoubleOrNull() ?: 0.0

        if (amount <= 0) {
            println("Invalid amount. Please enter a positive number.")
            continue
        }

    } while (amount <= 0)

    println("Available currencies to convert to:")
    for ((index, currency) in currencies.withIndex()) {
        println("[${index + 1}] $currency")
    }

    var toIndex: Int
    do {
        print("Select the currency you want to convert to (1-${currencies.size}): ")
        toIndex = (readLine()?.toIntOrNull() ?: -1) - 1
        if (toIndex !in currencies.indices) {
            println("Invalid selection. Please try again.")
        }
    } while (toIndex !in currencies.indices)

    var toCurrency = currencies[toIndex]

    if (exchangeRates[toCurrency] == 0.0) {
        println("Exchange rate for $toCurrency is not set. Please record the exchange rate first.")
        return
    }

    val convertedAmount = CurrencyConverter(amount, fromCurrency, toCurrency)

    println("$amount $fromCurrency is approximately ${"%.2f".format(convertedAmount)} $toCurrency")
    println("Currency exchange successful!")

    do {
        print("Would you like to go back to the main menu? (y/n)")
        val response = readLine()?.trim()?.lowercase()
        if (response == "y") {
            return
        } else if (response == "n") {
            println("Thank you for using the banking system. Goodbye!")
            return
        } else {
            println("Invalid input. Please enter 'y' or 'n'.")
        }
    } while (true)
}

fun recordExchangeRates() {
    println("\n--- Record Exchange Rates ---")
    do {
        println("Current Exchange Rates (relative to PHP):")
        for ((currency, rate) in exchangeRates) {
            println("$currency: $rate")
        }

        print("Enter currency code (e.g., USD, JPY) or 'exit' to finish: ")
        val currency = readLine()?.trim()?.uppercase()
        if (currency == "EXIT") {
            break
        }
        if (currency.isNullOrBlank() || !exchangeRates.containsKey(currency)) {
            println("Invalid currency code. Please try again.")
            continue
        }
        print("Enter new exchange rate for $currency relative to PHP: ")
        val newRate = readLine()?.toDoubleOrNull()
        if (newRate == null || newRate <= 0) {
            println("Invalid rate. Please enter a positive number.")
            continue
        }
        exchangeRates[currency] = newRate
        println("Exchange rate for $currency updated to $newRate")
        print("Would you like to record another exchange rate? (y/n)")
    } while (readLine()?.trim()?.lowercase() == "y")

    println("Returning to main menu.")
}

fun showInterestComputation(loggedInUser: String) {
    println("\n--- Show Interest Amount---\n")

    val interestRate = 0.05 // 5% annual interest rate

    println("Account Name: $loggedInUser")
    var balance = userBalances.getOrDefault(loggedInUser, 0.0)
    println("Current Balance: ${"%.2f".format(balance)}")
    println("Currency: PHP (Philippine Peso)")
    println("Interest Rate: ${interestRate * 100}% per annum")

    var days: Int
    do {
        print("Enter number of days to compute interest for (1-365): ")
        days = readLine()?.toIntOrNull() ?: 0

        if (days <= 0 || days > 365) {
            println("Invalid number of days. Please enter a positive integer between 1 and 365.")
            continue
        }
    } while (days <= 0 || days > 365)

    println("\nDaily Interest Computation:")
    for (day in 1..days) {
        val dailyInterest = balance * (interestRate / 365)
        balance += dailyInterest
        println("Day $day | Interest Earned: ${"%.2f".format(dailyInterest)} | New Balance: ${"%.2f".format(balance)}")
    }

    do {
        print("\nWould you like to go back to the main menu? (y/n)")
        val response = readLine()?.trim()?.lowercase()
        if (response == "y") {
            return
        } else if (response == "n") {
            println("Thank you for using the banking system. Goodbye!")
            return
        } else {
            println("Invalid input. Please enter 'y' or 'n'.")
        }
    } while (true)
}
