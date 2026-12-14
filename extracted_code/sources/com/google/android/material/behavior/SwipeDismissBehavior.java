package com.google.android.material.behavior;

import A.s0;
import C1.b;
import R1.W;
import S1.c;
import Z1.d;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class SwipeDismissBehavior<V extends View> extends b {

    /* renamed from: a, reason: collision with root package name */
    public d f31136a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f31137b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f31138c;

    /* renamed from: d, reason: collision with root package name */
    public int f31139d = 2;

    /* renamed from: e, reason: collision with root package name */
    public float f31140e = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: f, reason: collision with root package name */
    public float f31141f = 0.5f;

    /* renamed from: g, reason: collision with root package name */
    public final Bc.b f31142g = new Bc.b(this);

    @Override // C1.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z5 = this.f31137b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z5 = coordinatorLayout.i(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f31137b = z5;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f31137b = false;
        }
        if (z5) {
            if (this.f31136a == null) {
                this.f31136a = new d(coordinatorLayout.getContext(), coordinatorLayout, this.f31142g);
            }
            if (!this.f31138c && this.f31136a.p(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // C1.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        WeakHashMap weakHashMap = W.f13115a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            W.i(view, 1048576);
            W.g(view, 0);
            if (w(view)) {
                W.j(view, c.f14917l, new s0(11, this));
            }
        }
        return false;
    }

    @Override // C1.b
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f31136a == null) {
            return false;
        }
        if (this.f31138c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f31136a.j(motionEvent);
        return true;
    }

    public boolean w(View view) {
        return true;
    }
}
