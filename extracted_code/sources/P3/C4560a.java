package p3;

import C2.y;
import fe.C3304a;
import java.nio.ByteOrder;
import k3.AbstractC4011b;
import k3.h;
import k3.i;
import k3.o;
import k3.s;

/* renamed from: p3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4560a implements i {

    /* renamed from: a, reason: collision with root package name */
    public final s f53809a;

    /* renamed from: b, reason: collision with root package name */
    public final int f53810b;

    /* renamed from: c, reason: collision with root package name */
    public final C3304a f53811c = new C3304a();

    public C4560a(s sVar, int i10) {
        this.f53809a = sVar;
        this.f53810b = i10;
    }

    public final long a(o oVar) {
        C3304a c3304a;
        s sVar;
        int j10;
        while (true) {
            long u = oVar.u();
            long length = oVar.getLength() - 6;
            c3304a = this.f53811c;
            sVar = this.f53809a;
            if (u >= length) {
                break;
            }
            long u6 = oVar.u();
            y yVar = new y(17);
            int i10 = 0;
            boolean c2 = false;
            oVar.b(0, 2, yVar.f2399a);
            char g8 = yVar.g(0, ByteOrder.BIG_ENDIAN);
            int i11 = this.f53810b;
            if (g8 != i11) {
                oVar.p();
                oVar.w((int) (u6 - oVar.getPosition()));
            } else {
                byte[] bArr = yVar.f2399a;
                while (i10 < 15 && (j10 = oVar.j(2 + i10, 15 - i10, bArr)) != -1) {
                    i10 += j10;
                }
                yVar.L(i10 + 2);
                oVar.p();
                oVar.w((int) (u6 - oVar.getPosition()));
                c2 = AbstractC4011b.c(yVar, sVar, i11, c3304a);
            }
            if (c2) {
                break;
            }
            oVar.w(1);
        }
        if (oVar.u() < oVar.getLength() - 6) {
            return c3304a.f44676a;
        }
        oVar.w((int) (oVar.getLength() - oVar.u()));
        return sVar.f50499j;
    }

    @Override // k3.i
    public final h y(o oVar, long j10) {
        long position = oVar.getPosition();
        long a2 = a(oVar);
        long u = oVar.u();
        oVar.w(Math.max(6, this.f53809a.f50492c));
        long a10 = a(oVar);
        return (a2 > j10 || a10 <= j10) ? a10 <= j10 ? new h(-2, a10, oVar.u()) : new h(-1, a2, position) : new h(0, -9223372036854775807L, u);
    }
}
