package o1;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: o1.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4469f {

    /* renamed from: b, reason: collision with root package name */
    public static final float f53327b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f53328c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f53329d;

    /* renamed from: a, reason: collision with root package name */
    public final float f53330a;

    static {
        a(BitmapDescriptorFactory.HUE_RED);
        a(0.5f);
        f53327b = 0.5f;
        a(-1.0f);
        f53328c = -1.0f;
        a(1.0f);
        f53329d = 1.0f;
    }

    public static void a(float f6) {
        if ((BitmapDescriptorFactory.HUE_RED > f6 || f6 > 1.0f) && f6 != -1.0f) {
            j1.a.b("topRatio should be in [0..1] range or -1");
        }
    }

    public static String b(float f6) {
        if (f6 == BitmapDescriptorFactory.HUE_RED) {
            return "LineHeightStyle.Alignment.Top";
        }
        if (f6 == f53327b) {
            return "LineHeightStyle.Alignment.Center";
        }
        if (f6 == f53328c) {
            return "LineHeightStyle.Alignment.Proportional";
        }
        if (f6 == f53329d) {
            return "LineHeightStyle.Alignment.Bottom";
        }
        return "LineHeightStyle.Alignment(topPercentage = " + f6 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4469f) {
            return Float.compare(this.f53330a, ((C4469f) obj).f53330a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f53330a);
    }

    public final String toString() {
        return b(this.f53330a);
    }
}
