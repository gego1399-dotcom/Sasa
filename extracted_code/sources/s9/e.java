package S9;

import android.view.MotionEvent;
import android.view.ViewParent;
import android.webkit.WebView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e extends WebView {

    /* renamed from: a, reason: collision with root package name */
    public boolean f15067a;

    /* renamed from: b, reason: collision with root package name */
    public float f15068b;

    public final boolean getExpansionState() {
        return this.f15067a;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        Intrinsics.d(event, "event");
        if (!this.f15067a) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            this.f15068b = event.getY();
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            return false;
        }
        if (action != 1) {
            if (action == 2) {
                if (Math.abs(event.getY() - this.f15068b) <= 8.0f) {
                    return false;
                }
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        ViewParent parent3 = getParent();
        if (parent3 != null) {
            parent3.requestDisallowInterceptTouchEvent(false);
        }
        return false;
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.d(event, "event");
        if (!this.f15067a) {
            return super.onTouchEvent(event);
        }
        int action = event.getAction();
        if (action == 0) {
            this.f15068b = event.getY();
            return super.onTouchEvent(event);
        }
        if (action != 1) {
            if (action == 2) {
                Math.abs(event.getY() - this.f15068b);
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                return super.onTouchEvent(event);
            }
            if (action != 3) {
                return super.onTouchEvent(event);
            }
        }
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
        return super.onTouchEvent(event);
    }
}
