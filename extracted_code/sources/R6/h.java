package R6;

import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1348w;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.L;
import androidx.lifecycle.r;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class h implements g, InterfaceC1348w {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f13762a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final r f13763b;

    public h(r rVar) {
        this.f13763b = rVar;
        rVar.a(this);
    }

    @Override // R6.g
    public final void c(i iVar) {
        this.f13762a.remove(iVar);
    }

    @Override // R6.g
    public final void e(i iVar) {
        this.f13762a.add(iVar);
        r rVar = this.f13763b;
        if (rVar.b() == EnumC1343q.f21740a) {
            iVar.onDestroy();
        } else if (rVar.b().compareTo(EnumC1343q.f21743d) >= 0) {
            iVar.onStart();
        } else {
            iVar.onStop();
        }
    }

    @L(EnumC1342p.ON_DESTROY)
    public void onDestroy(InterfaceC1349x interfaceC1349x) {
        Iterator it = Y6.m.e(this.f13762a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onDestroy();
        }
        interfaceC1349x.getLifecycle().c(this);
    }

    @L(EnumC1342p.ON_START)
    public void onStart(InterfaceC1349x interfaceC1349x) {
        Iterator it = Y6.m.e(this.f13762a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onStart();
        }
    }

    @L(EnumC1342p.ON_STOP)
    public void onStop(InterfaceC1349x interfaceC1349x) {
        Iterator it = Y6.m.e(this.f13762a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onStop();
        }
    }
}
