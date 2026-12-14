package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.os.Process;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class A3 {

    /* renamed from: b, reason: collision with root package name */
    public static int f26954b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f26955c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f26956d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f26957e = 1;

    /* renamed from: a, reason: collision with root package name */
    public final Context f26958a;

    public A3(Context context) {
        this.f26958a = context;
    }

    public static final boolean a(A3 a32, String str) {
        int i10 = (f26957e + 71) % 128;
        f26956d = i10;
        f26957e = ((i10 & 81) + (i10 | 81)) % 128;
        int c2 = F1.b.c(a32.f26958a, str);
        boolean z5 = false;
        if (c2 == 0) {
            int i11 = f26957e + 79;
            f26956d = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 2 / 0;
            }
            z5 = true;
        }
        f26957e = (f26956d + 61) % 128;
        return z5;
    }

    public static int b() {
        int i10 = f26954b;
        int i11 = i10 % 8802833;
        f26954b = i10 + 1;
        if (i11 != 0) {
            return f26955c;
        }
        int myTid = Process.myTid();
        f26955c = myTid;
        return myTid;
    }

    public final List c() {
        try {
            Object[] objArr = {0L, r0, r0, new z3(this), 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(-1815327613);
            if (e10 == null) {
                char c2 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 40618);
                int minimumFlingVelocity = 52 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                int i10 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 221;
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(c2, minimumFlingVelocity, i10, -1707113179, "setPivotYN16904", new Class[]{cls, cls2, cls2, Function1.class, Integer.TYPE, Object.class});
            }
            List list = (List) component13.vD14832N6715((N14263A23323) ((Method) e10).invoke(null, objArr), CollectionsKt.emptyList());
            int i11 = f26957e;
            f26956d = ((i11 ^ 115) + ((i11 & 115) << 1)) % 128;
            return list;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
