package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.component2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bÀ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/B2;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class B2 {

    /* renamed from: a, reason: collision with root package name */
    public static final B2 f26988a = new B2();

    /* renamed from: b, reason: collision with root package name */
    public static final String f26989b = P28427.A.f27334e.vD14832N6715();

    /* renamed from: c, reason: collision with root package name */
    public static int f26990c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f26991d = 1;

    static {
        if (123 % 2 == 0) {
            throw null;
        }
    }

    public static gF31878 a(Long l10) {
        f26991d = (f26990c + 15) % 128;
        String str = f26989b;
        if (l10 == null) {
            return new U1(str, null, component2.b.a.f27999f);
        }
        V1 v12 = new V1(l10.toString(), str);
        int i10 = f26991d + 31;
        f26990c = i10 % 128;
        if (i10 % 2 == 0) {
            return v12;
        }
        throw null;
    }
}
