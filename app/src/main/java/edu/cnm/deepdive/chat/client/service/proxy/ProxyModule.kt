package edu.cnm.deepdive.chat.client.service.proxy

import android.content.Context
import com.squareup.moshi.Moshi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import edu.cnm.deepdive.chat.client.R
import edu.cnm.deepdive.chat.client.service.conversion.InstantStringConverter
import edu.cnm.deepdive.chat.client.service.conversion.UuidStringConverter
import jakarta.inject.Singleton
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

@Module
@InstallIn(SingletonComponent::class)
class ProxyModule {

    @Provides
    fun provideMoshi(
        instantAdapter: InstantStringConverter,
        uuidAdapter: UuidStringConverter,
    ): Moshi =
        Moshi.Builder()
            .add(instantAdapter)
            .add(uuidAdapter)
            .build()

    @Provides
    fun provideInterceptor(@ApplicationContext context: Context): HttpLoggingInterceptor {
        val logLevel =
            HttpLoggingInterceptor.Level.valueOf(context.getString(R.string.log_level).uppercase())
        return HttpLoggingInterceptor().setLevel(logLevel)
    }

    @Provides
    fun provideClient(interceptor: HttpLoggingInterceptor): OkHttpClient =
        OkHttpClient.Builder()
            .addNetworkInterceptor(interceptor)
            .build()

    @Provides
    fun provideRetrofit(
        @ApplicationContext context: Context,
        moshi: Moshi,
        client: OkHttpClient
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl(context.getString(R.string.base_url))
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .client(client)
            .build()
    }

    @Provides
    @Singleton
    fun provideChatApi(retrofit: Retrofit): ChatApi =
        retrofit.create(ChatApi::class.java)

}