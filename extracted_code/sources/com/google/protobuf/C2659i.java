package com.google.protobuf;

import java.nio.charset.Charset;

/* renamed from: com.google.protobuf.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2659i extends AbstractC2663k {

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f33460d;

    public C2659i(byte[] bArr) {
        this.f33465a = 0;
        bArr.getClass();
        this.f33460d = bArr;
    }

    @Override // com.google.protobuf.AbstractC2663k
    public final String A(Charset charset) {
        return new String(this.f33460d, E(), size(), charset);
    }

    @Override // com.google.protobuf.AbstractC2663k
    public final void D(AbstractC2680t abstractC2680t) {
        abstractC2680t.b0(E(), size(), this.f33460d);
    }

    public int E() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2663k) || size() != ((AbstractC2663k) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C2659i)) {
            return obj.equals(this);
        }
        C2659i c2659i = (C2659i) obj;
        int i10 = this.f33465a;
        int i11 = c2659i.f33465a;
        if (i10 != 0 && i11 != 0 && i10 != i11) {
            return false;
        }
        int size = size();
        if (size > c2659i.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c2659i.size()) {
            StringBuilder l10 = j0.f.l(size, "Ran off end of other: 0, ", ", ");
            l10.append(c2659i.size());
            throw new IllegalArgumentException(l10.toString());
        }
        byte[] bArr = c2659i.f33460d;
        int E10 = E() + size;
        int E11 = E();
        int E12 = c2659i.E();
        while (E11 < E10) {
            if (this.f33460d[E11] != bArr[E12]) {
                return false;
            }
            E11++;
            E12++;
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC2663k
    public byte f(int i10) {
        return this.f33460d[i10];
    }

    @Override // com.google.protobuf.AbstractC2663k
    public int size() {
        return this.f33460d.length;
    }

    @Override // com.google.protobuf.AbstractC2663k
    public byte t(int i10) {
        return this.f33460d[i10];
    }

    @Override // com.google.protobuf.AbstractC2663k
    public final boolean w() {
        int E10 = E();
        return Q0.f(E10, size() + E10, this.f33460d);
    }

    @Override // com.google.protobuf.AbstractC2663k
    public final AbstractC2671o x() {
        return AbstractC2671o.f(this.f33460d, E(), size(), true);
    }

    @Override // com.google.protobuf.AbstractC2663k
    public final int y(int i10, int i11) {
        int E10 = E();
        Charset charset = V.f33406a;
        for (int i12 = E10; i12 < E10 + i11; i12++) {
            i10 = (i10 * 31) + this.f33460d[i12];
        }
        return i10;
    }

    @Override // com.google.protobuf.AbstractC2663k
    public final AbstractC2663k z(int i10) {
        int n = AbstractC2663k.n(0, i10, size());
        if (n == 0) {
            return AbstractC2663k.f33463b;
        }
        return new C2655g(E(), n, this.f33460d);
    }
}
