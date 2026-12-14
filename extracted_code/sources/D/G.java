package D;

import android.view.ViewConfiguration;

/* loaded from: classes3.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public static final float f2819a = ViewConfiguration.getScrollFriction();

    /* renamed from: b, reason: collision with root package name */
    public static final double f2820b;

    /* renamed from: c, reason: collision with root package name */
    public static final double f2821c;

    static {
        double log = Math.log(0.78d) / Math.log(0.9d);
        f2820b = log;
        f2821c = log - 1.0d;
    }
}
