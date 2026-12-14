package com.google.crypto.tink.shaded.protobuf;

import ci.y0;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: com.google.crypto.tink.shaded.protobuf.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2615j implements Iterable, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final C2613h f32940b = new C2613h(E.f32871c);

    /* renamed from: c, reason: collision with root package name */
    public static final InterfaceC2612g f32941c;

    /* renamed from: a, reason: collision with root package name */
    public int f32942a;

    static {
        f32941c = AbstractC2608c.a() ? new C2614i() : new y0(21);
    }

    public static int n(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(Rh.C.j(i10, "Beginning index: ", " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "Beginning index larger than ending index: ", i11, ", "));
        }
        throw new IndexOutOfBoundsException(j0.f.g(i11, "End index: ", i12, " >= "));
    }

    public static C2613h r(int i10, int i11, byte[] bArr) {
        n(i10, i10 + i11, bArr.length);
        return new C2613h(f32941c.a(i10, i11, bArr));
    }

    public abstract byte f(int i10);

    public final int hashCode() {
        int i10 = this.f32942a;
        if (i10 != 0) {
            return i10;
        }
        int size = size();
        C2613h c2613h = (C2613h) this;
        int x10 = c2613h.x();
        int i11 = size;
        for (int i12 = x10; i12 < x10 + size; i12++) {
            i11 = (i11 * 31) + c2613h.f32933d[i12];
        }
        if (i11 == 0) {
            i11 = 1;
        }
        this.f32942a = i11;
        return i11;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new Ak.w(this);
    }

    public abstract void s(int i10, byte[] bArr);

    public abstract int size();

    public abstract byte t(int i10);

    public final String toString() {
        C2613h c2611f;
        String sb2;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb2 = T.b(this);
        } else {
            StringBuilder sb3 = new StringBuilder();
            C2613h c2613h = (C2613h) this;
            int n = n(0, 47, c2613h.size());
            if (n == 0) {
                c2611f = f32940b;
            } else {
                c2611f = new C2611f(c2613h.x(), n, c2613h.f32933d);
            }
            sb3.append(T.b(c2611f));
            sb3.append("...");
            sb2 = sb3.toString();
        }
        StringBuilder sb4 = new StringBuilder("<ByteString@");
        sb4.append(hexString);
        sb4.append(" size=");
        sb4.append(size);
        sb4.append(" contents=\"");
        return A.B.q(sb4, sb2, "\">");
    }

    public final byte[] w() {
        int size = size();
        if (size == 0) {
            return E.f32871c;
        }
        byte[] bArr = new byte[size];
        s(size, bArr);
        return bArr;
    }
}
