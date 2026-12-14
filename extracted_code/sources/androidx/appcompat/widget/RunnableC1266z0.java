package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: androidx.appcompat.widget.z0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1266z0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20630a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A0 f20631b;

    public /* synthetic */ RunnableC1266z0(A0 a02, int i10) {
        this.f20630a = i10;
        this.f20631b = a02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20630a) {
            case 0:
                ViewParent parent = this.f20631b.f20248d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                A0 a02 = this.f20631b;
                a02.a();
                View view = a02.f20248d;
                if (view.isEnabled() && !view.isLongClickable() && a02.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    a02.f20251g = true;
                    break;
                }
                break;
        }
    }
}
