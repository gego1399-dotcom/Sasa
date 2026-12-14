package io.sentry.android.core.internal.util;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class i implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f48531a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f48532b;

    public i(j jVar, View view) {
        this.f48532b = jVar;
        this.f48531a = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view = this.f48531a;
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        view.getViewTreeObserver().removeOnDrawListener(this.f48532b);
    }
}
