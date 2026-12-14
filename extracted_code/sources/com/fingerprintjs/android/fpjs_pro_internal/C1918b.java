package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.component2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bÀ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/b;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1918b {

    /* renamed from: a, reason: collision with root package name */
    public static final C1918b f27934a = new C1918b();

    /* renamed from: b, reason: collision with root package name */
    public static final String f27935b = P28427.C1811n.f27644e.vD14832N6715();

    /* renamed from: c, reason: collision with root package name */
    public static int f27936c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27937d = 1;

    static {
        if (123 % 2 == 0) {
            throw null;
        }
    }

    public static gF31878 a(Long l10) {
        int i10 = f27936c;
        f27937d = (((i10 | 63) << 1) - (i10 ^ 63)) % 128;
        String str = f27935b;
        if (l10 != null) {
            V1 v12 = new V1(l10.toString(), str);
            f27937d = (f27936c + 11) % 128;
            return v12;
        }
        U1 u12 = new U1(str, null, component2.b.a.f27999f);
        int i11 = f27937d + 87;
        f27936c = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 92 / 0;
        }
        return u12;
    }
}
