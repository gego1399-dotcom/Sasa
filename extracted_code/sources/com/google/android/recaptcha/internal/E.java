package com.google.android.recaptcha.internal;

import Ak.C0111h;
import R1.AbstractC0752d0;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes3.dex */
public abstract class E implements Iterable, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final C f31594b = new C(AbstractC2374a0.f32155a);

    /* renamed from: a, reason: collision with root package name */
    public int f31595a = 0;

    static {
        int i10 = AbstractC2570w.f32705a;
    }

    public static E D(Iterator it, int i10) {
        if (i10 <= 0) {
            Locale locale = Locale.ROOT;
            throw new IllegalArgumentException(Rh.C.j(i10, "length (", ") must be >= 1"));
        }
        if (i10 == 1) {
            return (E) it.next();
        }
        int i11 = i10 >>> 1;
        E D10 = D(it, i11);
        E D11 = D(it, i10 - i11);
        if (Integer.MAX_VALUE - D10.s() < D11.s()) {
            int s6 = D10.s();
            int s10 = D11.s();
            StringBuilder sb2 = new StringBuilder(String.valueOf(s6).length() + 31 + String.valueOf(s10).length());
            sb2.append("ByteString would be too long: ");
            sb2.append(s6);
            sb2.append("+");
            sb2.append(s10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (D11.s() == 0) {
            return D10;
        }
        if (D10.s() == 0) {
            return D11;
        }
        int s11 = D11.s() + D10.s();
        C c2 = f31594b;
        if (s11 < 128) {
            int s12 = D10.s();
            int s13 = D11.s();
            int i12 = s12 + s13;
            byte[] bArr = new byte[i12];
            f(0, s12, D10.s());
            f(0, s12, i12);
            if (s12 > 0) {
                D10.x(bArr, 0, 0, s12);
            }
            f(0, s13, D11.s());
            f(s12, i12, i12);
            if (s13 > 0) {
                D11.x(bArr, 0, s12, s13);
            }
            if (i12 == 0) {
                return c2;
            }
            try {
                return new C(bArr);
            } catch (C2392c0 e10) {
                throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
            }
        }
        if (D10 instanceof C2571w0) {
            C2571w0 c2571w0 = (C2571w0) D10;
            E e11 = c2571w0.f32708d;
            E e12 = c2571w0.f32709e;
            if (D11.s() + e12.s() < 128) {
                int s14 = e12.s();
                int s15 = D11.s();
                int i13 = s14 + s15;
                byte[] bArr2 = new byte[i13];
                f(0, s14, e12.s());
                f(0, s14, i13);
                if (s14 > 0) {
                    e12.x(bArr2, 0, 0, s14);
                }
                f(0, s15, D11.s());
                f(s14, i13, i13);
                if (s15 > 0) {
                    D11.x(bArr2, 0, s14, s15);
                }
                if (i13 != 0) {
                    try {
                        c2 = new C(bArr2);
                    } catch (C2392c0 e13) {
                        throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e13);
                    }
                }
                return new C2571w0(e11, c2);
            }
            if (e11.G() > e12.G() && c2571w0.f32711g > D11.G()) {
                return new C2571w0(e11, new C2571w0(e12, D11));
            }
        }
        if (s11 >= C2571w0.M(Math.max(D10.G(), D11.G()) + 1)) {
            return new C2571w0(D10, D11);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        M6.p(D10, arrayDeque);
        M6.p(D11, arrayDeque);
        E e14 = (E) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            e14 = new C2571w0((E) arrayDeque.pop(), e14);
        }
        return e14;
    }

    public static C J(int i10, int i11, byte[] bArr) {
        try {
            return K(i10, i11, bArr);
        } catch (C2392c0 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    public static C K(int i10, int i11, byte[] bArr) {
        if (i11 == 0) {
            return f31594b;
        }
        f(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new C(bArr2);
    }

    public static int f(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(Rh.C.t(new StringBuilder(String.valueOf(i10).length() + 21), "Beginning index: ", i10, " < 0"));
        }
        if (i11 < i10) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 44 + String.valueOf(i11).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i10);
            sb2.append(", ");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i11).length() + 15 + String.valueOf(i12).length());
        sb3.append("End index: ");
        sb3.append(i11);
        sb3.append(" >= ");
        sb3.append(i12);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static /* synthetic */ boolean n(int i10, int i11, int i12, byte[] bArr, byte[] bArr2) {
        int i13 = i10 + i12;
        f(i10, i13, bArr.length);
        f(i11, i12 + i11, bArr2.length);
        while (i10 < i13) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public abstract String A();

    public abstract boolean B(E e10);

    public abstract int E(int i10, int i11, int i12);

    public abstract AbstractC0752d0 F();

    public abstract int G();

    public abstract boolean H();

    @Override // java.lang.Iterable
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public AbstractC2597z iterator() {
        return new C2588y(this);
    }

    public final byte[] L() {
        int s6 = s();
        if (s6 == 0) {
            return AbstractC2374a0.f32155a;
        }
        byte[] bArr = new byte[s6];
        x(bArr, 0, 0, s6);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        int s6 = s();
        if (s6 != e10.s()) {
            return false;
        }
        if (s6 == 0) {
            return true;
        }
        int i10 = this.f31595a;
        int i11 = e10.f31595a;
        if (i10 == 0 || i11 == 0 || i10 == i11) {
            return B(e10);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f31595a;
        if (i10 == 0) {
            int s6 = s();
            i10 = E(s6, 0, s6);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f31595a = i10;
        }
        return i10;
    }

    public abstract byte r(int i10);

    public abstract int s();

    public abstract E t(int i10, int i11);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int s6 = s();
        String g8 = s() <= 50 ? AbstractC2550t6.g(L()) : AbstractC2550t6.g(w(0, 47).L()).concat("...");
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(s6);
        sb2.append(" contents=\"");
        return A.B.q(sb2, g8, "\">");
    }

    public abstract E w(int i10, int i11);

    public abstract void x(byte[] bArr, int i10, int i11, int i12);

    public abstract ByteBuffer y();

    public abstract void z(C0111h c0111h);
}
