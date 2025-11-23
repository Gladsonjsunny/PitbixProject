package com.example.pitbixsolutions.utility.networkconnection

sealed class ConnectionState {
    data object Available : ConnectionState()
    data object Unavailable : ConnectionState()
    data object Weak : ConnectionState()
}