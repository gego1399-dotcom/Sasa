package z2;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Locale;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: d, reason: collision with root package name */
    public static final H f58768d = new H(1.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f58769a;

    /* renamed from: b, reason: collision with root package name */
    public final float f58770b;

    /* renamed from: c, reason: collision with root package name */
    public final int f58771c;

    static {
        C2.P.L(0);
        C2.P.L(1);
    }

    public H(float f6) {
        this(f6, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && H.class == obj.getClass()) {
            H h6 = (H) obj;
            if (this.f58769a == h6.f58769a && this.f58770b == h6.f58770b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f58770b) + ((Float.floatToRawIntBits(this.f58769a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f58769a), Float.valueOf(this.f58770b)};
        String str = C2.P.f2293a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }

    public H(float f6, float f10) {
        P4.y.k(f6 > BitmapDescriptorFactory.HUE_RED);
        P4.y.k(f10 > BitmapDescriptorFactory.HUE_RED);
        this.f58769a = f6;
        this.f58770b = f10;
        this.f58771c = Math.round(f6 * 1000.0f);
    }
}
