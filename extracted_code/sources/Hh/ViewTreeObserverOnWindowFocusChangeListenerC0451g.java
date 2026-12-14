package Hh;

import Em.U;
import Rh.C0840f;
import android.view.ViewTreeObserver;

/* renamed from: Hh.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnWindowFocusChangeListenerC0451g implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacks2C0456l f6554a;

    public ViewTreeObserverOnWindowFocusChangeListenerC0451g(ComponentCallbacks2C0456l componentCallbacks2C0456l) {
        this.f6554a = componentCallbacks2C0456l;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z5) {
        int i10 = ComponentCallbacks2C0456l.f6580H;
        ComponentCallbacks2C0456l componentCallbacks2C0456l = this.f6554a;
        if (componentCallbacks2C0456l.i0("onWindowFocusChanged")) {
            U u = componentCallbacks2C0456l.f6582E;
            u.c();
            ((ComponentCallbacks2C0456l) u.f4403e).getClass();
            Ih.c cVar = (Ih.c) u.f4404f;
            if (cVar != null) {
                C0840f c0840f = cVar.f8094g;
                if (z5) {
                    c0840f.a(c0840f.f14497a, true);
                } else {
                    c0840f.a(c0840f.f14497a, false);
                }
            }
        }
    }
}
