package P2;

import A.B;
import C2.P;
import P4.y;
import androidx.room.I;
import c3.e0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class m implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f12124a;

    /* renamed from: b, reason: collision with root package name */
    public final q f12125b;

    /* renamed from: c, reason: collision with root package name */
    public int f12126c = -1;

    public m(q qVar, int i10) {
        this.f12125b = qVar;
        this.f12124a = i10;
    }

    @Override // c3.e0
    public final void a() {
        int i10 = this.f12126c;
        q qVar = this.f12125b;
        if (i10 == -2) {
            qVar.m();
            throw new t(B.m("Unable to bind a sample queue to TrackGroup with MIME type ", qVar.f12147I.a(this.f12124a).f58810d[0].n, "."));
        }
        if (i10 == -1) {
            qVar.G();
        } else if (i10 != -3) {
            qVar.G();
            qVar.f12181v[i10].z();
        }
    }

    public final void b() {
        y.k(this.f12126c == -1);
        q qVar = this.f12125b;
        qVar.m();
        qVar.f12149K.getClass();
        int[] iArr = qVar.f12149K;
        int i10 = this.f12124a;
        int i11 = iArr[i10];
        if (i11 == -1) {
            if (qVar.f12148J.contains(qVar.f12147I.a(i10))) {
                i11 = -3;
            }
            i11 = -2;
        } else {
            boolean[] zArr = qVar.f12152N;
            if (!zArr[i11]) {
                zArr[i11] = true;
            }
            i11 = -2;
        }
        this.f12126c = i11;
    }

    public final boolean c() {
        int i10 = this.f12126c;
        return (i10 == -1 || i10 == -3 || i10 == -2) ? false : true;
    }

    @Override // c3.e0
    public final boolean isReady() {
        if (this.f12126c == -3) {
            return true;
        }
        if (!c()) {
            return false;
        }
        int i10 = this.f12126c;
        q qVar = this.f12125b;
        return !qVar.E() && qVar.f12181v[i10].x(qVar.f12158T);
    }

    @Override // c3.e0
    public final int m(long j10) {
        if (!c()) {
            return 0;
        }
        int i10 = this.f12126c;
        q qVar = this.f12125b;
        if (qVar.E()) {
            return 0;
        }
        p pVar = qVar.f12181v[i10];
        int v10 = pVar.v(j10, qVar.f12158T);
        ArrayList arrayList = qVar.n;
        Object obj = null;
        if (arrayList == null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    obj = it.next();
                } while (it.hasNext());
            }
        } else if (!arrayList.isEmpty()) {
            obj = j0.f.d(1, arrayList);
        }
        j jVar = (j) obj;
        if (jVar != null && !jVar.g()) {
            v10 = Math.min(v10, jVar.f(i10) - pVar.t());
        }
        pVar.H(v10);
        return v10;
    }

    @Override // c3.e0
    public final int n(io.sentry.internal.debugmeta.b bVar, H2.f fVar, int i10) {
        androidx.media3.common.b bVar2;
        if (this.f12126c == -3) {
            fVar.a(4);
            return -4;
        }
        if (c()) {
            int i11 = this.f12126c;
            q qVar = this.f12125b;
            ArrayList arrayList = qVar.n;
            if (!qVar.E()) {
                int i12 = 0;
                if (!arrayList.isEmpty()) {
                    int i13 = 0;
                    loop0: while (i13 < arrayList.size() - 1) {
                        int i14 = ((j) arrayList.get(i13)).f12080k;
                        int length = qVar.f12181v.length;
                        for (int i15 = 0; i15 < length; i15++) {
                            if (qVar.f12152N[i15] && qVar.f12181v[i15].B() == i14) {
                                break loop0;
                            }
                        }
                        i13++;
                    }
                    P.W(0, i13, arrayList);
                    j jVar = (j) arrayList.get(0);
                    androidx.media3.common.b bVar3 = jVar.f41767d;
                    if (!bVar3.equals(qVar.f12145G)) {
                        qVar.f12173k.b(qVar.f12164b, bVar3, jVar.f41768e, jVar.f41769f, jVar.f41770g);
                    }
                    qVar.f12145G = bVar3;
                }
                if (arrayList.isEmpty() || ((j) arrayList.get(0)).g()) {
                    int C9 = qVar.f12181v[i11].C(bVar, fVar, i10, qVar.f12158T);
                    if (C9 == -5) {
                        androidx.media3.common.b bVar4 = (androidx.media3.common.b) bVar.f49153c;
                        bVar4.getClass();
                        if (i11 == qVar.f12140B) {
                            int R5 = I.R(qVar.f12181v[i11].B());
                            while (i12 < arrayList.size() && ((j) arrayList.get(i12)).f12080k != R5) {
                                i12++;
                            }
                            if (i12 < arrayList.size()) {
                                bVar2 = ((j) arrayList.get(i12)).f41767d;
                            } else {
                                bVar2 = qVar.f12144F;
                                bVar2.getClass();
                            }
                            bVar4 = bVar4.d(bVar2);
                        }
                        bVar.f49153c = bVar4;
                    }
                    return C9;
                }
            }
        }
        return -3;
    }
}
