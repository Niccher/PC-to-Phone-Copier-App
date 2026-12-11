package com.niccher.p2p_copier_app.utils;

import android.content.Context;
import android.os.Build;

import com.niccher.p2p_copier_app.BuildConfig;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ServiceGenerator {

    private static Retrofit retrofit = null;
    private static String lastBaseUrl = null;
    private static final Object lock = new Object();

    public static <S> S createService(Class<S> serviceClass, Context context) {
        String baseUrl = Konstants.Companion.getBaseUrl(context);
        synchronized (lock) {
            if (retrofit == null || !baseUrl.equals(lastBaseUrl)) {
                lastBaseUrl = baseUrl;
                retrofit = new Retrofit.Builder()
                        .baseUrl(baseUrl)
                        .addConverterFactory(GsonConverterFactory.create())
                        .client(getOkHttpClient(context))
                        .build();
            }
        }
        return retrofit.create(serviceClass);
    }

    public static void rebuildService(Context context) {
        Konstants.loadBackendConfig(context);
        synchronized (lock) {
            retrofit = null;
            lastBaseUrl = null;
        }
    }

    public static OkHttpClient getUnsafeOkHttpClient() {
        return getOkHttpClient(null);
    }

    public static OkHttpClient getUnsafeOkHttpClient(final Context context) {
        return getOkHttpClient(context);
    }

    public static OkHttpClient getOkHttpClient(final Context context) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS);

        if (BuildConfig.DEBUG) {
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.HEADERS);
            builder.addInterceptor(logging);
        }

        if (context != null) {
            builder.addInterceptor(new Interceptor() {
                @Override
                public Response intercept(Chain chain) throws IOException {
                    Request original = chain.request();
                    String uuid = Helpers.get_prefs_dev("dev_uuid", context);
                    if (uuid == null) uuid = "";

                    Request.Builder reqBuilder = original.newBuilder()
                            .header("X-Device-UUID", uuid)
                            .header("X-Device-Brand", String.valueOf(Build.BRAND))
                            .header("X-Device-Model", String.valueOf(Build.MODEL))
                            .header("X-Device-OS", "Android " + Build.VERSION.RELEASE)
                            .header("X-Device-Fingerprint", String.valueOf(Build.FINGERPRINT))
                            .header("X-App-Version", BuildConfig.APP_VERSION)
                            .header("X-App-Build", String.valueOf(BuildConfig.APP_VERSION_CODE));

                    return chain.proceed(reqBuilder.build());
                }
            });
        }

        return builder.build();
    }
}
