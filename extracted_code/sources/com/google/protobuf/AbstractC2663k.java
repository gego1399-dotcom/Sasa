package com.google.protobuf;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: com.google.protobuf.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2663k implements Iterable, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final C2659i f33463b = new C2659i(V.f33407b);

    /* renamed from: c, reason: collision with root package name */
    public static final InterfaceC2657h f33464c;

    /* renamed from: a, reason: collision with root package name */
    public int f33465a;

    static {
        f33464c = AbstractC2651e.a() ? new C2661j() : new ci.y0(28);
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

    public static C2659i r(int i10, int i11, byte[] bArr) {
        n(i10, i10 + i11, bArr.length);
        return new C2659i(f33464c.a(i10, i11, bArr));
    }

    public static C2659i s(String str) {
        return new C2659i(str.getBytes(V.f33406a));
    }

    public abstract String A(Charset charset);

    public final String B() {
        return size() == 0 ? "" : A(V.f33406a);
    }

    public abstract void D(AbstractC2680t abstractC2680t);

    public abstract byte f(int i10);

    public final int hashCode() {
        int i10 = this.f33465a;
        if (i10 == 0) {
            int size = size();
            i10 = y(size, size);
            if (i10 == 0) {
                i10 = 1;
            }
            this.f33465a = i10;
        }
        return i10;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new Ak.w(this);
    }

    public abstract int size();

    public abstract byte t(int i10);

    public final String toString() {
        String str;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            str = B0.R(this);
        } else {
            str = B0.R(z(47)) + "...";
        }
        StringBuilder sb2 = new StringBuilder("<ByteString@");
        sb2.append(hexString);
        sb2.append(" size=");
        sb2.append(size);
        sb2.append(" contents=\"");
        return A.B.q(sb2, str, "\">");
    }

    public abstract boolean w();

    public abstract AbstractC2671o x();

    public abstract int y(int i10, int i11);

    public abstract AbstractC2663k z(int i10);
}
