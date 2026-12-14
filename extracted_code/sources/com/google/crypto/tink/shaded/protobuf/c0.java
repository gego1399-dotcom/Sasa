package com.google.crypto.tink.shaded.protobuf;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC2606a f32920a;

    /* renamed from: b, reason: collision with root package name */
    public final String f32921b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f32922c;

    /* renamed from: d, reason: collision with root package name */
    public final int f32923d;

    public c0(AbstractC2606a abstractC2606a, String str, Object[] objArr) {
        this.f32920a = abstractC2606a;
        this.f32921b = str;
        this.f32922c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f32923d = charAt;
            return;
        }
        int i10 = charAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char charAt2 = str.charAt(i12);
            if (charAt2 < 55296) {
                this.f32923d = i10 | (charAt2 << i11);
                return;
            } else {
                i10 |= (charAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }
}
