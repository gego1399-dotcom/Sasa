package androidx.appcompat.widget;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes3.dex */
public final class I0 implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J0 f20370a;

    public I0(J0 j02) {
        this.f20370a = j02;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        J0 j02 = this.f20370a;
        F0 f02 = j02.f20390r;
        Handler handler = j02.f20393v;
        C c2 = j02.f20397z;
        int action = motionEvent.getAction();
        int x10 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        if (action == 0 && c2 != null && c2.isShowing() && x10 >= 0 && x10 < c2.getWidth() && y6 >= 0 && y6 < c2.getHeight()) {
            handler.postDelayed(f02, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(f02);
        return false;
    }
}
