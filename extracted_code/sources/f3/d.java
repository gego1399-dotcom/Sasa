package F3;

import C2.y;
import dc.C2912h0;
import java.util.Arrays;
import k3.AbstractC4011b;
import k3.s;
import z2.C5387m;
import z2.E;

/* loaded from: classes3.dex */
public final class d extends j {
    public s n;

    /* renamed from: o, reason: collision with root package name */
    public c f4907o;

    public static boolean h(y yVar) {
        return yVar.a() >= 5 && yVar.z() == 127 && yVar.B() == 1179402563;
    }

    @Override // F3.j
    public final long c(y yVar) {
        byte[] bArr = yVar.f2399a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i10 = (bArr[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            yVar.N(4);
            yVar.H();
        }
        int O6 = AbstractC4011b.O(i10, yVar);
        yVar.M(0);
        return O6;
    }

    @Override // F3.j
    public final boolean e(y yVar, long j10, Y.i iVar) {
        byte[] bArr = yVar.f2399a;
        s sVar = this.n;
        if (sVar == null) {
            s sVar2 = new s(17, bArr);
            this.n = sVar2;
            C5387m a2 = sVar2.c(Arrays.copyOfRange(bArr, 9, yVar.f2401c), null).a();
            a2.f58926l = E.p("audio/ogg");
            iVar.f18534a = new androidx.media3.common.b(a2);
            return true;
        }
        byte b7 = bArr[0];
        if ((b7 & Byte.MAX_VALUE) != 3) {
            if (b7 != -1) {
                return true;
            }
            c cVar = this.f4907o;
            if (cVar != null) {
                cVar.f4903a = j10;
                iVar.f18535b = cVar;
            }
            ((androidx.media3.common.b) iVar.f18534a).getClass();
            return false;
        }
        C2912h0 R5 = AbstractC4011b.R(yVar);
        s sVar3 = new s(sVar.f50490a, sVar.f50491b, sVar.f50492c, sVar.f50493d, sVar.f50494e, sVar.f50496g, sVar.f50497h, sVar.f50499j, R5, sVar.f50501l);
        this.n = sVar3;
        c cVar2 = new c();
        cVar2.f4905c = sVar3;
        cVar2.f4906d = R5;
        cVar2.f4903a = -1L;
        cVar2.f4904b = -1L;
        this.f4907o = cVar2;
        return true;
    }

    @Override // F3.j
    public final void f(boolean z5) {
        super.f(z5);
        if (z5) {
            this.n = null;
            this.f4907o = null;
        }
    }
}
