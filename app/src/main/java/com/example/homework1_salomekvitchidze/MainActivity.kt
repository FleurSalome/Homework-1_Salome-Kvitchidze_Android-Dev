package com.example.homework1_salomekvitchidze

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


open class Account(
    val accountNumber: String,
    val ownerName: String
) {

    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }


    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println(" Successfully deposited $amount. New balance: $balance")
        } else {
            println(" Deposit amount must be greater than zero.")
        }
    }


    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println(" Successfully withdrew $amount. New balance: $balance")
        } else {
            println(" Withdrawal failed. Insufficient funds or invalid amount.")
        }
    }


    fun printInfo() {
        println(" Account Number: $accountNumber")
        println(" Owner Name: $ownerName")
        println(" Current Balance: $balance")
    }
}


class SavingsAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Transaction failed: Savings accounts have a ₾500 withdrawal limit per transaction.")
        } else {
            super.withdraw(amount)
        }
    }
}

class VIPAccount(
    accountNumber: String,
    ownerName: String,
    val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (amount > 0 && getBalance() >= totalAmount) {
            super.withdraw(amount)
            super.withdraw(transactionFee)
            println("Transaction fee of $transactionFee applied. Total deducted: $totalAmount")
        } else {
            println("Withdrawal failed. Insufficient funds for amount + transaction fee.")
        }
    }
}


fun main() {
    // Create objects
    val savings = SavingsAccount("S101", "George G.")
    val vip = VIPAccount("V202", "Mariam A.")

    // Deposit money
    println("\n=== Depositing Money ===")
    savings.deposit(1000.0)
    vip.deposit(1000.0)

    // Test withdrawal limits
    println("\n===  Testing Withdrawals on Savings Account ===")
    savings.withdraw(600.0) // should fail
    savings.withdraw(400.0) // should succeed

    println("\n===  Testing Withdrawals on VIP Account ===")
    vip.withdraw(300.0) // should deduct 300 + 2 fee

    // Print final account info
    println("\n===  Final Account Information ===")
    savings.printInfo()
    vip.printInfo()
}


