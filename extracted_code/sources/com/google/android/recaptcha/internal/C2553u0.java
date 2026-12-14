package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.u0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2553u0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC2552u f32671a;

    /* renamed from: b, reason: collision with root package name */
    public final String f32672b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f32673c;

    /* renamed from: d, reason: collision with root package name */
    public final int f32674d;

    public C2553u0(AbstractC2552u abstractC2552u, String str, Object[] objArr) {
        this.f32671a = abstractC2552u;
        this.f32672b = str;
        this.f32673c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f32674d = charAt;
            return;
        }
        int i10 = charAt & 8191;
        int i11 = 1;
        int i12 = 13;
        while (true) {
            int i13 = i11 + 1;
            char charAt2 = str.charAt(i11);
            if (charAt2 < 55296) {
                this.f32674d = i10 | (charAt2 << i12);
                return;
            } else {
                i10 |= (charAt2 & 8191) << i12;
                i12 += 13;
                i11 = i13;
            }
        }
    }

    public final int a() {
        int i10 = this.f32674d;
        if ((i10 & 1) != 0) {
            return 1;
        }
        return (i10 & 4) == 4 ? 3 : 2;
    }
}
