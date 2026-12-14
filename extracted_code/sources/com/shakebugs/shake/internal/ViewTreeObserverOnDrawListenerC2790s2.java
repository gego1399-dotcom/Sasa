package com.shakebugs.shake.internal;

import A0.ViewOnAttachStateChangeListenerC0062f;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: com.shakebugs.shake.internal.s2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class ViewTreeObserverOnDrawListenerC2790s2 implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f41080a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    private final View f41081b;

    /* renamed from: c, reason: collision with root package name */
    private final d f41082c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f41083d;

    /* renamed from: com.shakebugs.shake.internal.s2$d */
    public interface d {
        void a();

        void b();
    }

    private ViewTreeObserverOnDrawListenerC2790s2(View view, d dVar) {
        this.f41081b = view;
        this.f41082c = dVar;
        a();
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        if (this.f41083d) {
            return;
        }
        this.f41083d = true;
        this.f41082c.b();
        this.f41080a.postAtFrontOfQueue(new U1(this));
        this.f41080a.post(new Dc.f(20, this));
    }

    public static ViewTreeObserverOnDrawListenerC2790s2 a(View view, d dVar) {
        return new ViewTreeObserverOnDrawListenerC2790s2(view, dVar);
    }

    private void a() {
        if (this.f41081b.getViewTreeObserver().isAlive() && this.f41081b.isAttachedToWindow()) {
            this.f41081b.getViewTreeObserver().addOnDrawListener(this);
        } else {
            this.f41081b.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0062f(5, this));
        }
    }
}
