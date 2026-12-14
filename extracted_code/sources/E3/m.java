package E3;

import C2.P;
import androidx.media3.common.DrmInitData;
import k3.F;
import z2.C5387m;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final F f3818a;

    /* renamed from: d, reason: collision with root package name */
    public A f3821d;

    /* renamed from: e, reason: collision with root package name */
    public i f3822e;

    /* renamed from: f, reason: collision with root package name */
    public int f3823f;

    /* renamed from: g, reason: collision with root package name */
    public int f3824g;

    /* renamed from: h, reason: collision with root package name */
    public int f3825h;

    /* renamed from: i, reason: collision with root package name */
    public int f3826i;

    /* renamed from: j, reason: collision with root package name */
    public final androidx.media3.common.b f3827j;
    public boolean m;

    /* renamed from: b, reason: collision with root package name */
    public final z f3819b = new z();

    /* renamed from: c, reason: collision with root package name */
    public final C2.y f3820c = new C2.y();

    /* renamed from: k, reason: collision with root package name */
    public final C2.y f3828k = new C2.y(1);

    /* renamed from: l, reason: collision with root package name */
    public final C2.y f3829l = new C2.y();

    public m(F f6, A a2, i iVar, androidx.media3.common.b bVar) {
        this.f3818a = f6;
        this.f3821d = a2;
        this.f3822e = iVar;
        this.f3827j = bVar;
        j(a2, iVar);
    }

    public final int c() {
        int i10 = !this.m ? this.f3821d.f3773g[this.f3823f] : this.f3819b.f3947j[this.f3823f] ? 1 : 0;
        return g() != null ? i10 | 1073741824 : i10;
    }

    public final long d() {
        return !this.m ? this.f3821d.f3769c[this.f3823f] : this.f3819b.f3943f[this.f3825h];
    }

    public final long e() {
        if (!this.m) {
            return this.f3821d.f3772f[this.f3823f];
        }
        return this.f3819b.f3946i[this.f3823f];
    }

    public final int f() {
        return !this.m ? this.f3821d.f3770d[this.f3823f] : this.f3819b.f3945h[this.f3823f];
    }

    public final y g() {
        if (this.m) {
            z zVar = this.f3819b;
            i iVar = zVar.f3938a;
            String str = P.f2293a;
            int i10 = iVar.f3803a;
            y yVar = zVar.m;
            if (yVar == null) {
                y[] yVarArr = this.f3821d.f3767a.f3932l;
                yVar = yVarArr == null ? null : yVarArr[i10];
            }
            if (yVar != null && yVar.f3933a) {
                return yVar;
            }
        }
        return null;
    }

    public final boolean h() {
        this.f3823f++;
        if (!this.m) {
            return false;
        }
        int i10 = this.f3824g + 1;
        this.f3824g = i10;
        int[] iArr = this.f3819b.f3944g;
        int i11 = this.f3825h;
        if (i10 != iArr[i11]) {
            return true;
        }
        this.f3825h = i11 + 1;
        this.f3824g = 0;
        return false;
    }

    public final int i(int i10, int i11) {
        C2.y yVar;
        y g8 = g();
        if (g8 == null) {
            return 0;
        }
        int i12 = g8.f3936d;
        z zVar = this.f3819b;
        if (i12 != 0) {
            yVar = zVar.n;
        } else {
            byte[] bArr = g8.f3937e;
            String str = P.f2293a;
            int length = bArr.length;
            C2.y yVar2 = this.f3829l;
            yVar2.K(length, bArr);
            i12 = bArr.length;
            yVar = yVar2;
        }
        boolean z5 = zVar.f3948k && zVar.f3949l[this.f3823f];
        boolean z6 = z5 || i11 != 0;
        C2.y yVar3 = this.f3828k;
        yVar3.f2399a[0] = (byte) ((z6 ? 128 : 0) | i12);
        yVar3.M(0);
        F f6 = this.f3818a;
        f6.f(yVar3, 1, 1);
        f6.f(yVar, i12, 1);
        if (!z6) {
            return i12 + 1;
        }
        C2.y yVar4 = this.f3820c;
        if (!z5) {
            yVar4.J(8);
            byte[] bArr2 = yVar4.f2399a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = (byte) 0;
            bArr2[3] = (byte) (i11 & 255);
            bArr2[4] = (byte) ((i10 >> 24) & 255);
            bArr2[5] = (byte) ((i10 >> 16) & 255);
            bArr2[6] = (byte) ((i10 >> 8) & 255);
            bArr2[7] = (byte) (i10 & 255);
            f6.f(yVar4, 8, 1);
            return i12 + 9;
        }
        C2.y yVar5 = zVar.n;
        int G5 = yVar5.G();
        yVar5.N(-2);
        int i13 = (G5 * 6) + 2;
        if (i11 != 0) {
            yVar4.J(i13);
            byte[] bArr3 = yVar4.f2399a;
            yVar5.k(0, i13, bArr3);
            int i14 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i11;
            bArr3[2] = (byte) ((i14 >> 8) & 255);
            bArr3[3] = (byte) (i14 & 255);
        } else {
            yVar4 = yVar5;
        }
        f6.f(yVar4, i13, 1);
        return i12 + 1 + i13;
    }

    public final void j(A a2, i iVar) {
        this.f3821d = a2;
        this.f3822e = iVar;
        this.f3818a.b(this.f3827j);
        k();
    }

    public final void k() {
        z zVar = this.f3819b;
        zVar.f3941d = 0;
        zVar.f3951p = 0L;
        zVar.f3952q = false;
        zVar.f3948k = false;
        zVar.f3950o = false;
        zVar.m = null;
        this.f3823f = 0;
        this.f3825h = 0;
        this.f3824g = 0;
        this.f3826i = 0;
        this.m = false;
    }

    public final void l(long j10) {
        int i10 = this.f3823f;
        while (true) {
            z zVar = this.f3819b;
            if (i10 >= zVar.f3942e || zVar.f3946i[i10] > j10) {
                return;
            }
            if (zVar.f3947j[i10]) {
                this.f3826i = i10;
            }
            i10++;
        }
    }

    public final void m() {
        y g8 = g();
        if (g8 == null) {
            return;
        }
        z zVar = this.f3819b;
        C2.y yVar = zVar.n;
        int i10 = g8.f3936d;
        if (i10 != 0) {
            yVar.N(i10);
        }
        int i11 = this.f3823f;
        if (zVar.f3948k && zVar.f3949l[i11]) {
            yVar.N(yVar.G() * 6);
        }
    }

    public final void n(DrmInitData drmInitData) {
        x xVar = this.f3821d.f3767a;
        i iVar = this.f3819b.f3938a;
        String str = P.f2293a;
        int i10 = iVar.f3803a;
        y[] yVarArr = xVar.f3932l;
        y yVar = yVarArr == null ? null : yVarArr[i10];
        DrmInitData a2 = drmInitData.a(yVar != null ? yVar.f3934b : null);
        C5387m a10 = this.f3827j.a();
        a10.f58929q = a2;
        this.f3818a.b(new androidx.media3.common.b(a10));
    }
}
