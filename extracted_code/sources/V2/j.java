package V2;

import C2.P;
import I2.AbstractC0483a;
import K2.RunnableC0556v;
import L6.E;
import android.os.Handler;
import android.util.SparseIntArray;
import c3.AbstractC1557a;
import c3.C1550C;
import c3.Z;
import c3.n0;
import com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource$createHlsDownloadRequest$2$2;
import f3.C3268i;
import f3.C3269j;
import java.lang.reflect.Array;
import java.util.List;
import z2.C5395v;
import z2.C5398y;
import z2.W;

/* loaded from: classes3.dex */
public final class j {
    public static final /* synthetic */ int n = 0;

    /* renamed from: a, reason: collision with root package name */
    public final C5395v f16471a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16472b;

    /* renamed from: c, reason: collision with root package name */
    public final f3.q f16473c;

    /* renamed from: d, reason: collision with root package name */
    public final P2.u f16474d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseIntArray f16475e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f16476f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f16477g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f16478h;

    /* renamed from: i, reason: collision with root package name */
    public VideoAssetDataSource$createHlsDownloadRequest$2$2 f16479i;

    /* renamed from: j, reason: collision with root package name */
    public i f16480j;

    /* renamed from: k, reason: collision with root package name */
    public n0[] f16481k;

    /* renamed from: l, reason: collision with root package name */
    public f3.u[] f16482l;
    public List[][] m;

    static {
        C3269j c3269j = C3269j.f44473G;
        c3269j.getClass();
        C3268i c3268i = new C3268i(c3269j);
        c3268i.u = true;
        c3268i.f44465B = false;
        new C3269j(c3268i);
    }

    public j(C5398y c5398y, AbstractC1557a abstractC1557a, W w6, P2.u uVar) {
        C5395v c5395v = c5398y.f58972b;
        c5395v.getClass();
        this.f16471a = c5395v;
        this.f16472b = abstractC1557a == null ? 0 : abstractC1557a instanceof Z ? 1 : 2;
        f3.q qVar = new f3.q(w6, new E(29), null);
        this.f16473c = qVar;
        this.f16474d = uVar;
        this.f16475e = new SparseIntArray();
        Sd.a aVar = new Sd.a(6);
        f fVar = new f(0);
        P4.y.x(qVar.f44533a == null);
        qVar.f44533a = aVar;
        qVar.f44534b = fVar;
        this.f16476f = P.r(null);
    }

    public static void a(j jVar) {
        P2.u uVar = jVar.f16474d;
        f3.q qVar = jVar.f16473c;
        jVar.f16480j.getClass();
        jVar.f16480j.f16469j.getClass();
        jVar.f16480j.f16467h.getClass();
        int i10 = jVar.f16472b;
        boolean z5 = false;
        if (i10 == 2) {
            int length = jVar.f16480j.f16469j.length;
            Object obj = uVar.f12196b;
            jVar.m = (List[][]) Array.newInstance((Class<?>) List.class, length, 0);
            for (int i11 = 0; i11 < length; i11++) {
            }
            jVar.f16481k = new n0[length];
            jVar.f16482l = new f3.u[length];
            for (int i12 = 0; i12 < length; i12++) {
                jVar.f16481k[i12] = jVar.f16480j.f16469j[i12].r();
                SparseIntArray sparseIntArray = jVar.f16475e;
                f3.x b7 = qVar.b((AbstractC0483a[]) uVar.f12196b, jVar.f16481k[i12], new C1550C(jVar.f16480j.f16467h.l(i12)), jVar.f16480j.f16467h);
                for (int i13 = 0; i13 < b7.f44535a; i13++) {
                    f3.t tVar = b7.f44537c[i13];
                    if (tVar != null) {
                        List list = jVar.m[i12][i13];
                        int i14 = 0;
                        while (true) {
                            if (i14 >= list.size()) {
                                list.add(tVar);
                                break;
                            }
                            f3.t tVar2 = (f3.t) list.get(i14);
                            if (tVar2.n().equals(tVar.n())) {
                                sparseIntArray.clear();
                                for (int i15 = 0; i15 < tVar2.length(); i15++) {
                                    sparseIntArray.put(tVar2.f(i15), 0);
                                }
                                for (int i16 = 0; i16 < tVar.length(); i16++) {
                                    sparseIntArray.put(tVar.f(i16), 0);
                                }
                                int[] iArr = new int[sparseIntArray.size()];
                                for (int i17 = 0; i17 < sparseIntArray.size(); i17++) {
                                    iArr[i17] = sparseIntArray.keyAt(i17);
                                }
                                list.set(i14, new e(0, tVar2.n(), iArr));
                            } else {
                                i14++;
                            }
                        }
                    }
                }
                f3.u uVar2 = (f3.u) b7.f44539e;
                f3.u[] uVarArr = jVar.f16482l;
                uVar2.getClass();
                uVarArr[i12] = uVar2;
            }
            jVar.f16477g = true;
            jVar.f16478h = true;
            z5 = true;
        } else {
            P4.y.x(i10 == 1);
            jVar.f16480j.f16468i.getClass();
            jVar.f16477g = true;
        }
        Handler handler = jVar.f16476f;
        handler.getClass();
        handler.post(new RunnableC0556v(z5, 1, jVar));
    }

    public final void b() {
        i iVar = this.f16480j;
        if (iVar != null && !iVar.f16470k) {
            iVar.f16470k = true;
            iVar.f16466g.sendEmptyMessage(4);
        }
        this.f16473c.a();
        this.f16474d.getClass();
    }
}
