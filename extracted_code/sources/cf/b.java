package cf;

import com.google.android.gms.maps.model.LatLng;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final double f23732a;

    public b(double d7) {
        this.f23732a = d7;
    }

    public final LatLng a(C1602a c1602a) {
        double d7 = c1602a.f23730a;
        double d8 = this.f23732a;
        return new LatLng(90.0d - Math.toDegrees(Math.atan(Math.exp(((-(0.5d - (c1602a.f23731b / d8))) * 2.0d) * 3.141592653589793d)) * 2.0d), ((d7 / d8) - 0.5d) * 360.0d);
    }

    public final C1602a b(LatLng latLng) {
        double d7 = (latLng.f30724b / 360.0d) + 0.5d;
        double sin = Math.sin(Math.toRadians(latLng.f30723a));
        double log = ((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d;
        double d8 = this.f23732a;
        return new C1602a(d7 * d8, log * d8);
    }
}
