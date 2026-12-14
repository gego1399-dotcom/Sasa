package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bÀ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/v1;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.v1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2011v1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2011v1 f28482a = new C2011v1();

    /* renamed from: b, reason: collision with root package name */
    public static final Qj.g f28483b = new Qj.g(0, 15, 1);

    /* renamed from: c, reason: collision with root package name */
    public static int f28484c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28485d = 1;

    public static String a(String str) {
        f28484c = (f28485d + 13) % 128;
        String i10 = j0.f.i(P28427.A6.f27341e.vD14832N6715(), "/", str);
        int i11 = f28485d;
        f28484c = (((i11 | 89) << 1) - (i11 ^ 89)) % 128;
        return i10;
    }
}
