package Ze;

import W2.o;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import ci.AbstractC1626h;
import ci.C1632k;
import ci.C1639n0;
import ci.C1649t;
import com.google.android.gms.maps.model.TileOverlayOptions;
import dc.C2914i0;
import ec.C3196d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jc.c;
import jc.d;
import jc.e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import lc.f;
import lc.i;
import lc.l;

/* loaded from: classes3.dex */
public final class b implements jc.b, d, e, c {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f19316a;

    /* renamed from: b, reason: collision with root package name */
    public C2914i0 f19317b;

    public b() {
        this.f19316a = new HashMap();
    }

    public static void h(Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        try {
            C3196d c3196d = (C3196d) fVar.f51372a;
            c3196d.J0(1, c3196d.H0());
        } catch (RemoteException e10) {
            throw new i((Throwable) e10);
        }
    }

    @Override // jc.c
    public void a(f fVar) {
        c cVar;
        a aVar = (a) this.f19316a.get(fVar);
        if (aVar == null || (cVar = aVar.f19312d) == null) {
            return;
        }
        cVar.a(fVar);
    }

    @Override // jc.e
    public void b(f fVar) {
        C1632k c1632k;
        a aVar = (a) this.f19316a.get(fVar);
        if (aVar == null || (c1632k = aVar.f19314f) == null) {
            return;
        }
        c1632k.b(fVar);
    }

    @Override // jc.e
    public void c(f fVar) {
        C1632k c1632k;
        a aVar = (a) this.f19316a.get(fVar);
        if (aVar == null || (c1632k = aVar.f19314f) == null) {
            return;
        }
        c1632k.c(fVar);
    }

    @Override // jc.d
    public boolean d(f fVar) {
        d dVar;
        a aVar = (a) this.f19316a.get(fVar);
        if (aVar == null || (dVar = aVar.f19313e) == null) {
            return false;
        }
        return dVar.d(fVar);
    }

    @Override // jc.e
    public void e(f fVar) {
        C1632k c1632k;
        a aVar = (a) this.f19316a.get(fVar);
        if (aVar == null || (c1632k = aVar.f19314f) == null) {
            return;
        }
        c1632k.e(fVar);
    }

    public void f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1639n0 c1639n0 = (C1639n0) it.next();
            o oVar = new o(21);
            String h6 = AbstractC1626h.h(c1639n0, oVar);
            bf.b bVar = (bf.b) oVar.f17407b;
            if (bVar.f23097a == null || !(!r2.isEmpty())) {
                throw new IllegalArgumentException("No input data: you must use either .data or .weightedData before building.");
            }
            bf.d dVar = new bf.d();
            ArrayList arrayList = bVar.f23097a;
            Intrinsics.checkNotNull(arrayList);
            dVar.f23105b = arrayList;
            int i10 = bVar.f23098b;
            dVar.f23106c = i10;
            dVar.f23107d = bVar.f23099c;
            dVar.f23108e = bVar.f23100d;
            dVar.f23109f = bVar.f23101e;
            dVar.f23113j = k.A(i10, i10 / 3.0d);
            dVar.b(dVar.f23107d);
            dVar.c(dVar.f23105b);
            C2914i0 c2914i0 = this.f19317b;
            TileOverlayOptions tileOverlayOptions = new TileOverlayOptions();
            tileOverlayOptions.f30787a = new l(tileOverlayOptions, dVar);
            this.f19316a.put(h6, new C1649t(dVar, c2914i0.e(tileOverlayOptions)));
        }
    }

    public boolean g(Object obj) {
        a aVar = (a) this.f19316a.get(obj);
        if (aVar == null) {
            return false;
        }
        b bVar = aVar.f19310b;
        if (!aVar.f19309a.remove(obj)) {
            return false;
        }
        bVar.f19316a.remove(obj);
        h(obj);
        return true;
    }

    @Override // jc.b
    public void i(f fVar) {
        jc.b bVar;
        a aVar = (a) this.f19316a.get(fVar);
        if (aVar == null || (bVar = aVar.f19311c) == null) {
            return;
        }
        bVar.i(fVar);
    }

    public b(C2914i0 c2914i0) {
        new HashMap();
        this.f19316a = new HashMap();
        this.f19317b = c2914i0;
        new Handler(Looper.getMainLooper()).post(new Dc.f(13, this));
    }
}
