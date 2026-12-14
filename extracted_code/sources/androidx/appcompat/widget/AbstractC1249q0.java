package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* renamed from: androidx.appcompat.widget.q0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1249q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f20584a = {R.attr.state_checked};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f20585b = new int[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Rect f20586c = new Rect();

    public static void a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || i10 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f20584a);
        } else {
            drawable.setState(f20585b);
        }
        drawable.setState(state);
    }

    public static Rect b(Drawable drawable) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 29) {
            Insets a2 = AbstractC1247p0.a(drawable);
            i10 = a2.left;
            i11 = a2.top;
            i12 = a2.right;
            i13 = a2.bottom;
            return new Rect(i10, i11, i12, i13);
        }
        if (i14 >= 29) {
            boolean z5 = AbstractC1245o0.f20574a;
        } else if (AbstractC1245o0.f20574a) {
            try {
                Object invoke = AbstractC1245o0.f20575b.invoke(drawable, null);
                if (invoke != null) {
                    return new Rect(AbstractC1245o0.f20576c.getInt(invoke), AbstractC1245o0.f20577d.getInt(invoke), AbstractC1245o0.f20578e.getInt(invoke), AbstractC1245o0.f20579f.getInt(invoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f20586c;
    }

    public static PorterDuff.Mode c(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
