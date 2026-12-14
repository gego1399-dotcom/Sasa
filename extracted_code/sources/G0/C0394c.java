package G0;

import A.P;
import A.s0;
import A0.AbstractC0069m;
import A0.AbstractC0073q;
import A0.C0067k;
import A0.C0076u;
import A0.T;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: G0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0394c extends E {

    /* renamed from: b, reason: collision with root package name */
    public float[] f5335b;

    /* renamed from: h, reason: collision with root package name */
    public C0067k f5341h;

    /* renamed from: i, reason: collision with root package name */
    public Function1 f5342i;

    /* renamed from: l, reason: collision with root package name */
    public float f5345l;
    public float m;
    public float n;

    /* renamed from: q, reason: collision with root package name */
    public float f5348q;

    /* renamed from: r, reason: collision with root package name */
    public float f5349r;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f5336c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f5337d = true;

    /* renamed from: e, reason: collision with root package name */
    public long f5338e = C0076u.f326h;

    /* renamed from: f, reason: collision with root package name */
    public List f5339f = J.f5315a;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5340g = true;

    /* renamed from: j, reason: collision with root package name */
    public final P f5343j = new P(8, this);

    /* renamed from: k, reason: collision with root package name */
    public String f5344k = "";

    /* renamed from: o, reason: collision with root package name */
    public float f5346o = 1.0f;

    /* renamed from: p, reason: collision with root package name */
    public float f5347p = 1.0f;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5350s = true;

    @Override // G0.E
    public final void a(C0.d dVar) {
        if (this.f5350s) {
            float[] fArr = this.f5335b;
            if (fArr == null) {
                fArr = A0.F.a();
                this.f5335b = fArr;
            } else {
                A0.F.d(fArr);
            }
            A0.F.f(fArr, this.f5348q + this.m, this.f5349r + this.n);
            float f6 = this.f5345l;
            if (fArr.length >= 16) {
                double d7 = f6 * 0.017453292519943295d;
                float sin = (float) Math.sin(d7);
                float cos = (float) Math.cos(d7);
                float f10 = fArr[0];
                float f11 = fArr[4];
                float f12 = (sin * f11) + (cos * f10);
                float f13 = -sin;
                float f14 = (f11 * cos) + (f10 * f13);
                float f15 = fArr[1];
                float f16 = fArr[5];
                float f17 = (sin * f16) + (cos * f15);
                float f18 = (f16 * cos) + (f15 * f13);
                float f19 = fArr[2];
                float f20 = fArr[6];
                float f21 = (sin * f20) + (cos * f19);
                float f22 = (f20 * cos) + (f19 * f13);
                float f23 = fArr[3];
                float f24 = fArr[7];
                fArr[0] = f12;
                fArr[1] = f17;
                fArr[2] = f21;
                fArr[3] = (sin * f24) + (cos * f23);
                fArr[4] = f14;
                fArr[5] = f18;
                fArr[6] = f22;
                fArr[7] = (cos * f24) + (f13 * f23);
            }
            float f25 = this.f5346o;
            float f26 = this.f5347p;
            if (fArr.length >= 16) {
                fArr[0] = fArr[0] * f25;
                fArr[1] = fArr[1] * f25;
                fArr[2] = fArr[2] * f25;
                fArr[3] = fArr[3] * f25;
                fArr[4] = fArr[4] * f26;
                fArr[5] = fArr[5] * f26;
                fArr[6] = fArr[6] * f26;
                fArr[7] = fArr[7] * f26;
                fArr[8] = fArr[8] * 1.0f;
                fArr[9] = fArr[9] * 1.0f;
                fArr[10] = fArr[10] * 1.0f;
                fArr[11] = fArr[11] * 1.0f;
            }
            A0.F.f(fArr, -this.m, -this.n);
            this.f5350s = false;
        }
        if (this.f5340g) {
            if (!this.f5339f.isEmpty()) {
                C0067k c0067k = this.f5341h;
                if (c0067k == null) {
                    c0067k = AbstractC0069m.a();
                    this.f5341h = c0067k;
                }
                D.b(this.f5339f, c0067k);
            }
            this.f5340g = false;
        }
        com.google.android.gms.auth.api.signin.internal.i j02 = dVar.j0();
        long G5 = j02.G();
        j02.v().k();
        try {
            com.google.android.gms.auth.api.signin.internal.i iVar = (com.google.android.gms.auth.api.signin.internal.i) ((s0) j02.f28677b).f200b;
            float[] fArr2 = this.f5335b;
            if (fArr2 != null) {
                iVar.v().m(fArr2);
            }
            C0067k c0067k2 = this.f5341h;
            if (!this.f5339f.isEmpty() && c0067k2 != null) {
                iVar.v().n(c0067k2);
            }
            ArrayList arrayList = this.f5336c;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((E) arrayList.get(i10)).a(dVar);
            }
        } finally {
            j02.v().i();
            j02.O(G5);
        }
    }

    @Override // G0.E
    public final Function1 b() {
        return this.f5342i;
    }

    @Override // G0.E
    public final void d(P p10) {
        this.f5342i = p10;
    }

    public final void e(int i10, E e10) {
        ArrayList arrayList = this.f5336c;
        if (i10 < arrayList.size()) {
            arrayList.set(i10, e10);
        } else {
            arrayList.add(e10);
        }
        g(e10);
        e10.d(this.f5343j);
        c();
    }

    public final void f(long j10) {
        if (this.f5337d && j10 != 16) {
            long j11 = this.f5338e;
            if (j11 == 16) {
                this.f5338e = j10;
                return;
            }
            List list = J.f5315a;
            if (C0076u.h(j11) == C0076u.h(j10) && C0076u.g(j11) == C0076u.g(j10) && C0076u.e(j11) == C0076u.e(j10)) {
                return;
            }
            this.f5337d = false;
            this.f5338e = C0076u.f326h;
        }
    }

    public final void g(E e10) {
        if (!(e10 instanceof C0400i)) {
            if (e10 instanceof C0394c) {
                C0394c c0394c = (C0394c) e10;
                if (c0394c.f5337d && this.f5337d) {
                    f(c0394c.f5338e);
                    return;
                } else {
                    this.f5337d = false;
                    this.f5338e = C0076u.f326h;
                    return;
                }
            }
            return;
        }
        C0400i c0400i = (C0400i) e10;
        AbstractC0073q abstractC0073q = c0400i.f5389b;
        if (this.f5337d && abstractC0073q != null) {
            if (abstractC0073q instanceof T) {
                f(((T) abstractC0073q).f279a);
            } else {
                this.f5337d = false;
                this.f5338e = C0076u.f326h;
            }
        }
        AbstractC0073q abstractC0073q2 = c0400i.f5394g;
        if (this.f5337d && abstractC0073q2 != null) {
            if (abstractC0073q2 instanceof T) {
                f(((T) abstractC0073q2).f279a);
            } else {
                this.f5337d = false;
                this.f5338e = C0076u.f326h;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("VGroup: ");
        sb2.append(this.f5344k);
        ArrayList arrayList = this.f5336c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            E e10 = (E) arrayList.get(i10);
            sb2.append("\t");
            sb2.append(e10.toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
