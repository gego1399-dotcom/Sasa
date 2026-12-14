package com.fingerprintjs.android.fpjs_pro_internal;

import android.media.AudioTrack;
import android.view.View;
import android.view.ViewConfiguration;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.t1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2003t1 implements cd {

    /* renamed from: a, reason: collision with root package name */
    public static int f28438a;

    /* renamed from: b, reason: collision with root package name */
    public static int f28439b;

    public static int a() {
        int i10 = f28438a;
        int i11 = i10 % 5965575;
        f28438a = i10 + 1;
        if (i11 != 0) {
            return f28439b;
        }
        int a2 = Rh.C.a(804807618);
        f28439b = a2;
        return a2;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.cd
    public final N14263A23323 component5(byte[] bArr) {
        try {
            Object[] objArr = {0L, new C1995r1(bArr), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (40619 - (ViewConfiguration.getTouchSlop() >> 8)), 52 - (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), View.MeasureSpec.getSize(0) + 222, 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            return (N14263A23323) ((Method) e10).invoke(null, objArr);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
