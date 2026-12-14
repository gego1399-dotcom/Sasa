package B0;

import A0.C0076u;
import A0.M;

/* loaded from: classes3.dex */
public final class f extends g {

    /* renamed from: e, reason: collision with root package name */
    public final q f1359e;

    /* renamed from: f, reason: collision with root package name */
    public final q f1360f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f1361g;

    public f(q qVar, q qVar2) {
        super(qVar2, qVar, qVar2, null);
        float[] g8;
        this.f1359e = qVar;
        this.f1360f = qVar2;
        float[] fArr = a.f1327b.f1328a;
        s sVar = qVar.f1386d;
        float[] fArr2 = qVar.f1391i;
        s sVar2 = qVar2.f1386d;
        float[] fArr3 = qVar2.f1392j;
        if (j.d(sVar, sVar2)) {
            g8 = j.g(fArr3, fArr2);
        } else {
            float[] a2 = sVar.a();
            float[] a10 = sVar2.a();
            s sVar3 = j.f1368b;
            g8 = j.g(j.d(sVar2, sVar3) ? fArr3 : j.f(j.g(j.c(fArr, a10, new float[]{0.964212f, 1.0f, 0.825188f}), qVar2.f1391i)), j.d(sVar, sVar3) ? fArr2 : j.g(j.c(fArr, a2, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.f1361g = g8;
    }

    @Override // B0.g
    public final long a(long j10) {
        float h6 = C0076u.h(j10);
        float g8 = C0076u.g(j10);
        float e10 = C0076u.e(j10);
        float d7 = C0076u.d(j10);
        m mVar = this.f1359e.f1396p;
        float b7 = (float) mVar.b(h6);
        float b8 = (float) mVar.b(g8);
        float b10 = (float) mVar.b(e10);
        float[] fArr = this.f1361g;
        float f6 = (fArr[6] * b10) + (fArr[3] * b8) + (fArr[0] * b7);
        float f10 = (fArr[7] * b10) + (fArr[4] * b8) + (fArr[1] * b7);
        float f11 = (fArr[8] * b10) + (fArr[5] * b8) + (fArr[2] * b7);
        q qVar = this.f1360f;
        float b11 = (float) qVar.m.b(f6);
        m mVar2 = qVar.m;
        return M.b(b11, (float) mVar2.b(f10), (float) mVar2.b(f11), d7, qVar);
    }
}
