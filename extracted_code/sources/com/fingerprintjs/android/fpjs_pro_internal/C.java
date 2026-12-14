package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/Q0;", "b", "()Lcom/fingerprintjs/android/fpjs_pro_internal/Q0;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class C extends Lambda implements Function0<Q0> {

    /* renamed from: d, reason: collision with root package name */
    public static int f26996d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f26997e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f26998c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(F f6) {
        super(0);
        this.f26998c = f6;
    }

    public final Q0 b() {
        int i10 = f26997e;
        f26996d = (((i10 | 5) << 1) - (i10 ^ 5)) % 128;
        int i11 = F.f27116F;
        K0 k02 = this.f26998c.f27123c;
        F.f27115E = ((i11 ^ 55) + ((i11 & 55) << 1)) % 128;
        W2.o oVar = (W2.o) k02;
        oVar.getClass();
        try {
            Object[] objArr = {0L, r0, r0, new J0(oVar), 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(-1815327613);
            if (e10 == null) {
                char longPressTimeout = (char) (40619 - (ViewConfiguration.getLongPressTimeout() >> 16));
                int green = 52 - Color.green(0);
                int bitsPerPixel = 221 - ImageFormat.getBitsPerPixel(0);
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(longPressTimeout, green, bitsPerPixel, -1707113179, "setPivotYN16904", new Class[]{cls, cls2, cls2, Function1.class, Integer.TYPE, Object.class});
            }
            Q0 q02 = (Q0) component13.vD14832N6715((N14263A23323) ((Method) e10).invoke(null, objArr), new Q0(null, null, null));
            int i12 = W2.o.f17400d;
            int i13 = (i12 & 37) + (i12 | 37);
            W2.o.f17401e = i13 % 128;
            if (i13 % 2 == 0) {
                throw null;
            }
            int i14 = f26996d;
            int i15 = (i14 & 71) + (i14 | 71);
            f26997e = i15 % 128;
            if (i15 % 2 != 0) {
                return q02;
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

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Q0 invoke() {
        int i10 = f26996d;
        int i11 = (i10 & 63) + (i10 | 63);
        f26997e = i11 % 128;
        int i12 = i11 % 2;
        Q0 b7 = b();
        if (i12 == 0) {
            int i13 = 17 / 0;
        }
        return b7;
    }
}
