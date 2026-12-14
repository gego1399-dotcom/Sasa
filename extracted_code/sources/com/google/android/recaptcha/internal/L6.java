package com.google.android.recaptcha.internal;

import D.C0231d;
import java.security.GeneralSecurityException;
import kotlin.coroutines.Continuation;
import nl.AbstractC4453d;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class L6 implements O6, I2 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f31829a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f31830b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f31831c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f31832d;

    /* renamed from: e, reason: collision with root package name */
    public Object f31833e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f31834f;

    public L6(C2602z4 c2602z4, D3 d32, com.google.android.gms.auth.api.signin.internal.i iVar, E3 e32, C2446i0 c2446i0) {
        this.f31829a = c2602z4;
        this.f31830b = d32;
        this.f31831c = iVar;
        this.f31834f = e32;
        this.f31832d = c2446i0;
    }

    public static L6 a(String str, E e10, U5 u52, U5 u53, Integer num) {
        if (u53.equals(U5.n)) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        int i10 = U6.f32085a;
        byte[] bArr = new byte[str.length()];
        for (int i11 = 0; i11 < str.length(); i11++) {
            char charAt = str.charAt(i11);
            if (charAt < '!' || charAt > '~') {
                StringBuilder sb2 = new StringBuilder(String.valueOf(charAt).length() + 33);
                sb2.append("Not a printable ASCII character: ");
                sb2.append(charAt);
                throw new GeneralSecurityException(sb2.toString());
            }
            bArr[i11] = (byte) charAt;
        }
        return new L6(str, C2534s.a(bArr), e10, u52, u53, num);
    }

    @Override // com.google.android.recaptcha.internal.I2
    public C2548t4 c(long j10, C2554u1 c2554u1) {
        return new C2548t4(65, new C0231d(this, j10, c2554u1, (Continuation) null, 8), null);
    }

    @Override // com.google.android.recaptcha.internal.I2
    public C2548t4 d(String str, String str2, C2501o1 c2501o1, long j10) {
        return new C2548t4(66, new F2(this, str, str2, c2501o1, j10, null), null);
    }

    @Override // com.google.android.recaptcha.internal.I2
    public C2557u4 e(String str, String str2) {
        return new C2557u4(new P.L(this, str, str2, (Continuation) null, 1));
    }

    public L6(String str, C2534s c2534s, E e10, U5 u52, U5 u53, Integer num) {
        this.f31829a = str;
        this.f31830b = c2534s;
        this.f31831c = e10;
        this.f31832d = u52;
        this.f31833e = u53;
        this.f31834f = num;
    }

    public L6(C2446i0 c2446i0, D2 d22, J4 j42, C5066c c5066c, E3 e32) {
        this.f31829a = c2446i0;
        this.f31830b = d22;
        this.f31831c = j42;
        this.f31832d = c5066c;
        this.f31834f = e32;
        this.f31833e = AbstractC4453d.a();
    }
}
