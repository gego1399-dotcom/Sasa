package com.google.android.recaptcha.internal;

import java.security.GeneralSecurityException;

/* loaded from: classes3.dex */
public final class Q7 extends j8 {

    /* renamed from: d, reason: collision with root package name */
    public final M7 f31936d;

    /* renamed from: e, reason: collision with root package name */
    public final C2534s f31937e;

    /* renamed from: f, reason: collision with root package name */
    public final C2534s f31938f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f31939g;

    public Q7(M7 m72, C2534s c2534s, C2534s c2534s2, Integer num) {
        this.f31936d = m72;
        this.f31937e = c2534s;
        this.f31938f = c2534s2;
        this.f31939g = num;
    }

    public static Q7 I(U5 u52, C2534s c2534s, Integer num) {
        C2534s a2;
        String str = u52.f32084b;
        byte[] bArr = c2534s.f32619a;
        M7 m72 = new M7(u52);
        U5 u53 = U5.f32053C;
        if (!u52.equals(u53) && num == null) {
            throw new GeneralSecurityException(Rh.C.u(new StringBuilder(str.length() + 62), "For given Variant ", str, " the value of idRequirement must be non-null"));
        }
        if (u52.equals(u53) && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (bArr.length != 32) {
            int length = bArr.length;
            throw new GeneralSecurityException(A.B.j(length, "Ed25519 key must be constructed with key of length 32 bytes, not ", new StringBuilder(String.valueOf(length).length() + 65)));
        }
        if (u52 == u53) {
            a2 = C6.f31571a;
        } else if (u52 == U5.f32051A || u52 == U5.f32052B) {
            a2 = C6.a(num.intValue());
        } else {
            if (u52 != U5.f32082z) {
                throw new IllegalStateException("Unknown Variant: ".concat(str));
            }
            a2 = C6.b(num.intValue());
        }
        return new Q7(m72, c2534s, a2, num);
    }

    @Override // com.google.android.recaptcha.internal.j8
    public final C2534s H() {
        return this.f31938f;
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final /* synthetic */ W5 d() {
        return this.f31936d;
    }

    @Override // com.google.android.recaptcha.internal.M6
    public final Integer m() {
        return this.f31939g;
    }
}
