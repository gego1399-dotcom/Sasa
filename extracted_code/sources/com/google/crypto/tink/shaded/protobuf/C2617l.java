package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.crypto.tink.shaded.protobuf.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2617l implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final C2616k f32951a;

    /* renamed from: b, reason: collision with root package name */
    public int f32952b;

    /* renamed from: c, reason: collision with root package name */
    public int f32953c;

    /* renamed from: d, reason: collision with root package name */
    public int f32954d = 0;

    public C2617l(C2616k c2616k) {
        Charset charset = E.f32869a;
        this.f32951a = c2616k;
        c2616k.f30083c = this;
    }

    public static void Q(int i10) {
        if ((i10 & 3) != 0) {
            throw F.e();
        }
    }

    public static void R(int i10) {
        if ((i10 & 7) != 0) {
            throw F.e();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final long A() {
        P(0);
        return com.google.android.gms.internal.measurement.Y.b(this.f32951a.R());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final String B() {
        P(2);
        C2616k c2616k = this.f32951a;
        int Q7 = c2616k.Q();
        if (Q7 > 0) {
            int i10 = c2616k.f32944e;
            int i11 = c2616k.f32946g;
            if (Q7 <= i10 - i11) {
                String str = new String(c2616k.f32943d, i11, Q7, E.f32870b);
                c2616k.f32946g += Q7;
                return str;
            }
        }
        if (Q7 == 0) {
            return "";
        }
        if (Q7 < 0) {
            throw F.d();
        }
        throw F.f();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final int C() {
        int i10 = this.f32954d;
        if (i10 != 0) {
            this.f32952b = i10;
            this.f32954d = 0;
        } else {
            this.f32952b = this.f32951a.T();
        }
        int i11 = this.f32952b;
        if (i11 == 0 || i11 == this.f32953c) {
            return Integer.MAX_VALUE;
        }
        return i11 >>> 3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void D(List list) {
        N(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void E(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof AbstractC2627w;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 2) {
                int Q7 = c2616k.Q();
                Q(Q7);
                int K5 = c2616k.K() + Q7;
                do {
                    list.add(Float.valueOf(Float.intBitsToFloat(c2616k.O())));
                } while (c2616k.K() < K5);
                return;
            }
            if (i10 != 5) {
                throw F.b();
            }
            do {
                list.add(Float.valueOf(Float.intBitsToFloat(c2616k.O())));
                if (c2616k.L()) {
                    return;
                } else {
                    T7 = c2616k.T();
                }
            } while (T7 == this.f32952b);
            this.f32954d = T7;
            return;
        }
        AbstractC2627w abstractC2627w = (AbstractC2627w) list;
        int i11 = this.f32952b & 7;
        if (i11 == 2) {
            int Q10 = c2616k.Q();
            Q(Q10);
            int K9 = c2616k.K() + Q10;
            do {
                abstractC2627w.n(Float.intBitsToFloat(c2616k.O()));
            } while (c2616k.K() < K9);
            return;
        }
        if (i11 != 5) {
            throw F.b();
        }
        do {
            abstractC2627w.n(Float.intBitsToFloat(c2616k.O()));
            if (c2616k.L()) {
                return;
            } else {
                T10 = c2616k.T();
            }
        } while (T10 == this.f32952b);
        this.f32954d = T10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final int F() {
        P(5);
        return this.f32951a.O();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void G(List list) {
        int T7;
        if ((this.f32952b & 7) != 2) {
            throw F.b();
        }
        do {
            list.add(o());
            C2616k c2616k = this.f32951a;
            if (c2616k.L()) {
                return;
            } else {
                T7 = c2616k.T();
            }
        } while (T7 == this.f32952b);
        this.f32954d = T7;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void H(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof AbstractC2621p;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 1) {
                do {
                    list.add(Double.valueOf(Double.longBitsToDouble(c2616k.P())));
                    if (c2616k.L()) {
                        return;
                    } else {
                        T7 = c2616k.T();
                    }
                } while (T7 == this.f32952b);
                this.f32954d = T7;
                return;
            }
            if (i10 != 2) {
                throw F.b();
            }
            int Q7 = c2616k.Q();
            R(Q7);
            int K5 = c2616k.K() + Q7;
            do {
                list.add(Double.valueOf(Double.longBitsToDouble(c2616k.P())));
            } while (c2616k.K() < K5);
            return;
        }
        AbstractC2621p abstractC2621p = (AbstractC2621p) list;
        int i11 = this.f32952b & 7;
        if (i11 == 1) {
            do {
                abstractC2621p.n(Double.longBitsToDouble(c2616k.P()));
                if (c2616k.L()) {
                    return;
                } else {
                    T10 = c2616k.T();
                }
            } while (T10 == this.f32952b);
            this.f32954d = T10;
            return;
        }
        if (i11 != 2) {
            throw F.b();
        }
        int Q10 = c2616k.Q();
        R(Q10);
        int K9 = c2616k.K() + Q10;
        do {
            abstractC2621p.n(Double.longBitsToDouble(c2616k.P()));
        } while (c2616k.K() < K9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void I(List list, e0 e0Var, r rVar) {
        int T7;
        int i10 = this.f32952b;
        if ((i10 & 7) != 3) {
            throw F.b();
        }
        do {
            list.add(L(e0Var, rVar));
            C2616k c2616k = this.f32951a;
            if (c2616k.L() || this.f32954d != 0) {
                return;
            } else {
                T7 = c2616k.T();
            }
        } while (T7 == i10);
        this.f32954d = T7;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final long J() {
        P(0);
        return this.f32951a.R();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final String K() {
        P(2);
        C2616k c2616k = this.f32951a;
        int Q7 = c2616k.Q();
        if (Q7 > 0) {
            int i10 = c2616k.f32944e;
            int i11 = c2616k.f32946g;
            if (Q7 <= i10 - i11) {
                String M8 = t0.f32975a.M(i11, Q7, c2616k.f32943d);
                c2616k.f32946g += Q7;
                return M8;
            }
        }
        if (Q7 == 0) {
            return "";
        }
        if (Q7 <= 0) {
            throw F.d();
        }
        throw F.f();
    }

    public final Object L(e0 e0Var, r rVar) {
        int i10 = this.f32953c;
        this.f32953c = ((this.f32952b >>> 3) << 3) | 4;
        try {
            Object c2 = e0Var.c();
            e0Var.f(c2, this, rVar);
            e0Var.a(c2);
            if (this.f32952b == this.f32953c) {
                return c2;
            }
            throw F.e();
        } finally {
            this.f32953c = i10;
        }
    }

    public final Object M(e0 e0Var, r rVar) {
        C2616k c2616k = this.f32951a;
        int Q7 = c2616k.Q();
        if (c2616k.f30081a >= c2616k.f30082b) {
            throw new F("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int M8 = c2616k.M(Q7);
        Object c2 = e0Var.c();
        c2616k.f30081a++;
        e0Var.f(c2, this, rVar);
        e0Var.a(c2);
        if (c2616k.f32948i != 0) {
            throw new F("Protocol message end-group tag did not match expected tag.");
        }
        c2616k.f30081a--;
        c2616k.f32949j = M8;
        c2616k.U();
        return c2;
    }

    public final void N(List list, boolean z5) {
        int T7;
        int T10;
        if ((this.f32952b & 7) != 2) {
            throw F.b();
        }
        boolean z6 = list instanceof I;
        C2616k c2616k = this.f32951a;
        if (!z6 || z5) {
            do {
                list.add(z5 ? K() : B());
                if (c2616k.L()) {
                    return;
                } else {
                    T7 = c2616k.T();
                }
            } while (T7 == this.f32952b);
            this.f32954d = T7;
            return;
        }
        I i10 = (I) list;
        do {
            i10.A0(o());
            if (c2616k.L()) {
                return;
            } else {
                T10 = c2616k.T();
            }
        } while (T10 == this.f32952b);
        this.f32954d = T10;
    }

    public final void O(int i10) {
        if (this.f32951a.K() != i10) {
            throw F.f();
        }
    }

    public final void P(int i10) {
        if ((this.f32952b & 7) != i10) {
            throw F.b();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final long a() {
        P(1);
        return this.f32951a.P();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void b(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof B;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 2) {
                int Q7 = c2616k.Q();
                Q(Q7);
                int K5 = c2616k.K() + Q7;
                do {
                    list.add(Integer.valueOf(c2616k.O()));
                } while (c2616k.K() < K5);
                return;
            }
            if (i10 != 5) {
                throw F.b();
            }
            do {
                list.add(Integer.valueOf(c2616k.O()));
                if (c2616k.L()) {
                    return;
                } else {
                    T7 = c2616k.T();
                }
            } while (T7 == this.f32952b);
            this.f32954d = T7;
            return;
        }
        B b7 = (B) list;
        int i11 = this.f32952b & 7;
        if (i11 == 2) {
            int Q10 = c2616k.Q();
            Q(Q10);
            int K9 = c2616k.K() + Q10;
            do {
                b7.n(c2616k.O());
            } while (c2616k.K() < K9);
            return;
        }
        if (i11 != 5) {
            throw F.b();
        }
        do {
            b7.n(c2616k.O());
            if (c2616k.L()) {
                return;
            } else {
                T10 = c2616k.T();
            }
        } while (T10 == this.f32952b);
        this.f32954d = T10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void c(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof M;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(com.google.android.gms.internal.measurement.Y.b(c2616k.R())));
                    if (c2616k.L()) {
                        return;
                    } else {
                        T7 = c2616k.T();
                    }
                } while (T7 == this.f32952b);
                this.f32954d = T7;
                return;
            }
            if (i10 != 2) {
                throw F.b();
            }
            int K5 = c2616k.K() + c2616k.Q();
            do {
                list.add(Long.valueOf(com.google.android.gms.internal.measurement.Y.b(c2616k.R())));
            } while (c2616k.K() < K5);
            O(K5);
            return;
        }
        M m = (M) list;
        int i11 = this.f32952b & 7;
        if (i11 == 0) {
            do {
                m.n(com.google.android.gms.internal.measurement.Y.b(c2616k.R()));
                if (c2616k.L()) {
                    return;
                } else {
                    T10 = c2616k.T();
                }
            } while (T10 == this.f32952b);
            this.f32954d = T10;
            return;
        }
        if (i11 != 2) {
            throw F.b();
        }
        int K9 = c2616k.K() + c2616k.Q();
        do {
            m.n(com.google.android.gms.internal.measurement.Y.b(c2616k.R()));
        } while (c2616k.K() < K9);
        O(K9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final boolean d() {
        P(0);
        return this.f32951a.N();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final long e() {
        P(1);
        return this.f32951a.P();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void f(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof M;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(c2616k.R()));
                    if (c2616k.L()) {
                        return;
                    } else {
                        T7 = c2616k.T();
                    }
                } while (T7 == this.f32952b);
                this.f32954d = T7;
                return;
            }
            if (i10 != 2) {
                throw F.b();
            }
            int K5 = c2616k.K() + c2616k.Q();
            do {
                list.add(Long.valueOf(c2616k.R()));
            } while (c2616k.K() < K5);
            O(K5);
            return;
        }
        M m = (M) list;
        int i11 = this.f32952b & 7;
        if (i11 == 0) {
            do {
                m.n(c2616k.R());
                if (c2616k.L()) {
                    return;
                } else {
                    T10 = c2616k.T();
                }
            } while (T10 == this.f32952b);
            this.f32954d = T10;
            return;
        }
        if (i11 != 2) {
            throw F.b();
        }
        int K9 = c2616k.K() + c2616k.Q();
        do {
            m.n(c2616k.R());
        } while (c2616k.K() < K9);
        O(K9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final int g() {
        P(0);
        return this.f32951a.Q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final int getTag() {
        return this.f32952b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void h(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof M;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 0) {
                do {
                    list.add(Long.valueOf(c2616k.R()));
                    if (c2616k.L()) {
                        return;
                    } else {
                        T7 = c2616k.T();
                    }
                } while (T7 == this.f32952b);
                this.f32954d = T7;
                return;
            }
            if (i10 != 2) {
                throw F.b();
            }
            int K5 = c2616k.K() + c2616k.Q();
            do {
                list.add(Long.valueOf(c2616k.R()));
            } while (c2616k.K() < K5);
            O(K5);
            return;
        }
        M m = (M) list;
        int i11 = this.f32952b & 7;
        if (i11 == 0) {
            do {
                m.n(c2616k.R());
                if (c2616k.L()) {
                    return;
                } else {
                    T10 = c2616k.T();
                }
            } while (T10 == this.f32952b);
            this.f32954d = T10;
            return;
        }
        if (i11 != 2) {
            throw F.b();
        }
        int K9 = c2616k.K() + c2616k.Q();
        do {
            m.n(c2616k.R());
        } while (c2616k.K() < K9);
        O(K9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void i(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof B;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(c2616k.Q()));
                    if (c2616k.L()) {
                        return;
                    } else {
                        T7 = c2616k.T();
                    }
                } while (T7 == this.f32952b);
                this.f32954d = T7;
                return;
            }
            if (i10 != 2) {
                throw F.b();
            }
            int K5 = c2616k.K() + c2616k.Q();
            do {
                list.add(Integer.valueOf(c2616k.Q()));
            } while (c2616k.K() < K5);
            O(K5);
            return;
        }
        B b7 = (B) list;
        int i11 = this.f32952b & 7;
        if (i11 == 0) {
            do {
                b7.n(c2616k.Q());
                if (c2616k.L()) {
                    return;
                } else {
                    T10 = c2616k.T();
                }
            } while (T10 == this.f32952b);
            this.f32954d = T10;
            return;
        }
        if (i11 != 2) {
            throw F.b();
        }
        int K9 = c2616k.K() + c2616k.Q();
        do {
            b7.n(c2616k.Q());
        } while (c2616k.K() < K9);
        O(K9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final Object j(e0 e0Var, r rVar) {
        P(3);
        return L(e0Var, rVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final int k() {
        P(0);
        return this.f32951a.Q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final int l() {
        P(0);
        return com.google.android.gms.internal.measurement.Y.a(this.f32951a.Q());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void m(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof AbstractC2610e;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 0) {
                do {
                    list.add(Boolean.valueOf(c2616k.N()));
                    if (c2616k.L()) {
                        return;
                    } else {
                        T7 = c2616k.T();
                    }
                } while (T7 == this.f32952b);
                this.f32954d = T7;
                return;
            }
            if (i10 != 2) {
                throw F.b();
            }
            int K5 = c2616k.K() + c2616k.Q();
            do {
                list.add(Boolean.valueOf(c2616k.N()));
            } while (c2616k.K() < K5);
            O(K5);
            return;
        }
        AbstractC2610e abstractC2610e = (AbstractC2610e) list;
        int i11 = this.f32952b & 7;
        if (i11 == 0) {
            do {
                abstractC2610e.n(c2616k.N());
                if (c2616k.L()) {
                    return;
                } else {
                    T10 = c2616k.T();
                }
            } while (T10 == this.f32952b);
            this.f32954d = T10;
            return;
        }
        if (i11 != 2) {
            throw F.b();
        }
        int K9 = c2616k.K() + c2616k.Q();
        do {
            abstractC2610e.n(c2616k.N());
        } while (c2616k.K() < K9);
        O(K9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void n(List list) {
        N(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final C2613h o() {
        byte[] bArr;
        P(2);
        C2616k c2616k = this.f32951a;
        byte[] bArr2 = c2616k.f32943d;
        int Q7 = c2616k.Q();
        if (Q7 > 0) {
            int i10 = c2616k.f32944e;
            int i11 = c2616k.f32946g;
            if (Q7 <= i10 - i11) {
                C2613h r5 = AbstractC2615j.r(i11, Q7, bArr2);
                c2616k.f32946g += Q7;
                return r5;
            }
        }
        if (Q7 == 0) {
            return AbstractC2615j.f32940b;
        }
        if (Q7 > 0) {
            int i12 = c2616k.f32944e;
            int i13 = c2616k.f32946g;
            if (Q7 <= i12 - i13) {
                int i14 = Q7 + i13;
                c2616k.f32946g = i14;
                bArr = Arrays.copyOfRange(bArr2, i13, i14);
                C2613h c2613h = AbstractC2615j.f32940b;
                return new C2613h(bArr);
            }
        }
        if (Q7 > 0) {
            throw F.f();
        }
        if (Q7 != 0) {
            throw F.d();
        }
        bArr = E.f32871c;
        C2613h c2613h2 = AbstractC2615j.f32940b;
        return new C2613h(bArr);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final int p() {
        P(0);
        return this.f32951a.Q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void q(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof M;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(c2616k.P()));
                    if (c2616k.L()) {
                        return;
                    } else {
                        T7 = c2616k.T();
                    }
                } while (T7 == this.f32952b);
                this.f32954d = T7;
                return;
            }
            if (i10 != 2) {
                throw F.b();
            }
            int Q7 = c2616k.Q();
            R(Q7);
            int K5 = c2616k.K() + Q7;
            do {
                list.add(Long.valueOf(c2616k.P()));
            } while (c2616k.K() < K5);
            return;
        }
        M m = (M) list;
        int i11 = this.f32952b & 7;
        if (i11 == 1) {
            do {
                m.n(c2616k.P());
                if (c2616k.L()) {
                    return;
                } else {
                    T10 = c2616k.T();
                }
            } while (T10 == this.f32952b);
            this.f32954d = T10;
            return;
        }
        if (i11 != 2) {
            throw F.b();
        }
        int Q10 = c2616k.Q();
        R(Q10);
        int K9 = c2616k.K() + Q10;
        do {
            m.n(c2616k.P());
        } while (c2616k.K() < K9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void r(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof B;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(com.google.android.gms.internal.measurement.Y.a(c2616k.Q())));
                    if (c2616k.L()) {
                        return;
                    } else {
                        T7 = c2616k.T();
                    }
                } while (T7 == this.f32952b);
                this.f32954d = T7;
                return;
            }
            if (i10 != 2) {
                throw F.b();
            }
            int K5 = c2616k.K() + c2616k.Q();
            do {
                list.add(Integer.valueOf(com.google.android.gms.internal.measurement.Y.a(c2616k.Q())));
            } while (c2616k.K() < K5);
            O(K5);
            return;
        }
        B b7 = (B) list;
        int i11 = this.f32952b & 7;
        if (i11 == 0) {
            do {
                b7.n(com.google.android.gms.internal.measurement.Y.a(c2616k.Q()));
                if (c2616k.L()) {
                    return;
                } else {
                    T10 = c2616k.T();
                }
            } while (T10 == this.f32952b);
            this.f32954d = T10;
            return;
        }
        if (i11 != 2) {
            throw F.b();
        }
        int K9 = c2616k.K() + c2616k.Q();
        do {
            b7.n(com.google.android.gms.internal.measurement.Y.a(c2616k.Q()));
        } while (c2616k.K() < K9);
        O(K9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final double readDouble() {
        P(1);
        return Double.longBitsToDouble(this.f32951a.P());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final float readFloat() {
        P(5);
        return Float.intBitsToFloat(this.f32951a.O());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final long s() {
        P(0);
        return this.f32951a.R();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void t(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof B;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(c2616k.Q()));
                    if (c2616k.L()) {
                        return;
                    } else {
                        T7 = c2616k.T();
                    }
                } while (T7 == this.f32952b);
                this.f32954d = T7;
                return;
            }
            if (i10 != 2) {
                throw F.b();
            }
            int K5 = c2616k.K() + c2616k.Q();
            do {
                list.add(Integer.valueOf(c2616k.Q()));
            } while (c2616k.K() < K5);
            O(K5);
            return;
        }
        B b7 = (B) list;
        int i11 = this.f32952b & 7;
        if (i11 == 0) {
            do {
                b7.n(c2616k.Q());
                if (c2616k.L()) {
                    return;
                } else {
                    T10 = c2616k.T();
                }
            } while (T10 == this.f32952b);
            this.f32954d = T10;
            return;
        }
        if (i11 != 2) {
            throw F.b();
        }
        int K9 = c2616k.K() + c2616k.Q();
        do {
            b7.n(c2616k.Q());
        } while (c2616k.K() < K9);
        O(K9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void u(List list, e0 e0Var, r rVar) {
        int T7;
        int i10 = this.f32952b;
        if ((i10 & 7) != 2) {
            throw F.b();
        }
        do {
            list.add(M(e0Var, rVar));
            C2616k c2616k = this.f32951a;
            if (c2616k.L() || this.f32954d != 0) {
                return;
            } else {
                T7 = c2616k.T();
            }
        } while (T7 == i10);
        this.f32954d = T7;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final int v() {
        P(5);
        return this.f32951a.O();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void w(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof M;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 1) {
                do {
                    list.add(Long.valueOf(c2616k.P()));
                    if (c2616k.L()) {
                        return;
                    } else {
                        T7 = c2616k.T();
                    }
                } while (T7 == this.f32952b);
                this.f32954d = T7;
                return;
            }
            if (i10 != 2) {
                throw F.b();
            }
            int Q7 = c2616k.Q();
            R(Q7);
            int K5 = c2616k.K() + Q7;
            do {
                list.add(Long.valueOf(c2616k.P()));
            } while (c2616k.K() < K5);
            return;
        }
        M m = (M) list;
        int i11 = this.f32952b & 7;
        if (i11 == 1) {
            do {
                m.n(c2616k.P());
                if (c2616k.L()) {
                    return;
                } else {
                    T10 = c2616k.T();
                }
            } while (T10 == this.f32952b);
            this.f32954d = T10;
            return;
        }
        if (i11 != 2) {
            throw F.b();
        }
        int Q10 = c2616k.Q();
        R(Q10);
        int K9 = c2616k.K() + Q10;
        do {
            m.n(c2616k.P());
        } while (c2616k.K() < K9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void x(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof B;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 0) {
                do {
                    list.add(Integer.valueOf(c2616k.Q()));
                    if (c2616k.L()) {
                        return;
                    } else {
                        T7 = c2616k.T();
                    }
                } while (T7 == this.f32952b);
                this.f32954d = T7;
                return;
            }
            if (i10 != 2) {
                throw F.b();
            }
            int K5 = c2616k.K() + c2616k.Q();
            do {
                list.add(Integer.valueOf(c2616k.Q()));
            } while (c2616k.K() < K5);
            O(K5);
            return;
        }
        B b7 = (B) list;
        int i11 = this.f32952b & 7;
        if (i11 == 0) {
            do {
                b7.n(c2616k.Q());
                if (c2616k.L()) {
                    return;
                } else {
                    T10 = c2616k.T();
                }
            } while (T10 == this.f32952b);
            this.f32954d = T10;
            return;
        }
        if (i11 != 2) {
            throw F.b();
        }
        int K9 = c2616k.K() + c2616k.Q();
        do {
            b7.n(c2616k.Q());
        } while (c2616k.K() < K9);
        O(K9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final Object y(e0 e0Var, r rVar) {
        P(2);
        return M(e0Var, rVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.d0
    public final void z(List list) {
        int T7;
        int T10;
        boolean z5 = list instanceof B;
        C2616k c2616k = this.f32951a;
        if (!z5) {
            int i10 = this.f32952b & 7;
            if (i10 == 2) {
                int Q7 = c2616k.Q();
                Q(Q7);
                int K5 = c2616k.K() + Q7;
                do {
                    list.add(Integer.valueOf(c2616k.O()));
                } while (c2616k.K() < K5);
                return;
            }
            if (i10 != 5) {
                throw F.b();
            }
            do {
                list.add(Integer.valueOf(c2616k.O()));
                if (c2616k.L()) {
                    return;
                } else {
                    T7 = c2616k.T();
                }
            } while (T7 == this.f32952b);
            this.f32954d = T7;
            return;
        }
        B b7 = (B) list;
        int i11 = this.f32952b & 7;
        if (i11 == 2) {
            int Q10 = c2616k.Q();
            Q(Q10);
            int K9 = c2616k.K() + Q10;
            do {
                b7.n(c2616k.O());
            } while (c2616k.K() < K9);
            return;
        }
        if (i11 != 5) {
            throw F.b();
        }
        do {
            b7.n(c2616k.O());
            if (c2616k.L()) {
                return;
            } else {
                T10 = c2616k.T();
            }
        } while (T10 == this.f32952b);
        this.f32954d = T10;
    }
}
