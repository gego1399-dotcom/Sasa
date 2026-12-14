package l;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;
import p.C4546d;

/* renamed from: l.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4118y extends ContentFrameLayout {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C4082A f51142i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4118y(LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A, C4546d c4546d) {
        super(c4546d, null);
        this.f51142i = layoutInflaterFactory2C4082A;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f51142i.u(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x10 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            if (x10 < -5 || y6 < -5 || x10 > getWidth() + 5 || y6 > getHeight() + 5) {
                LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = this.f51142i;
                layoutInflaterFactory2C4082A.s(layoutInflaterFactory2C4082A.z(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i10) {
        setBackgroundDrawable(Hf.c.D(getContext(), i10));
    }
}
