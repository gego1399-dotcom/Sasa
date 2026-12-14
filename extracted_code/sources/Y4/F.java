package y4;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* loaded from: classes3.dex */
public abstract class F {

    /* renamed from: a, reason: collision with root package name */
    public static final K f58249a;

    /* renamed from: b, reason: collision with root package name */
    public static final C5309b f58250b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f58249a = new L();
        } else {
            f58249a = new K();
        }
        f58250b = new C5309b("translationAlpha", 5, Float.class);
        new C5309b("clipBounds", 6, Rect.class);
    }

    public static void a(View view, int i10, int i11, int i12, int i13) {
        f58249a.n(view, i10, i11, i12, i13);
    }

    public static void b(View view, int i10) {
        f58249a.l(view, i10);
    }
}
