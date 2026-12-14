package jf;

import kf.C4038a;

/* renamed from: jf.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3942a extends f {

    /* renamed from: c, reason: collision with root package name */
    public final short f50051c;

    /* renamed from: d, reason: collision with root package name */
    public final short f50052d;

    public C3942a(f fVar, int i10, int i11) {
        super(fVar);
        this.f50051c = (short) i10;
        this.f50052d = (short) i11;
    }

    @Override // jf.f
    public final void a(C4038a c4038a, byte[] bArr) {
        int i10 = 0;
        while (true) {
            short s6 = this.f50052d;
            if (i10 >= s6) {
                return;
            }
            if (i10 == 0 || (i10 == 31 && s6 <= 62)) {
                c4038a.b(31, 5);
                if (s6 > 62) {
                    c4038a.b(s6 - 31, 16);
                } else if (i10 == 0) {
                    c4038a.b(Math.min((int) s6, 31), 5);
                } else {
                    c4038a.b(s6 - 31, 5);
                }
            }
            c4038a.b(bArr[this.f50051c + i10], 8);
            i10++;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append((int) this.f50051c);
        sb2.append("::");
        sb2.append((r1 + this.f50052d) - 1);
        sb2.append('>');
        return sb2.toString();
    }
}
