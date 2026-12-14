package com.google.protobuf;

/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC2668m0 f33537a;

    /* renamed from: b, reason: collision with root package name */
    public final String f33538b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f33539c;

    /* renamed from: d, reason: collision with root package name */
    public final int f33540d;

    public x0(InterfaceC2668m0 interfaceC2668m0, String str, Object[] objArr) {
        this.f33537a = interfaceC2668m0;
        this.f33538b = str;
        this.f33539c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f33540d = charAt;
            return;
        }
        int i10 = charAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char charAt2 = str.charAt(i12);
            if (charAt2 < 55296) {
                this.f33540d = i10 | (charAt2 << i11);
                return;
            } else {
                i10 |= (charAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }
}
