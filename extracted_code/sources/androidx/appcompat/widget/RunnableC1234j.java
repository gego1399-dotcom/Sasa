package androidx.appcompat.widget;

import android.view.View;

/* renamed from: androidx.appcompat.widget.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1234j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final C1230h f20521a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1240m f20522b;

    public RunnableC1234j(C1240m c1240m, C1230h c1230h) {
        this.f20522b = c1240m;
        this.f20521a = c1230h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q.i iVar;
        C1240m c1240m = this.f20522b;
        q.k kVar = c1240m.f20548c;
        if (kVar != null && (iVar = kVar.f54146e) != null) {
            iVar.b(kVar);
        }
        View view = (View) c1240m.f20553h;
        if (view != null && view.getWindowToken() != null) {
            C1230h c1230h = this.f20521a;
            if (!c1230h.b()) {
                if (c1230h.f54208e != null) {
                    c1230h.d(0, 0, false, false);
                }
            }
            c1240m.f20562s = c1230h;
        }
        c1240m.u = null;
    }
}
