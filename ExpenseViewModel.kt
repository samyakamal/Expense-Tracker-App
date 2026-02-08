

package com.example.expensetracker.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetracker.data.Expense
import com.example.expensetracker.data.ExpenseDatabase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application) :
    AndroidViewModel(application) {

    private val dao =
        ExpenseDatabase.getDatabase(application).expenseDao()

    val expenses: Flow<List<Expense>> = dao.getAllExpenses()

    fun addExpense(title: String, amount: Double) {
        viewModelScope.launch {
            dao.insertExpense(
                Expense(title = title, amount = amount)
            )
        }
    }
}
