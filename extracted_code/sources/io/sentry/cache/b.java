package io.sentry.cache;

import com.adjust.sdk.Constants;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f49020a = Charset.forName(Constants.ENCODING);

    public static void a(SentryAndroidOptions sentryAndroidOptions, String str, String str2) {
        File b7 = b(str, sentryAndroidOptions);
        if (b7 == null) {
            sentryAndroidOptions.getLogger().n(SentryLevel.INFO, "Cache dir is not set, cannot delete from scope cache", new Object[0]);
            return;
        }
        File file = new File(b7, str2);
        sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "Deleting %s from scope cache", str2);
        if (file.delete()) {
            return;
        }
        sentryAndroidOptions.getLogger().n(SentryLevel.INFO, "Failed to delete: %s", file.getAbsolutePath());
    }

    public static File b(String str, SentryOptions sentryOptions) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        File file = new File(cacheDirPath, str);
        file.mkdirs();
        return file;
    }

    public static Object c(SentryOptions sentryOptions, String str, String str2, Class cls) {
        File b7 = b(str, sentryOptions);
        if (b7 == null) {
            sentryOptions.getLogger().n(SentryLevel.INFO, "Cache dir is not set, cannot read from scope cache", new Object[0]);
            return null;
        }
        File file = new File(b7, str2);
        if (!file.exists()) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "No entry stored for %s", str2);
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f49020a));
            try {
                Object d7 = sentryOptions.getSerializer().d(bufferedReader, cls);
                bufferedReader.close();
                return d7;
            } finally {
            }
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Error reading entity from scope cache: %s", str2);
            return null;
        }
    }

    public static void d(SentryOptions sentryOptions, Object obj, String str, String str2) {
        File b7 = b(str, sentryOptions);
        if (b7 == null) {
            sentryOptions.getLogger().n(SentryLevel.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(b7, str2));
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, f49020a));
                try {
                    sentryOptions.getSerializer().b(obj, bufferedWriter);
                    bufferedWriter.close();
                    fileOutputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Error persisting entity: %s", str2);
        }
    }
}
