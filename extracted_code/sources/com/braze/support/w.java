package com.braze.support;

import c6.C1594g;
import com.braze.support.BrazeLogger;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f25351a = new w();

    public static final String a(String key) {
        Intrinsics.d(key, "key");
        try {
            InputStream inputStream = Runtime.getRuntime().exec(new String[]{"/system/bin/getprop", key}).getInputStream();
            Intrinsics.c(inputStream, "getInputStream(...)");
            return new BufferedReader(new InputStreamReader(inputStream, kotlin.text.a.f50919a), JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE).readLine();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25351a, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1594g(1), 4, (Object) null);
            return "";
        }
    }

    public static final String a() {
        return "Caught exception while trying to read BrazeLogger tag from system properties.";
    }
}
