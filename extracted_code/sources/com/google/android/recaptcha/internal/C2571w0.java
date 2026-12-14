package com.google.android.recaptcha.internal;

import Ak.C0111h;
import R1.AbstractC0752d0;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.recaptcha.internal.w0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2571w0 extends E {

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f32706h = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};

    /* renamed from: c, reason: collision with root package name */
    public final int f32707c;

    /* renamed from: d, reason: collision with root package name */
    public final E f32708d;

    /* renamed from: e, reason: collision with root package name */
    public final E f32709e;

    /* renamed from: f, reason: collision with root package name */
    public final int f32710f;

    /* renamed from: g, reason: collision with root package name */
    public final int f32711g;

    public C2571w0(E e10, E e11) {
        this.f32708d = e10;
        this.f32709e = e11;
        int s6 = e10.s();
        this.f32710f = s6;
        this.f32707c = e11.s() + s6;
        this.f32711g = Math.max(e10.G(), e11.G()) + 1;
    }

    public static int M(int i10) {
        if (i10 >= 47) {
            return Integer.MAX_VALUE;
        }
        return f32706h[i10];
    }

    @Override // com.google.android.recaptcha.internal.E
    public final String A() {
        return new String(L(), StandardCharsets.UTF_8);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final boolean B(E e10) {
        Ak.A a2 = new Ak.A(this);
        B b7 = a2.b();
        Ak.A a10 = new Ak.A(e10);
        B b8 = a10.b();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int s6 = b7.s() - i10;
            int s10 = b8.s() - i11;
            int min = Math.min(s6, s10);
            if (!(i10 == 0 ? b7.M(b8, i11, min) : b8.M(b7, i10, min))) {
                return false;
            }
            i12 += min;
            int i13 = this.f32707c;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (min == s6) {
                i10 = 0;
                b7 = a2.b();
            } else {
                i10 += min;
                b7 = b7;
            }
            if (min == s10) {
                b8 = a10.b();
                i11 = 0;
            } else {
                i11 += min;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.E
    public final int E(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        E e10 = this.f32708d;
        int i14 = this.f32710f;
        if (i13 <= i14) {
            return e10.E(i10, i11, i12);
        }
        E e11 = this.f32709e;
        if (i11 >= i14) {
            return e11.E(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return e11.E(e10.E(i10, i11, i15), 0, i12 - i15);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final AbstractC0752d0 F() {
        B b7;
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(this.f32711g);
        arrayDeque.push(this);
        E e10 = this.f32708d;
        while (e10 instanceof C2571w0) {
            C2571w0 c2571w0 = (C2571w0) e10;
            arrayDeque.push(c2571w0);
            e10 = c2571w0.f32708d;
        }
        B b8 = (B) e10;
        while (true) {
            if (!(b8 != null)) {
                C2401d0 c2401d0 = new C2401d0();
                c2401d0.f32241a = arrayList.iterator();
                c2401d0.f32243c = 0;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c2401d0.f32243c++;
                }
                c2401d0.f32244d = -1;
                if (!c2401d0.a()) {
                    c2401d0.f32242b = AbstractC2374a0.f32156b;
                    c2401d0.f32245e = 0;
                }
                return new G(c2401d0);
            }
            if (b8 == null) {
                throw new NoSuchElementException();
            }
            while (true) {
                if (arrayDeque.isEmpty()) {
                    b7 = null;
                    break;
                }
                E e11 = ((C2571w0) arrayDeque.pop()).f32709e;
                while (e11 instanceof C2571w0) {
                    C2571w0 c2571w02 = (C2571w0) e11;
                    arrayDeque.push(c2571w02);
                    e11 = c2571w02.f32708d;
                }
                b7 = (B) e11;
                if (b7.s() == 0) {
                }
            }
            arrayList.add(b8.y());
            b8 = b7;
        }
    }

    @Override // com.google.android.recaptcha.internal.E
    public final int G() {
        return this.f32711g;
    }

    @Override // com.google.android.recaptcha.internal.E
    public final boolean H() {
        return this.f32707c >= M(this.f32711g);
    }

    @Override // com.google.android.recaptcha.internal.E
    /* renamed from: I */
    public final AbstractC2597z iterator() {
        return new C2562v0(this);
    }

    @Override // com.google.android.recaptcha.internal.E, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C2562v0(this);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final byte r(int i10) {
        int i11 = this.f32710f;
        return i10 < i11 ? this.f32708d.r(i10) : this.f32709e.r(i10 - i11);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final int s() {
        return this.f32707c;
    }

    @Override // com.google.android.recaptcha.internal.E
    public final E t(int i10, int i11) {
        return w(i10, i11);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final E w(int i10, int i11) {
        int i12 = this.f32707c;
        int f6 = E.f(i10, i11, i12);
        if (f6 == 0) {
            return E.f31594b;
        }
        if (f6 == i12) {
            return this;
        }
        E e10 = this.f32708d;
        int i13 = this.f32710f;
        if (i11 <= i13) {
            return e10.t(i10, i11);
        }
        int i14 = i11 - i13;
        E e11 = this.f32709e;
        return i10 >= i13 ? e11.t(i10 - i13, i14) : new C2571w0(e10.t(i10, e10.s()), e11.t(0, i14));
    }

    @Override // com.google.android.recaptcha.internal.E
    public final void x(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        E e10 = this.f32708d;
        int i14 = this.f32710f;
        if (i13 <= i14) {
            e10.x(bArr, i10, i11, i12);
            return;
        }
        E e11 = this.f32709e;
        if (i10 >= i14) {
            e11.x(bArr, i10 - i14, i11, i12);
            return;
        }
        int i15 = i14 - i10;
        e10.x(bArr, i10, i11, i15);
        e11.x(bArr, 0, i11 + i15, i12 - i15);
    }

    @Override // com.google.android.recaptcha.internal.E
    public final void z(C0111h c0111h) {
        this.f32708d.z(c0111h);
        this.f32709e.z(c0111h);
    }
}
