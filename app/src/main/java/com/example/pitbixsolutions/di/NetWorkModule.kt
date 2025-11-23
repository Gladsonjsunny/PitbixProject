package com.example.pitbixsolutions.di

import com.example.pitbixsolutions.data.dataSource.remote.ApiService
import com.example.pitbixsolutions.data.repository.remote.login_repo.LoginRepository
import com.example.pitbixsolutions.data.repository.remote.login_repo.LoginRepositoryImpl
import com.example.pitbixsolutions.data.repository.remote.employee_repo.EmployeeRepository
import com.example.pitbixsolutions.data.repository.remote.employee_repo.EmployeeRepositoryImpl
import com.example.pitbixsolutions.utility.Constant.BASE_URL_PRO
import com.example.pitbixsolutions.utility.Constant.TIMEOUT_SECONDS
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton



@Module
@InstallIn(SingletonComponent::class)
object NetWorkModule {

    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(loggingInterceptor: HttpLoggingInterceptor): OkHttpClient {
        return OkHttpClient.Builder()
            .callTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .connectTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .readTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .writeTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .addInterceptor(loggingInterceptor) // Add logging interceptor for debugging
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofitInstance(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL_PRO)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideLoginApi(retrofit: Retrofit): ApiService{
        return retrofit.create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideEmployeeRepository(api: ApiService): EmployeeRepository {
        return EmployeeRepositoryImpl(api)
    }

    @Provides
    @Singleton
    fun provideLoginRepository(api: ApiService): LoginRepository {
        return LoginRepositoryImpl(api)
    }


}