package h2;

import Em.X;
import android.os.Build;
import java.util.ArrayList;

/* renamed from: h2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3538d extends za.f {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3539e f46078c;

    public C3538d(C3539e c3539e) {
        super(17);
        this.f46078c = c3539e;
    }

    @Override // za.f
    public final void o0(Throwable th2) {
        this.f46078c.f46079a.f(th2);
    }

    @Override // za.f
    public final void p0(X x10) {
        C3539e c3539e = this.f46078c;
        c3539e.f46081c = x10;
        X x11 = c3539e.f46081c;
        j jVar = c3539e.f46079a;
        c3539e.f46080b = new Bd.o(x11, jVar.f46092g, jVar.f46094i, Build.VERSION.SDK_INT >= 34 ? n.a() : A2.k.x());
        j jVar2 = c3539e.f46079a;
        jVar2.getClass();
        ArrayList arrayList = new ArrayList();
        jVar2.f46086a.writeLock().lock();
        try {
            jVar2.f46088c = 1;
            arrayList.addAll(jVar2.f46087b);
            jVar2.f46087b.clear();
            jVar2.f46086a.writeLock().unlock();
            jVar2.f46089d.post(new RunnableC3542h(arrayList, jVar2.f46088c, null));
        } catch (Throwable th2) {
            jVar2.f46086a.writeLock().unlock();
            throw th2;
        }
    }
}
