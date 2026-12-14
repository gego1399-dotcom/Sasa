package R1;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: R1.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewTreeObserverOnPreDrawListenerC0781z implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final View f13228a;

    /* renamed from: b, reason: collision with root package name */
    public ViewTreeObserver f13229b;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f13230c;

    public ViewTreeObserverOnPreDrawListenerC0781z(View view, Runnable runnable) {
        this.f13228a = view;
        this.f13229b = view.getViewTreeObserver();
        this.f13230c = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC0781z viewTreeObserverOnPreDrawListenerC0781z = new ViewTreeObserverOnPreDrawListenerC0781z(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0781z);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0781z);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f13229b.isAlive();
        View view = this.f13228a;
        if (isAlive) {
            this.f13229b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f13230c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f13229b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.f13229b.isAlive();
        View view2 = this.f13228a;
        if (isAlive) {
            this.f13229b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
