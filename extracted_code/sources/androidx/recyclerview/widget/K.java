package androidx.recyclerview.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.braze.ui.contentcards.recycler.SimpleItemTouchHelperCallback;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class K extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public boolean f22008a = true;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M f22009b;

    public K(M m) {
        this.f22009b = m;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        View g8;
        G0 J10;
        M m = this.f22009b;
        SimpleItemTouchHelperCallback simpleItemTouchHelperCallback = m.m;
        if (this.f22008a && (g8 = m.g(motionEvent)) != null && (J10 = m.f22031r.J(g8)) != null && simpleItemTouchHelperCallback.hasDragFlag(m.f22031r, J10)) {
            int pointerId = motionEvent.getPointerId(0);
            int i10 = m.f22027l;
            if (pointerId == i10) {
                int findPointerIndex = motionEvent.findPointerIndex(i10);
                float x10 = motionEvent.getX(findPointerIndex);
                float y6 = motionEvent.getY(findPointerIndex);
                m.f22019d = x10;
                m.f22020e = y6;
                m.f22024i = BitmapDescriptorFactory.HUE_RED;
                m.f22023h = BitmapDescriptorFactory.HUE_RED;
                if (simpleItemTouchHelperCallback.isLongPressDragEnabled()) {
                    m.l(J10, 2);
                }
            }
        }
    }
}
