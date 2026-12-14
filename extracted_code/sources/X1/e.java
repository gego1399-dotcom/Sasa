package x1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import de.C2959j;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: o, reason: collision with root package name */
    public static int f57332o = 1000;

    /* renamed from: p, reason: collision with root package name */
    public static boolean f57333p = true;

    /* renamed from: b, reason: collision with root package name */
    public final g f57335b;

    /* renamed from: e, reason: collision with root package name */
    public c[] f57338e;

    /* renamed from: k, reason: collision with root package name */
    public final C2959j f57344k;
    public c n;

    /* renamed from: a, reason: collision with root package name */
    public int f57334a = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f57336c = 32;

    /* renamed from: d, reason: collision with root package name */
    public int f57337d = 32;

    /* renamed from: f, reason: collision with root package name */
    public boolean f57339f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean[] f57340g = new boolean[32];

    /* renamed from: h, reason: collision with root package name */
    public int f57341h = 1;

    /* renamed from: i, reason: collision with root package name */
    public int f57342i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f57343j = 32;

    /* renamed from: l, reason: collision with root package name */
    public h[] f57345l = new h[f57332o];
    public int m = 0;

    public e() {
        this.f57338e = null;
        this.f57338e = new c[32];
        q();
        C2959j c2959j = new C2959j(20);
        c2959j.f42403b = new Q1.e();
        c2959j.f42406e = new Q1.e();
        c2959j.f42404c = new Q1.e();
        c2959j.f42405d = new h[32];
        this.f57344k = c2959j;
        g gVar = new g(c2959j);
        gVar.f57348f = new h[128];
        gVar.f57349g = new h[128];
        gVar.f57350h = 0;
        gVar.f57351i = new f(gVar);
        this.f57335b = gVar;
        if (f57333p) {
            this.n = new d(c2959j);
        } else {
            this.n = new c(c2959j);
        }
    }

    public static int m(Object obj) {
        h hVar = ((y1.c) obj).f58058g;
        if (hVar != null) {
            return (int) (hVar.f57356e + 0.5f);
        }
        return 0;
    }

    public final h a(int i10) {
        h hVar = (h) ((Q1.e) this.f57344k.f42404c).b();
        if (hVar == null) {
            hVar = new h(i10);
            hVar.f57363l = i10;
        } else {
            hVar.c();
            hVar.f57363l = i10;
        }
        int i11 = this.m;
        int i12 = f57332o;
        if (i11 >= i12) {
            int i13 = i12 * 2;
            f57332o = i13;
            this.f57345l = (h[]) Arrays.copyOf(this.f57345l, i13);
        }
        h[] hVarArr = this.f57345l;
        int i14 = this.m;
        this.m = i14 + 1;
        hVarArr[i14] = hVar;
        return hVar;
    }

    public final void b(h hVar, h hVar2, int i10, float f6, h hVar3, h hVar4, int i11, int i12) {
        c k10 = k();
        if (hVar2 == hVar3) {
            k10.f57330d.i(hVar, 1.0f);
            k10.f57330d.i(hVar4, 1.0f);
            k10.f57330d.i(hVar2, -2.0f);
        } else if (f6 == 0.5f) {
            k10.f57330d.i(hVar, 1.0f);
            k10.f57330d.i(hVar2, -1.0f);
            k10.f57330d.i(hVar3, -1.0f);
            k10.f57330d.i(hVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                k10.f57328b = (-i10) + i11;
            }
        } else if (f6 <= BitmapDescriptorFactory.HUE_RED) {
            k10.f57330d.i(hVar, -1.0f);
            k10.f57330d.i(hVar2, 1.0f);
            k10.f57328b = i10;
        } else if (f6 >= 1.0f) {
            k10.f57330d.i(hVar4, -1.0f);
            k10.f57330d.i(hVar3, 1.0f);
            k10.f57328b = -i11;
        } else {
            float f10 = 1.0f - f6;
            k10.f57330d.i(hVar, f10 * 1.0f);
            k10.f57330d.i(hVar2, f10 * (-1.0f));
            k10.f57330d.i(hVar3, (-1.0f) * f6);
            k10.f57330d.i(hVar4, 1.0f * f6);
            if (i10 > 0 || i11 > 0) {
                k10.f57328b = (i11 * f6) + ((-i10) * f10);
            }
        }
        if (i12 != 8) {
            k10.a(this, i12);
        }
        c(k10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00bc, code lost:
    
        if (r4.f57362k <= 1) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00bf, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c9, code lost:
    
        if (r4.f57362k <= 1) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00de, code lost:
    
        if (r4.f57362k <= 1) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00e1, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00eb, code lost:
    
        if (r4.f57362k <= 1) goto L79;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(x1.c r18) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.e.c(x1.c):void");
    }

    public final void d(h hVar, int i10) {
        int i11 = hVar.f57354c;
        if (i11 == -1) {
            hVar.f57356e = i10;
            hVar.f57357f = true;
            int i12 = hVar.f57361j;
            for (int i13 = 0; i13 < i12; i13++) {
                hVar.f57360i[i13].g(hVar, false);
            }
            hVar.f57361j = 0;
            return;
        }
        if (i11 == -1) {
            c k10 = k();
            k10.f57327a = hVar;
            float f6 = i10;
            hVar.f57356e = f6;
            k10.f57328b = f6;
            k10.f57331e = true;
            c(k10);
            return;
        }
        c cVar = this.f57338e[i11];
        if (cVar.f57331e) {
            cVar.f57328b = i10;
            return;
        }
        if (cVar.f57330d.e() == 0) {
            cVar.f57331e = true;
            cVar.f57328b = i10;
            return;
        }
        c k11 = k();
        if (i10 < 0) {
            k11.f57328b = i10 * (-1);
            k11.f57330d.i(hVar, 1.0f);
        } else {
            k11.f57328b = i10;
            k11.f57330d.i(hVar, -1.0f);
        }
        c(k11);
    }

    public final void e(h hVar, h hVar2, int i10, int i11) {
        boolean z5 = false;
        if (i11 == 8 && hVar2.f57357f && hVar.f57354c == -1) {
            hVar.f57356e = hVar2.f57356e + i10;
            hVar.f57357f = true;
            int i12 = hVar.f57361j;
            for (int i13 = 0; i13 < i12; i13++) {
                hVar.f57360i[i13].g(hVar, false);
            }
            hVar.f57361j = 0;
            return;
        }
        c k10 = k();
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z5 = true;
            }
            k10.f57328b = i10;
        }
        if (z5) {
            k10.f57330d.i(hVar, 1.0f);
            k10.f57330d.i(hVar2, -1.0f);
        } else {
            k10.f57330d.i(hVar, -1.0f);
            k10.f57330d.i(hVar2, 1.0f);
        }
        if (i11 != 8) {
            k10.a(this, i11);
        }
        c(k10);
    }

    public final void f(h hVar, h hVar2, int i10, int i11) {
        c k10 = k();
        h l10 = l();
        l10.f57355d = 0;
        k10.b(hVar, hVar2, l10, i10);
        if (i11 != 8) {
            k10.f57330d.i(i(i11), (int) (k10.f57330d.d(l10) * (-1.0f)));
        }
        c(k10);
    }

    public final void g(h hVar, h hVar2, int i10, int i11) {
        c k10 = k();
        h l10 = l();
        l10.f57355d = 0;
        k10.c(hVar, hVar2, l10, i10);
        if (i11 != 8) {
            k10.f57330d.i(i(i11), (int) (k10.f57330d.d(l10) * (-1.0f)));
        }
        c(k10);
    }

    public final void h(c cVar) {
        boolean z5 = f57333p;
        C2959j c2959j = this.f57344k;
        if (z5) {
            c cVar2 = this.f57338e[this.f57342i];
            if (cVar2 != null) {
                ((Q1.e) c2959j.f42403b).c(cVar2);
            }
        } else {
            c cVar3 = this.f57338e[this.f57342i];
            if (cVar3 != null) {
                ((Q1.e) c2959j.f42406e).c(cVar3);
            }
        }
        c[] cVarArr = this.f57338e;
        int i10 = this.f57342i;
        cVarArr[i10] = cVar;
        h hVar = cVar.f57327a;
        hVar.f57354c = i10;
        this.f57342i = i10 + 1;
        hVar.d(cVar);
    }

    public final h i(int i10) {
        if (this.f57341h + 1 >= this.f57337d) {
            n();
        }
        h a2 = a(4);
        float[] fArr = a2.f57359h;
        int i11 = this.f57334a + 1;
        this.f57334a = i11;
        this.f57341h++;
        a2.f57353b = i11;
        a2.f57355d = i10;
        ((h[]) this.f57344k.f42405d)[i11] = a2;
        g gVar = this.f57335b;
        gVar.f57351i.f57346a = a2;
        Arrays.fill(fArr, BitmapDescriptorFactory.HUE_RED);
        fArr[a2.f57355d] = 1.0f;
        gVar.i(a2);
        return a2;
    }

    public final h j(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f57341h + 1 >= this.f57337d) {
            n();
        }
        if (!(obj instanceof y1.c)) {
            return null;
        }
        y1.c cVar = (y1.c) obj;
        h hVar = cVar.f58058g;
        if (hVar == null) {
            cVar.i();
            hVar = cVar.f58058g;
        }
        int i10 = hVar.f57353b;
        C2959j c2959j = this.f57344k;
        if (i10 != -1 && i10 <= this.f57334a && ((h[]) c2959j.f42405d)[i10] != null) {
            return hVar;
        }
        if (i10 != -1) {
            hVar.c();
        }
        int i11 = this.f57334a + 1;
        this.f57334a = i11;
        this.f57341h++;
        hVar.f57353b = i11;
        hVar.f57363l = 1;
        ((h[]) c2959j.f42405d)[i11] = hVar;
        return hVar;
    }

    public final c k() {
        boolean z5 = f57333p;
        C2959j c2959j = this.f57344k;
        if (z5) {
            c cVar = (c) ((Q1.e) c2959j.f42403b).b();
            if (cVar == null) {
                return new d(c2959j);
            }
            cVar.f57327a = null;
            cVar.f57330d.clear();
            cVar.f57328b = BitmapDescriptorFactory.HUE_RED;
            cVar.f57331e = false;
            return cVar;
        }
        c cVar2 = (c) ((Q1.e) c2959j.f42406e).b();
        if (cVar2 == null) {
            return new c(c2959j);
        }
        cVar2.f57327a = null;
        cVar2.f57330d.clear();
        cVar2.f57328b = BitmapDescriptorFactory.HUE_RED;
        cVar2.f57331e = false;
        return cVar2;
    }

    public final h l() {
        if (this.f57341h + 1 >= this.f57337d) {
            n();
        }
        h a2 = a(3);
        int i10 = this.f57334a + 1;
        this.f57334a = i10;
        this.f57341h++;
        a2.f57353b = i10;
        ((h[]) this.f57344k.f42405d)[i10] = a2;
        return a2;
    }

    public final void n() {
        int i10 = this.f57336c * 2;
        this.f57336c = i10;
        this.f57338e = (c[]) Arrays.copyOf(this.f57338e, i10);
        C2959j c2959j = this.f57344k;
        c2959j.f42405d = (h[]) Arrays.copyOf((h[]) c2959j.f42405d, this.f57336c);
        int i11 = this.f57336c;
        this.f57340g = new boolean[i11];
        this.f57337d = i11;
        this.f57343j = i11;
    }

    public final void o(g gVar) {
        C2959j c2959j;
        int i10 = 0;
        while (true) {
            if (i10 >= this.f57342i) {
                break;
            }
            c cVar = this.f57338e[i10];
            int i11 = 1;
            if (cVar.f57327a.f57363l != 1) {
                float f6 = cVar.f57328b;
                float f10 = BitmapDescriptorFactory.HUE_RED;
                if (f6 < BitmapDescriptorFactory.HUE_RED) {
                    boolean z5 = false;
                    int i12 = 0;
                    while (!z5) {
                        i12 += i11;
                        float f11 = Float.MAX_VALUE;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        int i16 = 0;
                        while (true) {
                            int i17 = this.f57342i;
                            c2959j = this.f57344k;
                            if (i15 >= i17) {
                                break;
                            }
                            c cVar2 = this.f57338e[i15];
                            if (cVar2.f57327a.f57363l != i11 && !cVar2.f57331e && cVar2.f57328b < f10) {
                                int i18 = i11;
                                while (i18 < this.f57341h) {
                                    h hVar = ((h[]) c2959j.f42405d)[i18];
                                    float d7 = cVar2.f57330d.d(hVar);
                                    if (d7 > f10) {
                                        for (int i19 = 0; i19 < 9; i19++) {
                                            float f12 = hVar.f57358g[i19] / d7;
                                            if ((f12 < f11 && i19 == i16) || i19 > i16) {
                                                i16 = i19;
                                                f11 = f12;
                                                i13 = i15;
                                                i14 = i18;
                                            }
                                        }
                                    }
                                    i18++;
                                    f10 = BitmapDescriptorFactory.HUE_RED;
                                }
                            }
                            i15++;
                            f10 = BitmapDescriptorFactory.HUE_RED;
                            i11 = 1;
                        }
                        if (i13 != -1) {
                            c cVar3 = this.f57338e[i13];
                            cVar3.f57327a.f57354c = -1;
                            cVar3.f(((h[]) c2959j.f42405d)[i14]);
                            h hVar2 = cVar3.f57327a;
                            hVar2.f57354c = i13;
                            hVar2.d(cVar3);
                        } else {
                            z5 = true;
                        }
                        if (i12 > this.f57341h / 2) {
                            z5 = true;
                        }
                        f10 = BitmapDescriptorFactory.HUE_RED;
                        i11 = 1;
                    }
                }
            }
            i10++;
        }
        p(gVar);
        for (int i20 = 0; i20 < this.f57342i; i20++) {
            c cVar4 = this.f57338e[i20];
            cVar4.f57327a.f57356e = cVar4.f57328b;
        }
    }

    public final void p(c cVar) {
        for (int i10 = 0; i10 < this.f57341h; i10++) {
            this.f57340g[i10] = false;
        }
        boolean z5 = false;
        int i11 = 0;
        while (!z5) {
            i11++;
            if (i11 >= this.f57341h * 2) {
                return;
            }
            h hVar = cVar.f57327a;
            if (hVar != null) {
                this.f57340g[hVar.f57353b] = true;
            }
            h d7 = cVar.d(this.f57340g);
            if (d7 != null) {
                boolean[] zArr = this.f57340g;
                int i12 = d7.f57353b;
                if (zArr[i12]) {
                    return;
                } else {
                    zArr[i12] = true;
                }
            }
            if (d7 != null) {
                float f6 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f57342i; i14++) {
                    c cVar2 = this.f57338e[i14];
                    if (cVar2.f57327a.f57363l != 1 && !cVar2.f57331e && cVar2.f57330d.a(d7)) {
                        float d8 = cVar2.f57330d.d(d7);
                        if (d8 < BitmapDescriptorFactory.HUE_RED) {
                            float f10 = (-cVar2.f57328b) / d8;
                            if (f10 < f6) {
                                i13 = i14;
                                f6 = f10;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    c cVar3 = this.f57338e[i13];
                    cVar3.f57327a.f57354c = -1;
                    cVar3.f(d7);
                    h hVar2 = cVar3.f57327a;
                    hVar2.f57354c = i13;
                    hVar2.d(cVar3);
                }
            } else {
                z5 = true;
            }
        }
    }

    public final void q() {
        boolean z5 = f57333p;
        C2959j c2959j = this.f57344k;
        int i10 = 0;
        if (z5) {
            while (true) {
                c[] cVarArr = this.f57338e;
                if (i10 >= cVarArr.length) {
                    return;
                }
                c cVar = cVarArr[i10];
                if (cVar != null) {
                    ((Q1.e) c2959j.f42403b).c(cVar);
                }
                this.f57338e[i10] = null;
                i10++;
            }
        } else {
            while (true) {
                c[] cVarArr2 = this.f57338e;
                if (i10 >= cVarArr2.length) {
                    return;
                }
                c cVar2 = cVarArr2[i10];
                if (cVar2 != null) {
                    ((Q1.e) c2959j.f42406e).c(cVar2);
                }
                this.f57338e[i10] = null;
                i10++;
            }
        }
    }

    public final void r() {
        C2959j c2959j;
        int i10 = 0;
        while (true) {
            c2959j = this.f57344k;
            h[] hVarArr = (h[]) c2959j.f42405d;
            if (i10 >= hVarArr.length) {
                break;
            }
            h hVar = hVarArr[i10];
            if (hVar != null) {
                hVar.c();
            }
            i10++;
        }
        Q1.e eVar = (Q1.e) c2959j.f42404c;
        h[] hVarArr2 = this.f57345l;
        int i11 = this.m;
        eVar.getClass();
        if (i11 > hVarArr2.length) {
            i11 = hVarArr2.length;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            h hVar2 = hVarArr2[i12];
            int i13 = eVar.f12707c;
            Object[] objArr = eVar.f12706b;
            if (i13 < objArr.length) {
                objArr[i13] = hVar2;
                eVar.f12707c = i13 + 1;
            }
        }
        this.m = 0;
        Arrays.fill((h[]) c2959j.f42405d, (Object) null);
        this.f57334a = 0;
        g gVar = this.f57335b;
        gVar.f57350h = 0;
        gVar.f57328b = BitmapDescriptorFactory.HUE_RED;
        this.f57341h = 1;
        for (int i14 = 0; i14 < this.f57342i; i14++) {
            this.f57338e[i14].getClass();
        }
        q();
        this.f57342i = 0;
        if (f57333p) {
            this.n = new d(c2959j);
        } else {
            this.n = new c(c2959j);
        }
    }
}
