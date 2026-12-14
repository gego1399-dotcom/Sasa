package com.fingerprintjs.android.fpjs_pro_internal;

import java.util.List;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2021y extends F3<List<? extends C2020x2>> {

    /* renamed from: b, reason: collision with root package name */
    public static int f28534b;

    /* renamed from: a, reason: collision with root package name */
    public final List f28535a;

    public C2021y(List list) {
        super(null);
        this.f28535a = list;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.F3
    public final Object a() {
        int i10 = f28534b + 25;
        int i11 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        int i12 = (i11 ^ 85) + ((i11 & 85) << 1);
        f28534b = i12 % 128;
        int i13 = i12 % 2;
        List list = this.f28535a;
        if (i13 != 0) {
            int i14 = 83 / 0;
        }
        return list;
    }
}
