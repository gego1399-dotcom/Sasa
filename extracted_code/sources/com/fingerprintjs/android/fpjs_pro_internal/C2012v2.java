package com.fingerprintjs.android.fpjs_pro_internal;

import java.util.List;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.v2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2012v2 {

    /* renamed from: c, reason: collision with root package name */
    public static int f28486c;

    /* renamed from: a, reason: collision with root package name */
    public final List f28487a;

    /* renamed from: b, reason: collision with root package name */
    public final List f28488b;

    public C2012v2(List list, List list2) {
        this.f28487a = list;
        this.f28488b = list2;
    }

    public final List a() {
        int i10 = f28486c;
        int i11 = ((i10 ^ 7) + ((i10 & 7) << 1)) % 2;
        List list = this.f28487a;
        if (i11 == 0) {
            int i12 = 6 / 0;
        }
        return list;
    }

    public final List b() {
        int i10 = f28486c;
        int i11 = ((i10 | 125) << 1) - (i10 ^ 125);
        int i12 = i11 % 128;
        if (i11 % 2 == 0) {
            int i13 = 80 / 0;
        }
        int i14 = (i12 & 115) + (i12 | 115);
        f28486c = i14 % 128;
        if (i14 % 2 == 0) {
            return this.f28488b;
        }
        throw null;
    }
}
