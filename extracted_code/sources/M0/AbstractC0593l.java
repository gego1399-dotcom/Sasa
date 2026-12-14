package M0;

import android.view.MotionEvent;

/* renamed from: M0.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0593l {
    public static long a(MotionEvent motionEvent, int i10) {
        float rawX = motionEvent.getRawX(i10);
        float rawY = motionEvent.getRawY(i10);
        return (Float.floatToRawIntBits(rawY) & 4294967295L) | (Float.floatToRawIntBits(rawX) << 32);
    }
}
