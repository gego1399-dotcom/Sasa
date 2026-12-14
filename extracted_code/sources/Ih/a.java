package Ih;

import android.util.SparseArray;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f8085a;

    public a(c cVar) {
        this.f8085a = cVar;
    }

    @Override // Ih.b
    public final void a() {
        c cVar = this.f8085a;
        Iterator it = cVar.u.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
        r rVar = cVar.f8103r;
        SparseArray sparseArray = rVar.f47472l;
        while (sparseArray.size() > 0) {
            rVar.f47480w.s(sparseArray.keyAt(0));
        }
        q qVar = cVar.f8104s;
        SparseArray sparseArray2 = qVar.f47454i;
        while (sparseArray2.size() > 0) {
            qVar.f47459p.s(sparseArray2.keyAt(0));
        }
        cVar.f8097j.f14546b = null;
    }

    @Override // Ih.b
    public final void b() {
    }
}
