package io.sentry.android.replay;

import D4.AbstractC0257e;
import android.graphics.Point;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class C implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E f48719a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f48720b;

    public C(E e10, View view) {
        this.f48719a = e10;
        this.f48720b = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        E e10 = this.f48719a;
        Point point = e10.f48730h;
        WeakReference weakReference = (WeakReference) CollectionsKt.W(e10.f48729g);
        View view = weakReference != null ? (View) weakReference.get() : null;
        View view2 = this.f48720b;
        if (!Intrinsics.areEqual(view2, view)) {
            AbstractC0257e.j(view2, this);
            return true;
        }
        Intrinsics.d(view2, "<this>");
        if (view2.getWidth() > 0 && view2.getHeight() > 0) {
            AbstractC0257e.j(view2, this);
            if (view2.getWidth() == point.x && view2.getHeight() == point.y) {
                return true;
            }
            point.set(view2.getWidth(), view2.getHeight());
            e10.f48725c.onWindowSizeChanged(view2.getWidth(), view2.getHeight());
        }
        return true;
    }
}
