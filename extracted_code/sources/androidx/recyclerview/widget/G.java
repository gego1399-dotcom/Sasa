package androidx.recyclerview.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class G implements InterfaceC1386r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M f21978a;

    public G(M m) {
        this.f21978a = m;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1386r0
    public final void a(boolean z5) {
        if (z5) {
            this.f21978a.l(null, 0);
        }
    }

    @Override // androidx.recyclerview.widget.InterfaceC1386r0
    public final boolean b(MotionEvent motionEvent) {
        int findPointerIndex;
        M m = this.f21978a;
        ((GestureDetector) m.f22036x.f12196b).onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        H h6 = null;
        if (actionMasked == 0) {
            m.f22027l = motionEvent.getPointerId(0);
            m.f22019d = motionEvent.getX();
            m.f22020e = motionEvent.getY();
            VelocityTracker velocityTracker = m.f22033t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            m.f22033t = VelocityTracker.obtain();
            if (m.f22018c == null) {
                ArrayList arrayList = m.f22029p;
                if (!arrayList.isEmpty()) {
                    View g8 = m.g(motionEvent);
                    int size = arrayList.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        H h10 = (H) arrayList.get(size);
                        if (h10.f21991e.itemView == g8) {
                            h6 = h10;
                            break;
                        }
                        size--;
                    }
                }
                if (h6 != null) {
                    G0 g02 = h6.f21991e;
                    m.f22019d -= h6.f21995i;
                    m.f22020e -= h6.f21996j;
                    m.f(g02, true);
                    if (m.f22016a.remove(g02.itemView)) {
                        m.m.clearView(m.f22031r, g02);
                    }
                    m.l(g02, h6.f21992f);
                    m.m(m.f22028o, 0, motionEvent);
                }
            }
        } else if (actionMasked == 3 || actionMasked == 1) {
            m.f22027l = -1;
            m.l(null, 0);
        } else {
            int i10 = m.f22027l;
            if (i10 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                m.d(actionMasked, findPointerIndex, motionEvent);
            }
        }
        VelocityTracker velocityTracker2 = m.f22033t;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return m.f22018c != null;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1386r0
    public final void onTouchEvent(MotionEvent motionEvent) {
        M m = this.f21978a;
        RunnableC1393x runnableC1393x = m.f22032s;
        ((GestureDetector) m.f22036x.f12196b).onTouchEvent(motionEvent);
        VelocityTracker velocityTracker = m.f22033t;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (m.f22027l == -1) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        int findPointerIndex = motionEvent.findPointerIndex(m.f22027l);
        if (findPointerIndex >= 0) {
            m.d(actionMasked, findPointerIndex, motionEvent);
        }
        G0 g02 = m.f22018c;
        if (g02 == null) {
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (findPointerIndex >= 0) {
                    m.m(m.f22028o, findPointerIndex, motionEvent);
                    m.j(g02);
                    m.f22031r.removeCallbacks(runnableC1393x);
                    runnableC1393x.run();
                    m.f22031r.invalidate();
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked != 6) {
                    return;
                }
                int actionIndex = motionEvent.getActionIndex();
                if (motionEvent.getPointerId(actionIndex) == m.f22027l) {
                    m.f22027l = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                    m.m(m.f22028o, actionIndex, motionEvent);
                    return;
                }
                return;
            }
            VelocityTracker velocityTracker2 = m.f22033t;
            if (velocityTracker2 != null) {
                velocityTracker2.clear();
            }
        }
        m.l(null, 0);
        m.f22027l = -1;
    }
}
