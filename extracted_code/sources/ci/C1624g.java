package ci;

import a.AbstractC1046a;
import android.content.Context;
import dc.C2914i0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;

/* renamed from: ci.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1624g implements jc.a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f23906a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f23907b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final C1658z f23908c;

    /* renamed from: d, reason: collision with root package name */
    public Ze.b f23909d;

    /* renamed from: e, reason: collision with root package name */
    public C2914i0 f23910e;

    /* renamed from: f, reason: collision with root package name */
    public final A0 f23911f;

    /* renamed from: g, reason: collision with root package name */
    public C1632k f23912g;

    /* renamed from: h, reason: collision with root package name */
    public C1632k f23913h;

    /* renamed from: i, reason: collision with root package name */
    public C1632k f23914i;

    public C1624g(C1658z c1658z, Context context, A0 a02) {
        this.f23906a = context;
        this.f23908c = c1658z;
        this.f23911f = a02;
    }

    public static void c(We.c cVar, C1624g c1624g, C1632k c1632k, C1632k c1632k2) {
        cVar.f18017l = c1624g;
        cVar.f18010e.b(c1624g);
        cVar.f18015j = c1632k;
        cVar.f18010e.f(c1632k);
        cVar.f18016k = c1632k2;
        cVar.f18010e.c(c1632k2);
    }

    public final void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((C1629i0) it.next()).f23931a;
            C2914i0 c2914i0 = this.f23910e;
            Ze.b bVar = this.f23909d;
            Context context = this.f23906a;
            We.c cVar = new We.c(context, c2914i0, bVar);
            Ye.a c1622f = this.f23911f.ordinal() != 1 ? new C1622f(context, this.f23910e, cVar, this) : new C1620e(context, this.f23910e, cVar, this);
            cVar.f18010e.b(null);
            cVar.f18010e.f(null);
            cVar.f18008c.a();
            cVar.f18007b.a();
            cVar.f18010e.d();
            cVar.f18010e = c1622f;
            c1622f.a();
            cVar.f18010e.b(cVar.f18017l);
            cVar.f18010e.getClass();
            cVar.f18010e.getClass();
            cVar.f18010e.f(cVar.f18015j);
            cVar.f18010e.c(cVar.f18016k);
            cVar.f18010e.getClass();
            cVar.a();
            c(cVar, this, this.f23912g, this.f23913h);
            this.f23907b.put(str, cVar);
        }
    }

    public final void b(String str, List list) {
        We.c cVar = (We.c) this.f23907b.get(str);
        if (cVar != null) {
            Xe.d dVar = cVar.f18009d;
            ((ReentrantReadWriteLock) dVar.f1059a).writeLock().lock();
            try {
                dVar.f18325b.b3(list);
                dVar.J2();
                cVar.a();
            } catch (Throwable th2) {
                dVar.J2();
                throw th2;
            }
        }
    }

    public final void d() {
        Iterator it = this.f23907b.entrySet().iterator();
        while (it.hasNext()) {
            c((We.c) ((Map.Entry) it.next()).getValue(), this, this.f23912g, this.f23913h);
        }
    }

    public final void e(We.a aVar) {
        if (aVar.getSize() > 0) {
            C1627h0 d7 = AbstractC1626h.d(((C1611G[]) aVar.b().toArray(new C1611G[0]))[0].f23781c, aVar);
            W4.p pVar = new W4.p(24);
            C1658z c1658z = this.f23908c;
            c1658z.getClass();
            String str = c1658z.f24096b;
            String p10 = Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onClusterTap", str.length() > 0 ? ".".concat(str) : "");
            Sh.f fVar = c1658z.f24095a;
            Lazy lazy = C1658z.f24094c;
            new Em.X(fVar, p10, AbstractC1046a.D(), null, 3).p(kotlin.collections.o.h(d7), new bh.l(pVar, p10, 7));
        }
    }

    public final void f(String str, List list) {
        We.c cVar = (We.c) this.f23907b.get(str);
        if (cVar != null) {
            Xe.d dVar = cVar.f18009d;
            ((ReentrantReadWriteLock) dVar.f1059a).writeLock().lock();
            try {
                dVar.f18325b.e3(list);
                dVar.J2();
                cVar.a();
            } catch (Throwable th2) {
                dVar.J2();
                throw th2;
            }
        }
    }

    @Override // jc.a
    public final void onCameraIdle() {
        Iterator it = this.f23907b.entrySet().iterator();
        while (it.hasNext()) {
            ((We.c) ((Map.Entry) it.next()).getValue()).onCameraIdle();
        }
    }
}
