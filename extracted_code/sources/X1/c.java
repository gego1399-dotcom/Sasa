package x1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import de.C2959j;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: d, reason: collision with root package name */
    public b f57330d;

    /* renamed from: a, reason: collision with root package name */
    public h f57327a = null;

    /* renamed from: b, reason: collision with root package name */
    public float f57328b = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f57329c = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f57331e = false;

    public c(C2959j c2959j) {
        this.f57330d = new C5179a(this, c2959j);
    }

    public final void a(e eVar, int i10) {
        this.f57330d.i(eVar.i(i10), 1.0f);
        this.f57330d.i(eVar.i(i10), -1.0f);
    }

    public final void b(h hVar, h hVar2, h hVar3, int i10) {
        boolean z5 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z5 = true;
            }
            this.f57328b = i10;
        }
        if (z5) {
            this.f57330d.i(hVar, 1.0f);
            this.f57330d.i(hVar2, -1.0f);
            this.f57330d.i(hVar3, -1.0f);
        } else {
            this.f57330d.i(hVar, -1.0f);
            this.f57330d.i(hVar2, 1.0f);
            this.f57330d.i(hVar3, 1.0f);
        }
    }

    public final void c(h hVar, h hVar2, h hVar3, int i10) {
        boolean z5 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z5 = true;
            }
            this.f57328b = i10;
        }
        if (z5) {
            this.f57330d.i(hVar, 1.0f);
            this.f57330d.i(hVar2, -1.0f);
            this.f57330d.i(hVar3, 1.0f);
        } else {
            this.f57330d.i(hVar, -1.0f);
            this.f57330d.i(hVar2, 1.0f);
            this.f57330d.i(hVar3, -1.0f);
        }
    }

    public h d(boolean[] zArr) {
        return e(zArr, null);
    }

    public final h e(boolean[] zArr, h hVar) {
        int i10;
        int e10 = this.f57330d.e();
        h hVar2 = null;
        float f6 = 0.0f;
        for (int i11 = 0; i11 < e10; i11++) {
            float g8 = this.f57330d.g(i11);
            if (g8 < BitmapDescriptorFactory.HUE_RED) {
                h b7 = this.f57330d.b(i11);
                if ((zArr == null || !zArr[b7.f57353b]) && b7 != hVar && (((i10 = b7.f57363l) == 3 || i10 == 4) && g8 < f6)) {
                    f6 = g8;
                    hVar2 = b7;
                }
            }
        }
        return hVar2;
    }

    public final void f(h hVar) {
        h hVar2 = this.f57327a;
        if (hVar2 != null) {
            this.f57330d.i(hVar2, -1.0f);
            this.f57327a = null;
        }
        float j10 = this.f57330d.j(hVar, true) * (-1.0f);
        this.f57327a = hVar;
        if (j10 == 1.0f) {
            return;
        }
        this.f57328b /= j10;
        this.f57330d.k(j10);
    }

    public final void g(h hVar, boolean z5) {
        if (hVar.f57357f) {
            float d7 = this.f57330d.d(hVar);
            this.f57328b = (hVar.f57356e * d7) + this.f57328b;
            this.f57330d.j(hVar, z5);
            if (z5) {
                hVar.b(this);
            }
        }
    }

    public void h(c cVar, boolean z5) {
        float f6 = this.f57330d.f(cVar, z5);
        this.f57328b = (cVar.f57328b * f6) + this.f57328b;
        if (z5) {
            cVar.f57327a.b(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            x1.h r0 = r10.f57327a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            x1.h r1 = r10.f57327a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = j0.f.h(r0, r1)
            float r1 = r10.f57328b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L35
            java.lang.StringBuilder r0 = j0.f.m(r0)
            float r1 = r10.f57328b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r4
            goto L36
        L35:
            r1 = r3
        L36:
            x1.b r5 = r10.f57330d
            int r5 = r5.e()
        L3c:
            if (r3 >= r5) goto L9c
            x1.b r6 = r10.f57330d
            x1.h r6 = r6.b(r3)
            if (r6 != 0) goto L47
            goto L99
        L47:
            x1.b r7 = r10.f57330d
            float r7 = r7.g(r3)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L52
            goto L99
        L52:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L66
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L76
            java.lang.String r1 = "- "
            java.lang.String r0 = j0.f.h(r0, r1)
        L64:
            float r7 = r7 * r9
            goto L76
        L66:
            if (r8 <= 0) goto L6f
            java.lang.String r1 = " + "
            java.lang.String r0 = j0.f.h(r0, r1)
            goto L76
        L6f:
            java.lang.String r1 = " - "
            java.lang.String r0 = j0.f.h(r0, r1)
            goto L64
        L76:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L81
            java.lang.String r0 = j0.f.h(r0, r6)
            goto L98
        L81:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L98:
            r1 = r4
        L99:
            int r3 = r3 + 1
            goto L3c
        L9c:
            if (r1 != 0) goto La4
            java.lang.String r1 = "0.0"
            java.lang.String r0 = j0.f.h(r0, r1)
        La4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.c.toString():java.lang.String");
    }
}
