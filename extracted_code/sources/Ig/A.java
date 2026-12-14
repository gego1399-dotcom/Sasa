package Ig;

import Vl.InterfaceC1020k;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class A extends E {
    public static final String[] m = new String[128];

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC1020k f7941j;

    /* renamed from: k, reason: collision with root package name */
    public String f7942k = ":";

    /* renamed from: l, reason: collision with root package name */
    public String f7943l;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            m[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public A(InterfaceC1020k interfaceC1020k) {
        if (interfaceC1020k == null) {
            throw new NullPointerException("sink == null");
        }
        this.f7941j = interfaceC1020k;
        j(6);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void T(Vl.InterfaceC1020k r6, java.lang.String r7) {
        /*
            r0 = 34
            r6.writeByte(r0)
            int r1 = r7.length()
            r2 = 0
            r3 = r2
        Lb:
            if (r2 >= r1) goto L36
            char r4 = r7.charAt(r2)
            r5 = 128(0x80, float:1.794E-43)
            if (r4 >= r5) goto L1c
            java.lang.String[] r5 = Ig.A.m
            r4 = r5[r4]
            if (r4 != 0) goto L29
            goto L33
        L1c:
            r5 = 8232(0x2028, float:1.1535E-41)
            if (r4 != r5) goto L23
            java.lang.String r4 = "\\u2028"
            goto L29
        L23:
            r5 = 8233(0x2029, float:1.1537E-41)
            if (r4 != r5) goto L33
            java.lang.String r4 = "\\u2029"
        L29:
            if (r3 >= r2) goto L2e
            r6.O1(r3, r2, r7)
        L2e:
            r6.m0(r4)
            int r3 = r2 + 1
        L33:
            int r2 = r2 + 1
            goto Lb
        L36:
            if (r3 >= r1) goto L3b
            r6.O1(r3, r1, r7)
        L3b:
            r6.writeByte(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ig.A.T(Vl.k, java.lang.String):void");
    }

    public final void C() {
        if (this.f7955e == null) {
            return;
        }
        InterfaceC1020k interfaceC1020k = this.f7941j;
        interfaceC1020k.writeByte(10);
        int i10 = this.f7951a;
        for (int i11 = 1; i11 < i10; i11++) {
            interfaceC1020k.m0(this.f7955e);
        }
    }

    public final void R(char c2, int i10, int i11) {
        int i12;
        int i13 = this.f7951a;
        int i14 = this.f7959i;
        if (i13 == i14 && ((i12 = this.f7952b[i13 - 1]) == i10 || i12 == i11)) {
            this.f7959i = ~i14;
            return;
        }
        u();
        c();
        j(i10);
        this.f7954d[this.f7951a - 1] = 0;
        this.f7941j.writeByte(c2);
    }

    public final void X() {
        if (this.f7943l != null) {
            int i10 = i();
            InterfaceC1020k interfaceC1020k = this.f7941j;
            if (i10 == 5) {
                interfaceC1020k.writeByte(44);
            } else if (i10 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            C();
            this.f7952b[this.f7951a - 1] = 4;
            T(interfaceC1020k, this.f7943l);
            this.f7943l = null;
        }
    }

    @Override // Ig.E
    public final E a() {
        if (this.f7958h) {
            throw new IllegalStateException("Array cannot be used as a map key in JSON at path " + f());
        }
        X();
        R('[', 1, 2);
        return this;
    }

    @Override // Ig.E
    public final E b() {
        if (this.f7958h) {
            throw new IllegalStateException("Object cannot be used as a map key in JSON at path " + f());
        }
        X();
        R('{', 3, 5);
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f7941j.close();
        int i10 = this.f7951a;
        if (i10 > 1 || (i10 == 1 && this.f7952b[i10 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f7951a = 0;
    }

    @Override // Ig.E
    public final E d() {
        v(']', 1, 2);
        return this;
    }

    @Override // Ig.E
    public final E e() {
        this.f7958h = false;
        v('}', 3, 5);
        return this;
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.f7951a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f7941j.flush();
    }

    @Override // Ig.E
    public final E g(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f7951a == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        int i10 = i();
        if ((i10 != 3 && i10 != 5) || this.f7943l != null || this.f7958h) {
            throw new IllegalStateException("Nesting problem.");
        }
        this.f7943l = str;
        this.f7953c[this.f7951a - 1] = str;
        return this;
    }

    @Override // Ig.E
    public final E h() {
        if (this.f7958h) {
            throw new IllegalStateException("null cannot be used as a map key in JSON at path " + f());
        }
        if (this.f7943l != null) {
            if (!this.f7957g) {
                this.f7943l = null;
                return this;
            }
            X();
        }
        u();
        this.f7941j.m0("null");
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // Ig.E
    public final void k(String str) {
        super.k(str);
        this.f7942k = !str.isEmpty() ? ": " : ":";
    }

    @Override // Ig.E
    public final E l(double d7) {
        if (!this.f7956f && (Double.isNaN(d7) || Double.isInfinite(d7))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d7);
        }
        if (this.f7958h) {
            this.f7958h = false;
            g(Double.toString(d7));
            return this;
        }
        X();
        u();
        this.f7941j.m0(Double.toString(d7));
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // Ig.E
    public final E m(long j10) {
        if (this.f7958h) {
            this.f7958h = false;
            g(Long.toString(j10));
            return this;
        }
        X();
        u();
        this.f7941j.m0(Long.toString(j10));
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // Ig.E
    public final E o(Float f6) {
        if (f6 == null) {
            h();
            return this;
        }
        String obj = f6.toString();
        if (!this.f7956f && (obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + f6);
        }
        if (this.f7958h) {
            this.f7958h = false;
            g(obj);
            return this;
        }
        X();
        u();
        this.f7941j.m0(obj);
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // Ig.E
    public final E p(String str) {
        if (str == null) {
            h();
            return this;
        }
        if (this.f7958h) {
            this.f7958h = false;
            g(str);
            return this;
        }
        X();
        u();
        T(this.f7941j, str);
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    @Override // Ig.E
    public final E q(boolean z5) {
        if (this.f7958h) {
            throw new IllegalStateException("Boolean cannot be used as a map key in JSON at path " + f());
        }
        X();
        u();
        this.f7941j.m0(z5 ? "true" : "false");
        int[] iArr = this.f7954d;
        int i10 = this.f7951a - 1;
        iArr[i10] = iArr[i10] + 1;
        return this;
    }

    public final void u() {
        int i10 = i();
        int i11 = 2;
        if (i10 != 1) {
            InterfaceC1020k interfaceC1020k = this.f7941j;
            if (i10 != 2) {
                if (i10 == 4) {
                    interfaceC1020k.m0(this.f7942k);
                    i11 = 5;
                } else {
                    if (i10 == 9) {
                        throw new IllegalStateException("Sink from valueSink() was not closed");
                    }
                    if (i10 != 6) {
                        if (i10 != 7) {
                            throw new IllegalStateException("Nesting problem.");
                        }
                        if (!this.f7956f) {
                            throw new IllegalStateException("JSON must have only one top-level value.");
                        }
                    }
                    i11 = 7;
                }
                this.f7952b[this.f7951a - 1] = i11;
            }
            interfaceC1020k.writeByte(44);
        }
        C();
        this.f7952b[this.f7951a - 1] = i11;
    }

    public final void v(char c2, int i10, int i11) {
        int i12 = i();
        if (i12 != i11 && i12 != i10) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f7943l != null) {
            throw new IllegalStateException("Dangling name: " + this.f7943l);
        }
        int i13 = this.f7951a;
        int i14 = ~this.f7959i;
        if (i13 == i14) {
            this.f7959i = i14;
            return;
        }
        int i15 = i13 - 1;
        this.f7951a = i15;
        this.f7953c[i15] = null;
        int[] iArr = this.f7954d;
        int i16 = i13 - 2;
        iArr[i16] = iArr[i16] + 1;
        if (i12 == i11) {
            C();
        }
        this.f7941j.writeByte(c2);
    }
}
