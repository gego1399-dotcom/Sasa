package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.w0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2090w0 {

    /* renamed from: a, reason: collision with root package name */
    public final M f29470a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f29471b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29472c;

    public C2090w0(M0 m02, Object[] objArr) {
        this.f29470a = m02;
        this.f29471b = objArr;
        char charAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0);
        if (charAt < 55296) {
            this.f29472c = charAt;
            return;
        }
        int i10 = charAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char charAt2 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i11);
            if (charAt2 < 55296) {
                this.f29472c = i10 | (charAt2 << i12);
                return;
            } else {
                i10 |= (charAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }
}
