package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.graphics.ImageFormat;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class Z {

    /* renamed from: c, reason: collision with root package name */
    public static int f27864c;

    /* renamed from: a, reason: collision with root package name */
    public final bh f27865a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f27866b;

    public Z(bh bhVar, Context context) {
        this.f27865a = bhVar;
        this.f27866b = context;
    }

    public static final /* synthetic */ bh b(Z z5) {
        int i10 = f27864c;
        int i11 = ((i10 ^ 121) + ((i10 & 121) << 1)) % 128;
        bh bhVar = z5.f27865a;
        int i12 = (i11 & LocationRequest.PRIORITY_NO_POWER) + (i11 | LocationRequest.PRIORITY_NO_POWER);
        f27864c = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 55 / 0;
        }
        return bhVar;
    }

    public final N14263A23323 a() {
        try {
            Object[] objArr = {0L, new Y(this), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (TextUtils.getOffsetAfter("", 0) + 40619), ImageFormat.getBitsPerPixel(0) + 53, 223 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            N14263A23323 n14263a23323 = (N14263A23323) ((Method) e10).invoke(null, objArr);
            if ((f27864c + 123) % 2 == 0) {
                int i10 = 48 / 0;
            }
            return n14263a23323;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
