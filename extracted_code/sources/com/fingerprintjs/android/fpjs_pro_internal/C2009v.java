package com.fingerprintjs.android.fpjs_pro_internal;

import java.util.List;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2009v extends F3<List<? extends C1923c>> {

    /* renamed from: b, reason: collision with root package name */
    public static int f28478b;

    /* renamed from: a, reason: collision with root package name */
    public final List f28479a;

    public C2009v(List list) {
        super(null);
        this.f28479a = list;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.F3
    public final Object a() {
        int i10 = f28478b;
        int i11 = ((((i10 | 97) << 1) - (i10 ^ 97)) % 128) + 121;
        f28478b = i11 % 128;
        if (i11 % 2 == 0) {
            return this.f28479a;
        }
        throw null;
    }
}
