package c3;

import C2.C0213f;
import F2.InterfaceC0375h;
import android.net.Uri;
import fe.C3304a;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import x3.C5182b;

/* loaded from: classes.dex */
public final class T implements g3.l {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f23307a;

    /* renamed from: b, reason: collision with root package name */
    public final F2.D f23308b;

    /* renamed from: c, reason: collision with root package name */
    public final Bd.o f23309c;

    /* renamed from: d, reason: collision with root package name */
    public final W f23310d;

    /* renamed from: e, reason: collision with root package name */
    public final C0213f f23311e;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f23313g;

    /* renamed from: i, reason: collision with root package name */
    public long f23315i;

    /* renamed from: j, reason: collision with root package name */
    public F2.l f23316j;

    /* renamed from: k, reason: collision with root package name */
    public k3.F f23317k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f23318l;
    public final /* synthetic */ W m;

    /* renamed from: f, reason: collision with root package name */
    public final C3304a f23312f = new C3304a();

    /* renamed from: h, reason: collision with root package name */
    public boolean f23314h = true;

    public T(W w6, Uri uri, InterfaceC0375h interfaceC0375h, Bd.o oVar, W w10, C0213f c0213f) {
        this.m = w6;
        this.f23307a = uri;
        this.f23308b = new F2.D(interfaceC0375h);
        this.f23309c = oVar;
        this.f23310d = w10;
        this.f23311e = c0213f;
        C1575t.f23512b.getAndIncrement();
        this.f23316j = a(0L, null);
    }

    public final F2.l a(long j10, String str) {
        Map map = W.f23323R;
        if (str != null && !str.startsWith("W/")) {
            Ll.g a2 = hd.N.a();
            a2.h(map.entrySet());
            a2.g("If-Range", str);
            map = a2.d(false);
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.m.f23350i;
        Uri uri = this.f23307a;
        P4.y.s(uri, "The uri must be set.");
        return new F2.l(uri, 0L, 1, null, map, j10, -1L, str2, 6);
    }

    @Override // g3.l
    public final void b() {
        InterfaceC0375h interfaceC0375h;
        k3.n nVar;
        int i10;
        int i11 = 0;
        String str = null;
        while (i11 == 0 && !this.f23313g) {
            try {
                long j10 = this.f23312f.f44676a;
                F2.l a2 = a(j10, str);
                this.f23316j = a2;
                long d7 = this.f23308b.d(a2);
                if (this.f23313g) {
                    if (i11 != 1 && this.f23309c.G() != -1) {
                        this.f23312f.f44676a = this.f23309c.G();
                    }
                    Rj.J.h(this.f23308b);
                    return;
                }
                List list = (List) this.f23308b.f4791a.n().get("ETag");
                str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                if (d7 != -1) {
                    d7 += j10;
                    W w6 = this.m;
                    w6.f23357r.post(new O(w6, 0));
                }
                long j11 = d7;
                this.m.f23359t = C5182b.d(this.f23308b.f4791a.n());
                F2.D d8 = this.f23308b;
                C5182b c5182b = this.m.f23359t;
                if (c5182b == null || (i10 = c5182b.f57389f) == -1) {
                    interfaceC0375h = d8;
                } else {
                    interfaceC0375h = new C1574s(d8, i10, this);
                    k3.F D10 = this.m.D(new V(0, true));
                    this.f23317k = D10;
                    D10.b(W.f23324S);
                }
                this.f23309c.L(interfaceC0375h, this.f23307a, this.f23308b.f4791a.n(), j10, j11, this.f23310d);
                if (this.m.f23359t != null && (nVar = (k3.n) this.f23309c.f1974c) != null && (nVar instanceof D3.e)) {
                    ((D3.e) nVar).f3264s = true;
                }
                if (this.f23314h) {
                    Bd.o oVar = this.f23309c;
                    long j12 = this.f23315i;
                    k3.n nVar2 = (k3.n) oVar.f1974c;
                    nVar2.getClass();
                    nVar2.a(j10, j12);
                    this.f23314h = false;
                }
                while (i11 == 0 && !this.f23313g) {
                    try {
                        this.f23311e.a();
                        Bd.o oVar2 = this.f23309c;
                        C3304a c3304a = this.f23312f;
                        k3.n nVar3 = (k3.n) oVar2.f1974c;
                        nVar3.getClass();
                        k3.k kVar = (k3.k) oVar2.f1975d;
                        kVar.getClass();
                        i11 = nVar3.d(kVar, c3304a);
                        long G5 = this.f23309c.G();
                        if (G5 > this.m.f23351j + j10) {
                            C0213f c0213f = this.f23311e;
                            synchronized (c0213f) {
                                c0213f.f2336b = false;
                            }
                            W w10 = this.m;
                            w10.f23357r.post(w10.f23356q);
                            j10 = G5;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i11 == 1) {
                    i11 = 0;
                } else if (this.f23309c.G() != -1) {
                    this.f23312f.f44676a = this.f23309c.G();
                }
                Rj.J.h(this.f23308b);
            } catch (Throwable th2) {
                if (i11 != 1 && this.f23309c.G() != -1) {
                    this.f23312f.f44676a = this.f23309c.G();
                }
                Rj.J.h(this.f23308b);
                throw th2;
            }
        }
    }

    @Override // g3.l
    public final void k() {
        this.f23313g = true;
    }
}
