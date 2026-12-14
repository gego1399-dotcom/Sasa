package zc;

import A.AbstractC0032a;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import n2.C4338a;

/* renamed from: zc.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5415a {

    /* renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f59143a = new LinearInterpolator();

    /* renamed from: b, reason: collision with root package name */
    public static final C4338a f59144b = new C4338a(1);

    /* renamed from: c, reason: collision with root package name */
    public static final C4338a f59145c = new C4338a(0);

    /* renamed from: d, reason: collision with root package name */
    public static final C4338a f59146d = new C4338a(2);

    /* renamed from: e, reason: collision with root package name */
    public static final DecelerateInterpolator f59147e = new DecelerateInterpolator();

    public static float a(float f6, float f10, float f11) {
        return AbstractC0032a.a(f10, f6, f11, f6);
    }

    public static float b(float f6, float f10, float f11, float f12, float f13) {
        return f13 <= f11 ? f6 : f13 >= f12 ? f10 : a(f6, f10, (f13 - f11) / (f12 - f11));
    }

    public static int c(float f6, int i10, int i11) {
        return Math.round(f6 * (i11 - i10)) + i10;
    }
}
