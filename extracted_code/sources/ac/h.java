package Ac;

import Ig.H;
import Ol.l;
import Qd.n;
import R1.AbstractC0752d0;
import R1.W;
import a0.C1092u;
import android.view.View;
import com.google.android.recaptcha.internal.C2383b0;
import com.google.android.recaptcha.internal.C2392c0;
import com.google.android.recaptcha.internal.C2437h0;
import com.google.android.recaptcha.internal.E;
import com.google.android.recaptcha.internal.InterfaceC2580x0;
import com.google.android.recaptcha.internal.M;
import com.google.android.recaptcha.internal.T;
import com.google.android.recaptcha.internal.U;
import com.google.android.recaptcha.internal.Z;
import d1.J;
import i0.L;
import java.lang.reflect.Array;
import java.util.WeakHashMap;
import kotlin.collections.ArraysKt;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f745a;

    /* renamed from: b, reason: collision with root package name */
    public int f746b;

    /* renamed from: c, reason: collision with root package name */
    public int f747c;

    /* renamed from: d, reason: collision with root package name */
    public int f748d;

    /* renamed from: e, reason: collision with root package name */
    public Object f749e;

    public /* synthetic */ h(int i10) {
        this.f745a = i10;
    }

    public static final void D(int i10) {
        if ((i10 & 3) != 0) {
            throw new C2392c0("Failed to parse the message.");
        }
    }

    public static final void E(int i10) {
        if ((i10 & 7) != 0) {
            throw new C2392c0("Failed to parse the message.");
        }
    }

    public void A(Object obj, InterfaceC2580x0 interfaceC2580x0, M m) {
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        int D10 = abstractC0752d0.D();
        if (abstractC0752d0.f13136a >= 100) {
            throw new C2392c0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i10 = abstractC0752d0.i(D10);
        abstractC0752d0.f13136a++;
        interfaceC2580x0.f(obj, this, m);
        abstractC0752d0.q();
        abstractC0752d0.f13136a--;
        abstractC0752d0.j(i10);
    }

    public void B(Object obj, InterfaceC2580x0 interfaceC2580x0, M m) {
        int i10 = this.f747c;
        this.f747c = ((this.f746b >>> 3) << 3) | 4;
        try {
            interfaceC2580x0.f(obj, this, m);
            if (this.f746b == this.f747c) {
            } else {
                throw new C2392c0("Failed to parse the message.");
            }
        } finally {
            this.f747c = i10;
        }
    }

    public void C(int i10) {
        if (((AbstractC0752d0) this.f749e).l() != i10) {
            throw new C2392c0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public int F() {
        int i10 = this.f748d;
        if (i10 != 0) {
            this.f746b = i10;
            this.f748d = 0;
        } else {
            i10 = ((AbstractC0752d0) this.f749e).p();
            this.f746b = i10;
        }
        if (i10 == 0 || i10 == this.f747c) {
            return Integer.MAX_VALUE;
        }
        return i10 >>> 3;
    }

    public E G() {
        z(2);
        return ((AbstractC0752d0) this.f749e).B();
    }

    public void H(Z z5) {
        int p10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        int i10 = this.f746b & 7;
        if (i10 == 1) {
            do {
                z5.add(Double.valueOf(abstractC0752d0.r()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            this.f748d = p10;
            return;
        }
        if (i10 != 2) {
            throw new C2383b0();
        }
        int D10 = abstractC0752d0.D();
        E(D10);
        int l10 = abstractC0752d0.l() + D10;
        do {
            z5.add(Double.valueOf(abstractC0752d0.r()));
        } while (abstractC0752d0.l() < l10);
    }

    public void I(Z z5) {
        int p10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        int i10 = this.f746b & 7;
        if (i10 == 2) {
            int D10 = abstractC0752d0.D();
            D(D10);
            int l10 = abstractC0752d0.l() + D10;
            do {
                z5.add(Float.valueOf(abstractC0752d0.s()));
            } while (abstractC0752d0.l() < l10);
            return;
        }
        if (i10 != 5) {
            throw new C2383b0();
        }
        do {
            z5.add(Float.valueOf(abstractC0752d0.s()));
            if (abstractC0752d0.k()) {
                return;
            } else {
                p10 = abstractC0752d0.p();
            }
        } while (p10 == this.f746b);
        this.f748d = p10;
    }

    public void J(Z z5) {
        int p10;
        int i10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if (z5 instanceof C2437h0) {
            C2437h0 c2437h0 = (C2437h0) z5;
            int i11 = this.f746b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2383b0();
                }
                int l10 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    c2437h0.r(abstractC0752d0.t());
                } while (abstractC0752d0.l() < l10);
                C(l10);
                return;
            }
            do {
                c2437h0.r(abstractC0752d0.t());
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    i10 = abstractC0752d0.p();
                }
            } while (i10 == this.f746b);
        } else {
            int i12 = this.f746b & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2383b0();
                }
                int l11 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    z5.add(Long.valueOf(abstractC0752d0.t()));
                } while (abstractC0752d0.l() < l11);
                C(l11);
                return;
            }
            do {
                z5.add(Long.valueOf(abstractC0752d0.t()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            i10 = p10;
        }
        this.f748d = i10;
    }

    public void K(Z z5) {
        int p10;
        int i10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if (z5 instanceof C2437h0) {
            C2437h0 c2437h0 = (C2437h0) z5;
            int i11 = this.f746b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2383b0();
                }
                int l10 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    c2437h0.r(abstractC0752d0.u());
                } while (abstractC0752d0.l() < l10);
                C(l10);
                return;
            }
            do {
                c2437h0.r(abstractC0752d0.u());
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    i10 = abstractC0752d0.p();
                }
            } while (i10 == this.f746b);
        } else {
            int i12 = this.f746b & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2383b0();
                }
                int l11 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    z5.add(Long.valueOf(abstractC0752d0.u()));
                } while (abstractC0752d0.l() < l11);
                C(l11);
                return;
            }
            do {
                z5.add(Long.valueOf(abstractC0752d0.u()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            i10 = p10;
        }
        this.f748d = i10;
    }

    public void a(H h6) {
        h6.f7969c = null;
        h6.f7967a = null;
        h6.f7968b = null;
        h6.f7975i = 1;
        int i10 = this.f746b;
        if (i10 > 0) {
            int i11 = this.f748d;
            if ((i11 & 1) == 0) {
                this.f748d = i11 + 1;
                this.f746b = i10 - 1;
                this.f747c++;
            }
        }
        h6.f7967a = (H) this.f749e;
        this.f749e = h6;
        int i12 = this.f748d;
        int i13 = i12 + 1;
        this.f748d = i13;
        int i14 = this.f746b;
        if (i14 > 0 && (i13 & 1) == 0) {
            this.f748d = i12 + 2;
            this.f746b = i14 - 1;
            this.f747c++;
        }
        int i15 = 4;
        while (true) {
            int i16 = i15 - 1;
            if ((this.f748d & i16) != i16) {
                return;
            }
            int i17 = this.f747c;
            if (i17 == 0) {
                H h10 = (H) this.f749e;
                H h11 = h10.f7967a;
                H h12 = h11.f7967a;
                h11.f7967a = h12.f7967a;
                this.f749e = h11;
                h11.f7968b = h12;
                h11.f7969c = h10;
                h11.f7975i = h10.f7975i + 1;
                h12.f7967a = h11;
                h10.f7967a = h11;
            } else if (i17 == 1) {
                H h13 = (H) this.f749e;
                H h14 = h13.f7967a;
                this.f749e = h14;
                h14.f7969c = h13;
                h14.f7975i = h13.f7975i + 1;
                h13.f7967a = h14;
                this.f747c = 0;
            } else if (i17 == 2) {
                this.f747c = 0;
            }
            i15 *= 2;
        }
    }

    public void b(Xi.b bVar) {
        Object obj;
        Object obj2;
        Object[] objArr = (Object[]) this.f749e;
        int i10 = this.f746b;
        int hashCode = bVar.hashCode() * (-1640531527);
        int i11 = (hashCode ^ (hashCode >>> 16)) & i10;
        Object obj3 = objArr[i11];
        if (obj3 != null) {
            if (obj3.equals(bVar)) {
                return;
            }
            do {
                i11 = (i11 + 1) & i10;
                obj2 = objArr[i11];
                if (obj2 == null) {
                }
            } while (!obj2.equals(bVar));
            return;
        }
        objArr[i11] = bVar;
        int i12 = this.f747c + 1;
        this.f747c = i12;
        if (i12 < this.f748d) {
            return;
        }
        Object[] objArr2 = (Object[]) this.f749e;
        int length = objArr2.length;
        int i13 = length << 1;
        int i14 = i13 - 1;
        Object[] objArr3 = new Object[i13];
        while (true) {
            int i15 = i12 - 1;
            if (i12 == 0) {
                this.f746b = i14;
                this.f748d = (int) (i13 * 0.75f);
                this.f749e = objArr3;
                return;
            }
            do {
                length--;
                obj = objArr2[length];
            } while (obj == null);
            int hashCode2 = obj.hashCode() * (-1640531527);
            int i16 = (hashCode2 ^ (hashCode2 >>> 16)) & i14;
            if (objArr3[i16] != null) {
                do {
                    i16 = (i16 + 1) & i14;
                } while (objArr3[i16] != null);
            }
            objArr3[i16] = objArr2[length];
            i12 = i15;
        }
    }

    public void c(int i10) {
        int[] iArr = (int[]) this.f749e;
        int i11 = this.f747c;
        iArr[i11] = i10;
        int i12 = this.f748d & (i11 + 1);
        this.f747c = i12;
        int i13 = this.f746b;
        if (i12 == i13) {
            int length = iArr.length;
            int i14 = length - i13;
            int i15 = length << 1;
            if (i15 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i15];
            ArraysKt.v(0, i13, iArr, iArr2, length);
            ArraysKt.v(i14, 0, (int[]) this.f749e, iArr2, this.f746b);
            this.f749e = iArr2;
            this.f746b = 0;
            this.f747c = length;
            this.f748d = i15 - 1;
        }
    }

    public C1092u d(int i10) {
        return new C1092u(l.J((J) this.f749e, i10), i10, 1L);
    }

    public void e() {
        View view = (View) this.f749e;
        int top = this.f748d - (view.getTop() - this.f746b);
        WeakHashMap weakHashMap = W.f13115a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f747c));
    }

    public int f() {
        return this.f748d - this.f747c;
    }

    public n g() {
        return ((n[]) this.f749e)[this.f746b];
    }

    public int h(int i10) {
        return ((L) this.f749e).f46524c[this.f747c + i10];
    }

    public Object i(int i10) {
        return ((L) this.f749e).f46526e[this.f748d + i10];
    }

    public byte[][] j(int i10, int i11) {
        int i12 = this.f747c;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i12 * i11, this.f748d * i10);
        int i13 = i12 * i11;
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = (i13 - i14) - 1;
            byte[] bArr2 = ((n[]) this.f749e)[i14 / i11].f12868a;
            int length = bArr2.length * i10;
            byte[] bArr3 = new byte[length];
            for (int i16 = 0; i16 < length; i16++) {
                bArr3[i16] = bArr2[i16 / i10];
            }
            bArr[i15] = bArr3;
        }
        return bArr;
    }

    public void k(int i10, int i11, Object[] objArr) {
        int i12;
        Object obj;
        this.f747c--;
        while (true) {
            int i13 = i10 + 1;
            while (true) {
                i12 = i13 & i11;
                obj = objArr[i12];
                if (obj == null) {
                    objArr[i10] = null;
                    return;
                }
                int hashCode = obj.hashCode() * (-1640531527);
                int i14 = (hashCode ^ (hashCode >>> 16)) & i11;
                if (i10 > i12) {
                    if (i10 >= i14 && i14 > i12) {
                        break;
                    }
                    i13 = i12 + 1;
                } else if (i10 < i14 && i14 <= i12) {
                    i13 = i12 + 1;
                }
            }
            objArr[i10] = obj;
            i10 = i12;
        }
    }

    public void l(Z z5) {
        int p10;
        int i10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if (z5 instanceof U) {
            U u = (U) z5;
            int i11 = this.f746b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2383b0();
                }
                int l10 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    u.s(abstractC0752d0.v());
                } while (abstractC0752d0.l() < l10);
                C(l10);
                return;
            }
            do {
                u.s(abstractC0752d0.v());
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    i10 = abstractC0752d0.p();
                }
            } while (i10 == this.f746b);
        } else {
            int i12 = this.f746b & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2383b0();
                }
                int l11 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    z5.add(Integer.valueOf(abstractC0752d0.v()));
                } while (abstractC0752d0.l() < l11);
                C(l11);
                return;
            }
            do {
                z5.add(Integer.valueOf(abstractC0752d0.v()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            i10 = p10;
        }
        this.f748d = i10;
    }

    public void m(Z z5) {
        int p10;
        int i10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if (z5 instanceof C2437h0) {
            C2437h0 c2437h0 = (C2437h0) z5;
            int i11 = this.f746b & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new C2383b0();
                }
                int D10 = abstractC0752d0.D();
                E(D10);
                int l10 = abstractC0752d0.l() + D10;
                do {
                    c2437h0.r(abstractC0752d0.w());
                } while (abstractC0752d0.l() < l10);
                return;
            }
            do {
                c2437h0.r(abstractC0752d0.w());
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    i10 = abstractC0752d0.p();
                }
            } while (i10 == this.f746b);
        } else {
            int i12 = this.f746b & 7;
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new C2383b0();
                }
                int D11 = abstractC0752d0.D();
                E(D11);
                int l11 = abstractC0752d0.l() + D11;
                do {
                    z5.add(Long.valueOf(abstractC0752d0.w()));
                } while (abstractC0752d0.l() < l11);
                return;
            }
            do {
                z5.add(Long.valueOf(abstractC0752d0.w()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            i10 = p10;
        }
        this.f748d = i10;
    }

    public void n(Z z5) {
        int p10;
        int i10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if (z5 instanceof U) {
            U u = (U) z5;
            int i11 = this.f746b & 7;
            if (i11 == 2) {
                int D10 = abstractC0752d0.D();
                D(D10);
                int l10 = abstractC0752d0.l() + D10;
                do {
                    u.s(abstractC0752d0.x());
                } while (abstractC0752d0.l() < l10);
                return;
            }
            if (i11 != 5) {
                throw new C2383b0();
            }
            do {
                u.s(abstractC0752d0.x());
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    i10 = abstractC0752d0.p();
                }
            } while (i10 == this.f746b);
        } else {
            int i12 = this.f746b & 7;
            if (i12 == 2) {
                int D11 = abstractC0752d0.D();
                D(D11);
                int l11 = abstractC0752d0.l() + D11;
                do {
                    z5.add(Integer.valueOf(abstractC0752d0.x()));
                } while (abstractC0752d0.l() < l11);
                return;
            }
            if (i12 != 5) {
                throw new C2383b0();
            }
            do {
                z5.add(Integer.valueOf(abstractC0752d0.x()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            i10 = p10;
        }
        this.f748d = i10;
    }

    public void o(Z z5) {
        int p10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        int i10 = this.f746b & 7;
        if (i10 == 0) {
            do {
                z5.add(Boolean.valueOf(abstractC0752d0.y()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            this.f748d = p10;
            return;
        }
        if (i10 != 2) {
            throw new C2383b0();
        }
        int l10 = abstractC0752d0.l() + abstractC0752d0.D();
        do {
            z5.add(Boolean.valueOf(abstractC0752d0.y()));
        } while (abstractC0752d0.l() < l10);
        C(l10);
    }

    public void p(Z z5, boolean z6) {
        String z10;
        int p10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if ((this.f746b & 7) != 2) {
            throw new C2383b0();
        }
        do {
            if (z6) {
                z(2);
                z10 = abstractC0752d0.A();
            } else {
                z(2);
                z10 = abstractC0752d0.z();
            }
            z5.add(z10);
            if (abstractC0752d0.k()) {
                return;
            } else {
                p10 = abstractC0752d0.p();
            }
        } while (p10 == this.f746b);
        this.f748d = p10;
    }

    public void q(Z z5, InterfaceC2580x0 interfaceC2580x0, M m) {
        int p10;
        int i10 = this.f746b;
        if ((i10 & 7) != 2) {
            throw new C2383b0();
        }
        do {
            T b7 = interfaceC2580x0.b();
            A(b7, interfaceC2580x0, m);
            interfaceC2580x0.d(b7);
            z5.add(b7);
            AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
            if (abstractC0752d0.k() || this.f748d != 0) {
                return;
            } else {
                p10 = abstractC0752d0.p();
            }
        } while (p10 == i10);
        this.f748d = p10;
    }

    public void r(Z z5, InterfaceC2580x0 interfaceC2580x0, M m) {
        int p10;
        int i10 = this.f746b;
        if ((i10 & 7) != 3) {
            throw new C2383b0();
        }
        do {
            T b7 = interfaceC2580x0.b();
            B(b7, interfaceC2580x0, m);
            interfaceC2580x0.d(b7);
            z5.add(b7);
            AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
            if (abstractC0752d0.k() || this.f748d != 0) {
                return;
            } else {
                p10 = abstractC0752d0.p();
            }
        } while (p10 == i10);
        this.f748d = p10;
    }

    public void s(Z z5) {
        int p10;
        if ((this.f746b & 7) != 2) {
            throw new C2383b0();
        }
        do {
            z5.add(G());
            AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
            if (abstractC0752d0.k()) {
                return;
            } else {
                p10 = abstractC0752d0.p();
            }
        } while (p10 == this.f746b);
        this.f748d = p10;
    }

    public void t(Z z5) {
        int p10;
        int i10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if (z5 instanceof U) {
            U u = (U) z5;
            int i11 = this.f746b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2383b0();
                }
                int l10 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    u.s(abstractC0752d0.D());
                } while (abstractC0752d0.l() < l10);
                C(l10);
                return;
            }
            do {
                u.s(abstractC0752d0.D());
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    i10 = abstractC0752d0.p();
                }
            } while (i10 == this.f746b);
        } else {
            int i12 = this.f746b & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2383b0();
                }
                int l11 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    z5.add(Integer.valueOf(abstractC0752d0.D()));
                } while (abstractC0752d0.l() < l11);
                C(l11);
                return;
            }
            do {
                z5.add(Integer.valueOf(abstractC0752d0.D()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            i10 = p10;
        }
        this.f748d = i10;
    }

    public String toString() {
        switch (this.f745a) {
            case 2:
                StringBuilder sb2 = new StringBuilder("SelectionInfo(id=1, range=(");
                int i10 = this.f746b;
                sb2.append(i10);
                sb2.append('-');
                J j10 = (J) this.f749e;
                sb2.append(l.J(j10, i10));
                sb2.append(',');
                int i11 = this.f747c;
                sb2.append(i11);
                sb2.append('-');
                sb2.append(l.J(j10, i11));
                sb2.append("), prevOffset=");
                return j0.f.j(sb2, this.f748d, ')');
            case 6:
                return "";
            default:
                return super.toString();
        }
    }

    public void u(Z z5) {
        int p10;
        int i10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if (z5 instanceof U) {
            U u = (U) z5;
            int i11 = this.f746b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2383b0();
                }
                int l10 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    u.s(abstractC0752d0.E());
                } while (abstractC0752d0.l() < l10);
                C(l10);
                return;
            }
            do {
                u.s(abstractC0752d0.E());
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    i10 = abstractC0752d0.p();
                }
            } while (i10 == this.f746b);
        } else {
            int i12 = this.f746b & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2383b0();
                }
                int l11 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    z5.add(Integer.valueOf(abstractC0752d0.E()));
                } while (abstractC0752d0.l() < l11);
                C(l11);
                return;
            }
            do {
                z5.add(Integer.valueOf(abstractC0752d0.E()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            i10 = p10;
        }
        this.f748d = i10;
    }

    public void v(Z z5) {
        int p10;
        int i10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if (z5 instanceof U) {
            U u = (U) z5;
            int i11 = this.f746b & 7;
            if (i11 == 2) {
                int D10 = abstractC0752d0.D();
                D(D10);
                int l10 = abstractC0752d0.l() + D10;
                do {
                    u.s(abstractC0752d0.F());
                } while (abstractC0752d0.l() < l10);
                return;
            }
            if (i11 != 5) {
                throw new C2383b0();
            }
            do {
                u.s(abstractC0752d0.F());
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    i10 = abstractC0752d0.p();
                }
            } while (i10 == this.f746b);
        } else {
            int i12 = this.f746b & 7;
            if (i12 == 2) {
                int D11 = abstractC0752d0.D();
                D(D11);
                int l11 = abstractC0752d0.l() + D11;
                do {
                    z5.add(Integer.valueOf(abstractC0752d0.F()));
                } while (abstractC0752d0.l() < l11);
                return;
            }
            if (i12 != 5) {
                throw new C2383b0();
            }
            do {
                z5.add(Integer.valueOf(abstractC0752d0.F()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            i10 = p10;
        }
        this.f748d = i10;
    }

    public void w(Z z5) {
        int p10;
        int i10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if (z5 instanceof C2437h0) {
            C2437h0 c2437h0 = (C2437h0) z5;
            int i11 = this.f746b & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new C2383b0();
                }
                int D10 = abstractC0752d0.D();
                E(D10);
                int l10 = abstractC0752d0.l() + D10;
                do {
                    c2437h0.r(abstractC0752d0.G());
                } while (abstractC0752d0.l() < l10);
                return;
            }
            do {
                c2437h0.r(abstractC0752d0.G());
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    i10 = abstractC0752d0.p();
                }
            } while (i10 == this.f746b);
        } else {
            int i12 = this.f746b & 7;
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new C2383b0();
                }
                int D11 = abstractC0752d0.D();
                E(D11);
                int l11 = abstractC0752d0.l() + D11;
                do {
                    z5.add(Long.valueOf(abstractC0752d0.G()));
                } while (abstractC0752d0.l() < l11);
                return;
            }
            do {
                z5.add(Long.valueOf(abstractC0752d0.G()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            i10 = p10;
        }
        this.f748d = i10;
    }

    public void x(Z z5) {
        int p10;
        int i10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if (z5 instanceof U) {
            U u = (U) z5;
            int i11 = this.f746b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2383b0();
                }
                int l10 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    u.s(abstractC0752d0.H());
                } while (abstractC0752d0.l() < l10);
                C(l10);
                return;
            }
            do {
                u.s(abstractC0752d0.H());
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    i10 = abstractC0752d0.p();
                }
            } while (i10 == this.f746b);
        } else {
            int i12 = this.f746b & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2383b0();
                }
                int l11 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    z5.add(Integer.valueOf(abstractC0752d0.H()));
                } while (abstractC0752d0.l() < l11);
                C(l11);
                return;
            }
            do {
                z5.add(Integer.valueOf(abstractC0752d0.H()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            i10 = p10;
        }
        this.f748d = i10;
    }

    public void y(Z z5) {
        int p10;
        int i10;
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) this.f749e;
        if (z5 instanceof C2437h0) {
            C2437h0 c2437h0 = (C2437h0) z5;
            int i11 = this.f746b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C2383b0();
                }
                int l10 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    c2437h0.r(abstractC0752d0.I());
                } while (abstractC0752d0.l() < l10);
                C(l10);
                return;
            }
            do {
                c2437h0.r(abstractC0752d0.I());
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    i10 = abstractC0752d0.p();
                }
            } while (i10 == this.f746b);
        } else {
            int i12 = this.f746b & 7;
            if (i12 != 0) {
                if (i12 != 2) {
                    throw new C2383b0();
                }
                int l11 = abstractC0752d0.l() + abstractC0752d0.D();
                do {
                    z5.add(Long.valueOf(abstractC0752d0.I()));
                } while (abstractC0752d0.l() < l11);
                C(l11);
                return;
            }
            do {
                z5.add(Long.valueOf(abstractC0752d0.I()));
                if (abstractC0752d0.k()) {
                    return;
                } else {
                    p10 = abstractC0752d0.p();
                }
            } while (p10 == this.f746b);
            i10 = p10;
        }
        this.f748d = i10;
    }

    public void z(int i10) {
        if ((this.f746b & 7) != i10) {
            throw new C2383b0();
        }
    }

    public /* synthetic */ h(int i10, Object obj) {
        this.f745a = i10;
        this.f749e = obj;
    }

    public h(AbstractC0752d0 abstractC0752d0) {
        this.f745a = 3;
        this.f748d = 0;
        this.f749e = abstractC0752d0;
        abstractC0752d0.f13137b = this;
    }

    public h() {
        this.f745a = 8;
        int highestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.f748d = highestOneBit - 1;
        this.f749e = new int[highestOneBit];
    }

    public h(int i10, int i11) {
        this.f745a = 7;
        this.f749e = new n[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            ((n[]) this.f749e)[i12] = new n(((i11 + 4) * 17) + 1);
        }
        this.f748d = i11 * 17;
        this.f747c = i10;
        this.f746b = -1;
    }

    public h(int i10, int i11, int i12, J j10) {
        this.f745a = 2;
        this.f746b = i10;
        this.f747c = i11;
        this.f748d = i12;
        this.f749e = j10;
    }
}
