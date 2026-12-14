package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.j3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1962j3 {

    /* renamed from: c, reason: collision with root package name */
    public static int f28243c = 1;

    /* renamed from: d, reason: collision with root package name */
    public static int f28244d;

    /* renamed from: e, reason: collision with root package name */
    public static int f28245e;

    /* renamed from: a, reason: collision with root package name */
    public final bh f28246a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f28247b;

    public C1962j3(bh bhVar, Context context) {
        this.f28246a = bhVar;
        this.f28247b = context;
    }

    public static int a() {
        int i10 = f28244d;
        int i11 = i10 % 5333299;
        f28244d = i10 + 1;
        if (i11 != 0) {
            return f28245e;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f28245e = freeMemory;
        return freeMemory;
    }

    public static final /* synthetic */ Context b(C1962j3 c1962j3) {
        int i10 = f28243c;
        int i11 = (((i10 | 83) << 1) - (i10 ^ 83)) % 128;
        Context context = c1962j3.f28247b;
        int i12 = (i11 & 35) + (i11 | 35);
        f28243c = i12 % 128;
        if (i12 % 2 != 0) {
            return context;
        }
        throw null;
    }

    public static final /* synthetic */ bh d(C1962j3 c1962j3) {
        int i10 = f28243c;
        bh bhVar = c1962j3.f28246a;
        if ((i10 + 125) % 2 == 0) {
            return bhVar;
        }
        throw null;
    }

    public final N14263A23323 c() {
        try {
            Object[] objArr = {0L, new C1957i3(this), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (TextUtils.getCapsMode("", 0, 0) + 40619), (-16777164) - Color.rgb(0, 0, 0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 221, 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            N14263A23323 n14263a23323 = (N14263A23323) ((Method) e10).invoke(null, objArr);
            int i10 = f28243c;
            if (((i10 & 3) + (i10 | 3)) % 2 == 0) {
                return n14263a23323;
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
