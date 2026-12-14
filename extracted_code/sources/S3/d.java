package S3;

import C2.AbstractC0209b;
import C2.P;
import P4.y;
import android.util.Pair;
import fe.C3304a;
import k3.AbstractC4011b;
import k3.F;
import k3.n;
import k3.o;
import k3.p;

/* loaded from: classes.dex */
public final class d implements n {

    /* renamed from: a, reason: collision with root package name */
    public p f14976a;

    /* renamed from: b, reason: collision with root package name */
    public F f14977b;

    /* renamed from: e, reason: collision with root package name */
    public b f14980e;

    /* renamed from: c, reason: collision with root package name */
    public int f14978c = 0;

    /* renamed from: d, reason: collision with root package name */
    public long f14979d = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f14981f = -1;

    /* renamed from: g, reason: collision with root package name */
    public long f14982g = -1;

    @Override // k3.n
    public final void a(long j10, long j11) {
        this.f14978c = j10 == 0 ? 0 : 4;
        b bVar = this.f14980e;
        if (bVar != null) {
            bVar.b(j11);
        }
    }

    @Override // k3.n
    public final void b(p pVar) {
        this.f14976a = pVar;
        this.f14977b = pVar.B(0, 1);
        pVar.y();
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        return g.a(oVar);
    }

    @Override // k3.n
    public final int d(o oVar, C3304a c3304a) {
        this.f14977b.getClass();
        String str = P.f2293a;
        int i10 = this.f14978c;
        if (i10 == 0) {
            y.x(oVar.getPosition() == 0);
            int i11 = this.f14981f;
            if (i11 != -1) {
                oVar.z(i11);
                this.f14978c = 4;
                return 0;
            }
            if (!g.a(oVar)) {
                throw z2.F.a(null, "Unsupported or unrecognized wav file type.");
            }
            oVar.z((int) (oVar.u() - oVar.getPosition()));
            this.f14978c = 1;
            return 0;
        }
        if (i10 == 1) {
            this.f14979d = g.c(oVar);
            this.f14978c = 2;
            return 0;
        }
        if (i10 == 2) {
            e b7 = g.b(oVar);
            int i12 = b7.f14983a;
            if (i12 == 17) {
                this.f14980e = new a(this.f14976a, this.f14977b, b7);
            } else if (i12 == 6) {
                this.f14980e = new c(this.f14976a, this.f14977b, b7, "audio/g711-alaw", -1);
            } else if (i12 == 7) {
                this.f14980e = new c(this.f14976a, this.f14977b, b7, "audio/g711-mlaw", -1);
            } else {
                int p10 = AbstractC4011b.p(i12, b7.f14987e);
                if (p10 == 0) {
                    throw z2.F.c("Unsupported WAV format type: " + i12);
                }
                this.f14980e = new c(this.f14976a, this.f14977b, b7, "audio/raw", p10);
            }
            this.f14978c = 3;
            return 0;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            y.x(this.f14982g != -1);
            long position = this.f14982g - oVar.getPosition();
            b bVar = this.f14980e;
            bVar.getClass();
            return bVar.c(oVar, position) ? -1 : 0;
        }
        Pair e10 = g.e(oVar);
        this.f14981f = ((Long) e10.first).intValue();
        long longValue = ((Long) e10.second).longValue();
        long j10 = this.f14979d;
        if (j10 != -1 && longValue == 4294967295L) {
            longValue = j10;
        }
        this.f14982g = this.f14981f + longValue;
        long length = oVar.getLength();
        if (length != -1 && this.f14982g > length) {
            AbstractC0209b.g("WavExtractor", "Data exceeds input length: " + this.f14982g + ", " + length);
            this.f14982g = length;
        }
        b bVar2 = this.f14980e;
        bVar2.getClass();
        bVar2.a(this.f14981f, this.f14982g);
        this.f14978c = 4;
        return 0;
    }

    @Override // k3.n
    public final void release() {
    }
}
