package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.ContentResolver;
import android.graphics.Color;
import android.os.Process;
import android.util.TypedValue;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class L2 {

    /* renamed from: b, reason: collision with root package name */
    public static int f27243b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f27244c = 1;

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f27245a;

    public L2(ContentResolver contentResolver) {
        this.f27245a = contentResolver;
    }

    public final String a() {
        try {
            Object[] objArr = {0L, r0, r0, new K2(this), 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(373658851);
            if (e10 == null) {
                int rgb = Color.rgb(0, 0, 0) + 16777268;
                int i10 = (TypedValue.complexToFloat(0) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(0) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 904;
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), rgb, i10, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke = ((Method) e10).invoke(null, objArr);
            if (Result.m72isFailureimpl(invoke)) {
                f27243b = (f27244c + 17) % 128;
                invoke = "";
            } else {
                int i11 = f27243b;
                f27244c = ((i11 & 67) + (i11 | 67)) % 128;
            }
            String str = (String) invoke;
            int i12 = f27243b;
            f27244c = (((i12 | 53) << 1) - (i12 ^ 53)) % 128;
            return str;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
