package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.y0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2022y0 {

    /* renamed from: b, reason: collision with root package name */
    public static int f28536b;

    /* renamed from: a, reason: collision with root package name */
    public final bh f28537a;

    public C2022y0(bh bhVar) {
        this.f28537a = bhVar;
    }

    public final N14263A23323 a() {
        try {
            Object[] objArr = {0L, new C2018x0(this), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (40619 - TextUtils.getOffsetBefore("", 0)), 52 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 222 - Color.argb(0, 0, 0, 0), 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            N14263A23323 n14263a23323 = (N14263A23323) ((Method) e10).invoke(null, objArr);
            int i10 = f28536b;
            if (((i10 ^ LocationRequest.PRIORITY_NO_POWER) + ((i10 & LocationRequest.PRIORITY_NO_POWER) << 1)) % 2 != 0) {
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
