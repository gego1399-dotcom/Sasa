package jf;

import kf.C4038a;

/* loaded from: classes3.dex */
public final class d extends f {

    /* renamed from: c, reason: collision with root package name */
    public final short f50058c;

    /* renamed from: d, reason: collision with root package name */
    public final short f50059d;

    public d(f fVar, int i10, int i11) {
        super(fVar);
        this.f50058c = (short) i10;
        this.f50059d = (short) i11;
    }

    @Override // jf.f
    public final void a(C4038a c4038a, byte[] bArr) {
        c4038a.b(this.f50058c, this.f50059d);
    }

    public final String toString() {
        short s6 = this.f50059d;
        return "<" + Integer.toBinaryString((1 << s6) | (((1 << s6) - 1) & this.f50058c) | (1 << s6)).substring(1) + '>';
    }
}
