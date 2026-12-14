package z0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import q1.AbstractC4635g;

/* renamed from: z0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5367e {

    /* renamed from: a, reason: collision with root package name */
    public final long f58672a;

    public static final boolean a(long j10, long j11) {
        return j10 == j11;
    }

    public static final float b(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static final float c(long j10) {
        return Math.min(Float.intBitsToFloat((int) ((j10 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j10 & 2147483647L)));
    }

    public static final float d(long j10) {
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static final boolean e(long j10) {
        return (j10 == 9205357640488583168L) | (Float.intBitsToFloat((int) (j10 >> 32)) <= BitmapDescriptorFactory.HUE_RED) | (Float.intBitsToFloat((int) (j10 & 4294967295L)) <= BitmapDescriptorFactory.HUE_RED);
    }

    public static String f(long j10) {
        if (j10 == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + AbstractC4635g.e(Float.intBitsToFloat((int) (j10 >> 32))) + ", " + AbstractC4635g.e(Float.intBitsToFloat((int) (j10 & 4294967295L))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5367e) {
            return this.f58672a == ((C5367e) obj).f58672a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f58672a);
    }

    public final String toString() {
        return f(this.f58672a);
    }
}
