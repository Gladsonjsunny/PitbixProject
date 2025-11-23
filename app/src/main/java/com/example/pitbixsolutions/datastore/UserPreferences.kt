package com.example.pitbixsolutions.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject


val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "data_store")

class UserPreferences @Inject constructor(
    @ApplicationContext context: Context
) {
    private val appContext = context.applicationContext

    val accessToken: Flow<String?>
        get() = appContext.dataStore.data.map { preferences ->
            preferences[ACCESS_TOKEN]
        }
    val isLoginIn: Flow<Boolean?>
        get() = appContext.dataStore.data.map { preferences ->
            preferences[IS_LOGIN]
        }

    val userEmail: Flow<String?>
        get() = appContext.dataStore.data.map { preferences ->
            preferences[EMAIL]
        }

    val userPassword: Flow<String?>
        get() = appContext.dataStore.data.map { preferences ->
            preferences[PASSWORD]
        }



    suspend fun saveProfileImage(profileImage: String) {
        appContext.dataStore.edit { preferences ->
            preferences[PROFILE_IMAGE] = profileImage
        }
    }


    suspend fun saveEmailPassword(email:String,password:String){
        appContext.dataStore.edit {
            it[EMAIL] = email
            it[PASSWORD] = password
        }
    }

    suspend fun savePushNotification(value:String){
        appContext.dataStore.edit {
            it[PUSH_NOTIFICATION] = value
        }
    }

    suspend fun saveIsLogin(isLoginIn:Boolean){
        appContext.dataStore.edit {
            it[IS_LOGIN] = isLoginIn
        }
    }




    suspend fun saveContractDetails(unitID:String,contractID:String,contractName: String,contractDate: String){
        appContext.dataStore.edit {
            it[UNIT_ID] = unitID
            it[CONTRACT_ID] = contractID
            it[CONTRACT_NUMBER] = contractName
            it[CONTRACT_END_DATE] = contractDate
        }
    }

    suspend fun saveLoginDetails(accessToken:String){
        appContext.dataStore.edit {
            it[ACCESS_TOKEN] = accessToken
        }
    }

    suspend fun clear() {
        appContext.dataStore.edit { preferences ->
            preferences.clear()
        }
    }

    suspend fun clearAllExceptSomeData() {
        val currentTheme = appContext.dataStore.data.first()[THEME_KEY]
        val currentSliderValue = appContext.dataStore.data.first()[SLIDER_VALUE]
        val currentAppLanguage = appContext.dataStore.data.first()[APP_LANGUAGE]
        val currentEmail = appContext.dataStore.data.first()[EMAIL]
        val currentPassword = appContext.dataStore.data.first()[PASSWORD]
        val currentNotificationStatus=appContext.dataStore.data.first()[PUSH_NOTIFICATION]
        appContext.dataStore.edit { prefs ->
            prefs.clear() // Clear all preferences
            if (currentTheme != null) {
                prefs[THEME_KEY] = currentTheme
            }
            if (currentSliderValue != null) {
                prefs[SLIDER_VALUE] = currentSliderValue
            }
            if (currentAppLanguage != null) {
                prefs[APP_LANGUAGE] = currentAppLanguage
            }
            if (currentEmail != null) {
                prefs[EMAIL] = currentEmail
            }
            if (currentPassword != null) {
                prefs[PASSWORD] = currentPassword
            }
            if (currentNotificationStatus != null) {
                prefs[PUSH_NOTIFICATION] = currentNotificationStatus
            }
        }
    }

    companion object {
        private val ACCESS_TOKEN = stringPreferencesKey("access_token")
        private val IS_LOGIN = booleanPreferencesKey("is_login_in")
        private val THEME_KEY = stringPreferencesKey("app_theme")
        private val SLIDER_VALUE = floatPreferencesKey("slider_value")
        private val APP_LANGUAGE = stringPreferencesKey("app_language")
        private val EMAIL = stringPreferencesKey("email")
        private val PASSWORD = stringPreferencesKey("password")
        private val PAGE = stringPreferencesKey("page")
        private val UNIT_ID = stringPreferencesKey("unit_id")
        private val CONTRACT_ID = stringPreferencesKey("contract_id")
        private val CONTRACT_NUMBER = stringPreferencesKey("contract_number")
        private val CONTRACT_END_DATE = stringPreferencesKey("contract_end_date")
        private val DISPLAY_NAME = stringPreferencesKey("display_name")
        private val TENANT_ID = stringPreferencesKey("tenant_id")
        private val PROFILE_IMAGE = stringPreferencesKey("profile_image")
        private val COMPANY_ID = stringPreferencesKey("company_id")
        private val BRANCH_ID = stringPreferencesKey("branch_id")
        private val USER_TENANT_TYPE = stringPreferencesKey("user_tenant_type")
        private val USER_ID = stringPreferencesKey("user_id")
        private val PUSH_NOTIFICATION = stringPreferencesKey("push_notification")
    }
}