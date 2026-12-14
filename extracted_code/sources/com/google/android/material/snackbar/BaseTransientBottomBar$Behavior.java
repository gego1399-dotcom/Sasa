package com.google.android.material.snackbar;

import V2.f;
import Vc.a;
import Vc.c;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* renamed from: h, reason: collision with root package name */
    public final f f31383h;

    public BaseTransientBottomBar$Behavior() {
        f fVar = new f(3);
        this.f31140e = Math.min(Math.max(BitmapDescriptorFactory.HUE_RED, 0.1f), 1.0f);
        this.f31141f = Math.min(Math.max(BitmapDescriptorFactory.HUE_RED, 0.6f), 1.0f);
        this.f31139d = 0;
        this.f31383h = fVar;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, C1.b
    public final boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.f31383h.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (c.f17008b == null) {
                    c.f17008b = new c();
                }
                synchronized (c.f17008b.f17009a) {
                }
            }
        } else if (coordinatorLayout.i(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (c.f17008b == null) {
                c.f17008b = new c();
            }
            synchronized (c.f17008b.f17009a) {
            }
        }
        return super.k(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    public final boolean w(View view) {
        this.f31383h.getClass();
        return view instanceof a;
    }
}
