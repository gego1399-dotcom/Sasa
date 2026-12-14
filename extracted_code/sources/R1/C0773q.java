package R1;

import android.view.MenuItem;
import androidx.fragment.app.C1293a0;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: R1.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0773q {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f13199a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f13200b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f13201c = new HashMap();

    public C0773q(Runnable runnable) {
        this.f13199a = runnable;
    }

    public final void a(final r rVar, InterfaceC1349x interfaceC1349x) {
        this.f13200b.add(rVar);
        this.f13199a.run();
        androidx.lifecycle.r lifecycle = interfaceC1349x.getLifecycle();
        HashMap hashMap = this.f13201c;
        C0772p c0772p = (C0772p) hashMap.remove(rVar);
        if (c0772p != null) {
            c0772p.a();
        }
        hashMap.put(rVar, new C0772p(lifecycle, new InterfaceC1347v() { // from class: R1.o
            @Override // androidx.lifecycle.InterfaceC1347v
            public final void a(InterfaceC1349x interfaceC1349x2, EnumC1342p enumC1342p) {
                C0773q c0773q = C0773q.this;
                c0773q.getClass();
                if (enumC1342p == EnumC1342p.ON_DESTROY) {
                    c0773q.d(rVar);
                }
            }
        }));
    }

    public final void b(r rVar, InterfaceC1349x interfaceC1349x, EnumC1343q enumC1343q) {
        androidx.lifecycle.r lifecycle = interfaceC1349x.getLifecycle();
        HashMap hashMap = this.f13201c;
        C0772p c0772p = (C0772p) hashMap.remove(rVar);
        if (c0772p != null) {
            c0772p.a();
        }
        hashMap.put(rVar, new C0772p(lifecycle, new C0770n(this, enumC1343q, rVar, 0)));
    }

    public final boolean c(MenuItem menuItem) {
        Iterator it = this.f13200b.iterator();
        while (it.hasNext()) {
            if (((C1293a0) ((r) it.next())).f21477a.p(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void d(r rVar) {
        this.f13200b.remove(rVar);
        C0772p c0772p = (C0772p) this.f13201c.remove(rVar);
        if (c0772p != null) {
            c0772p.a();
        }
        this.f13199a.run();
    }
}
