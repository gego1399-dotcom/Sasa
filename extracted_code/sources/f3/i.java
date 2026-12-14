package F3;

import C2.y;
import hd.J;
import java.util.ArrayList;
import java.util.Arrays;
import k3.AbstractC4011b;
import z2.C5387m;
import z2.D;
import z2.E;

/* loaded from: classes3.dex */
public final class i extends j {

    /* renamed from: o, reason: collision with root package name */
    public static final byte[] f4923o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: p, reason: collision with root package name */
    public static final byte[] f4924p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean h(y yVar, byte[] bArr) {
        if (yVar.a() < bArr.length) {
            return false;
        }
        int i10 = yVar.f2400b;
        byte[] bArr2 = new byte[bArr.length];
        yVar.k(0, bArr.length, bArr2);
        yVar.M(i10);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean i(y yVar) {
        return h(yVar, f4923o);
    }

    @Override // F3.j
    public final long c(y yVar) {
        byte[] bArr = yVar.f2399a;
        return (this.f4933i * AbstractC4011b.o(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // F3.j
    public final boolean e(y yVar, long j10, Y.i iVar) {
        if (h(yVar, f4923o)) {
            byte[] copyOf = Arrays.copyOf(yVar.f2399a, yVar.f2401c);
            int i10 = copyOf[9] & 255;
            ArrayList a2 = AbstractC4011b.a(copyOf);
            if (((androidx.media3.common.b) iVar.f18534a) == null) {
                C5387m c5387m = new C5387m();
                c5387m.f58926l = E.p("audio/ogg");
                c5387m.m = E.p("audio/opus");
                c5387m.f58905E = i10;
                c5387m.f58906F = 48000;
                c5387m.f58928p = a2;
                iVar.f18534a = new androidx.media3.common.b(c5387m);
                return true;
            }
        } else {
            if (!h(yVar, f4924p)) {
                ((androidx.media3.common.b) iVar.f18534a).getClass();
                return false;
            }
            ((androidx.media3.common.b) iVar.f18534a).getClass();
            if (!this.n) {
                this.n = true;
                yVar.N(8);
                D L10 = AbstractC4011b.L(J.E((String[]) AbstractC4011b.T(yVar, false, false).f47495b));
                if (L10 != null) {
                    C5387m a10 = ((androidx.media3.common.b) iVar.f18534a).a();
                    a10.f58925k = L10.b(((androidx.media3.common.b) iVar.f18534a).f21808l);
                    iVar.f18534a = new androidx.media3.common.b(a10);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // F3.j
    public final void f(boolean z5) {
        super.f(z5);
        if (z5) {
            this.n = false;
        }
    }
}
