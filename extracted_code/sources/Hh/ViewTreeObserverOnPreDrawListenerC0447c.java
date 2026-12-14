package Hh;

import Em.U;
import android.view.ViewTreeObserver;

/* renamed from: Hh.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0447c implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f6552a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U f6553b;

    public ViewTreeObserverOnPreDrawListenerC0447c(U u, w wVar) {
        this.f6553b = u;
        this.f6552a = wVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        U u = this.f6553b;
        if (u.f4400b && ((ViewTreeObserverOnPreDrawListenerC0447c) u.f4408j) != null) {
            this.f6552a.getViewTreeObserver().removeOnPreDrawListener(this);
            u.f4408j = null;
        }
        return u.f4400b;
    }
}
