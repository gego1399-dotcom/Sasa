package v5;

import R1.RunnableC0756f0;
import android.location.Location;
import com.google.android.gms.tasks.Task;
import de.C2957h;
import de.F;
import de.p;
import de.x;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.k;
import le.j;
import le.l;
import le.r;
import mi.AbstractC4307q;
import tc.C4874j;
import tc.InterfaceC4870f;
import x5.n;

/* renamed from: v5.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5026f implements n, w5.a, InterfaceC4870f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f56643a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f56644b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f56645c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f56646d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f56647e;

    public /* synthetic */ C5026f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f56643a = obj;
        this.f56644b = obj2;
        this.f56645c = obj3;
        this.f56646d = obj4;
        this.f56647e = obj5;
    }

    @Override // x5.n
    public void a(Location location) {
        g gVar = (g) this.f56643a;
        boolean[] zArr = (boolean[]) this.f56644b;
        x5.g gVar2 = (x5.g) this.f56645c;
        String str = (String) this.f56646d;
        io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) this.f56647e;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        gVar.f56649b.f57414a.remove(gVar2);
        gVar2.f();
        gVar.f56651d.remove(str);
        aVar.success(Qf.b.w(location));
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        List list;
        RunnableC0756f0 runnableC0756f0 = (RunnableC0756f0) this.f56643a;
        C4874j c4874j = (C4874j) this.f56644b;
        Yd.b bVar = (Yd.b) this.f56645c;
        A6.c cVar = (A6.c) this.f56646d;
        p pVar = (p) this.f56647e;
        p pVar2 = (p) runnableC0756f0.f13153e;
        if (c4874j.f55147a.l()) {
            return;
        }
        if (!task.m()) {
            if (!bVar.f18716a.f51406a.isEmpty()) {
                c4874j.b(bVar);
                return;
            }
            Exception i10 = task.i();
            Objects.requireNonNull(i10);
            c4874j.a(i10);
            return;
        }
        r f6 = k.f(task.j(), j.f51404e);
        ie.g v10 = cVar.v();
        C2957h c2957h = v10.f47157a;
        pVar2.k(v10, true, true);
        if (v10.f47158b.h()) {
            list = pVar2.n.g(c2957h, f6);
        } else {
            F f10 = pVar2.n;
            list = (List) f10.f42346g.c(new x(f10, f10.m(v10), c2957h, f6, 1));
        }
        pVar.m(list);
        c4874j.b(new Yd.b(new Yd.f((p) cVar.f655b, (C2957h) cVar.f656c), new l(f6, cVar.v().f47158b.f47155g)));
        pVar2.k(v10, false, true);
    }

    @Override // w5.a
    public void onError(int i10) {
        g gVar = (g) this.f56643a;
        boolean[] zArr = (boolean[]) this.f56644b;
        x5.g gVar2 = (x5.g) this.f56645c;
        String str = (String) this.f56646d;
        io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) this.f56647e;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        gVar.f56649b.f57414a.remove(gVar2);
        gVar2.f();
        gVar.f56651d.remove(str);
        aVar.error(AbstractC4307q.c(i10), AbstractC4307q.a(i10), null);
    }
}
