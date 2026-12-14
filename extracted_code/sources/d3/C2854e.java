package d3;

import V2.r;
import android.util.SparseArray;
import fe.C3304a;
import k3.F;
import k3.p;
import k3.y;

/* renamed from: d3.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2854e implements p {

    /* renamed from: k, reason: collision with root package name */
    public static final C3304a f41753k = new C3304a();

    /* renamed from: a, reason: collision with root package name */
    public final k3.n f41754a;

    /* renamed from: b, reason: collision with root package name */
    public final int f41755b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.common.b f41756c;

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f41757d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final C2853d f41758e = C2853d.f41752a;

    /* renamed from: f, reason: collision with root package name */
    public boolean f41759f;

    /* renamed from: g, reason: collision with root package name */
    public r f41760g;

    /* renamed from: h, reason: collision with root package name */
    public long f41761h;

    /* renamed from: i, reason: collision with root package name */
    public y f41762i;

    /* renamed from: j, reason: collision with root package name */
    public androidx.media3.common.b[] f41763j;

    public C2854e(k3.n nVar, int i10, androidx.media3.common.b bVar) {
        this.f41754a = nVar;
        this.f41755b = i10;
        this.f41756c = bVar;
    }

    @Override // k3.p
    public final F B(int i10, int i11) {
        SparseArray sparseArray = this.f41757d;
        C2852c c2852c = (C2852c) sparseArray.get(i10);
        if (c2852c == null) {
            P4.y.x(this.f41763j == null);
            c2852c = new C2852c(i10, i11, i11 == this.f41755b ? this.f41756c : null, this.f41758e);
            r rVar = this.f41760g;
            long j10 = this.f41761h;
            if (rVar == null) {
                c2852c.f41750f = c2852c.f41747c;
            } else {
                c2852c.f41751g = j10;
                F r5 = rVar.r(i11);
                c2852c.f41750f = r5;
                androidx.media3.common.b bVar = c2852c.f41749e;
                if (bVar != null) {
                    r5.b(bVar);
                }
            }
            sparseArray.put(i10, c2852c);
        }
        return c2852c;
    }

    public final k3.j a() {
        y yVar = this.f41762i;
        if (yVar instanceof k3.j) {
            return (k3.j) yVar;
        }
        if (yVar instanceof C3.e) {
            return ((C3.e) yVar).f2422a;
        }
        return null;
    }

    public final void b(r rVar, long j10, long j11) {
        this.f41760g = rVar;
        this.f41761h = j11;
        boolean z5 = this.f41759f;
        k3.n nVar = this.f41754a;
        if (!z5) {
            nVar.b(this);
            if (j10 != -9223372036854775807L) {
                nVar.a(0L, j10);
            }
            this.f41759f = true;
            return;
        }
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        nVar.a(0L, j10);
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.f41757d;
            if (i10 >= sparseArray.size()) {
                return;
            }
            C2852c c2852c = (C2852c) sparseArray.valueAt(i10);
            if (rVar == null) {
                c2852c.f41750f = c2852c.f41747c;
            } else {
                c2852c.f41751g = j11;
                F r5 = rVar.r(c2852c.f41745a);
                c2852c.f41750f = r5;
                androidx.media3.common.b bVar = c2852c.f41749e;
                if (bVar != null) {
                    r5.b(bVar);
                }
            }
            i10++;
        }
    }

    @Override // k3.p
    public final void q(y yVar) {
        this.f41762i = yVar;
    }

    @Override // k3.p
    public final void y() {
        SparseArray sparseArray = this.f41757d;
        androidx.media3.common.b[] bVarArr = new androidx.media3.common.b[sparseArray.size()];
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            androidx.media3.common.b bVar = ((C2852c) sparseArray.valueAt(i10)).f41749e;
            bVar.getClass();
            bVarArr[i10] = bVar;
        }
        this.f41763j = bVarArr;
    }
}
