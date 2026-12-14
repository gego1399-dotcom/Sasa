package lc;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public double f51368a;

    /* renamed from: b, reason: collision with root package name */
    public double f51369b;

    /* renamed from: c, reason: collision with root package name */
    public double f51370c;

    /* renamed from: d, reason: collision with root package name */
    public double f51371d;

    public final LatLngBounds a() {
        Preconditions.checkState(!Double.isNaN(this.f51370c), "no included points");
        return new LatLngBounds(new LatLng(this.f51368a, this.f51370c), new LatLng(this.f51369b, this.f51371d));
    }

    public final void b(LatLng latLng) {
        Preconditions.checkNotNull(latLng, "point must not be null");
        this.f51368a = Math.min(this.f51368a, latLng.f30723a);
        this.f51369b = Math.max(this.f51369b, latLng.f30723a);
        double d7 = latLng.f30724b;
        if (Double.isNaN(this.f51370c)) {
            this.f51370c = d7;
            this.f51371d = d7;
            return;
        }
        double d8 = this.f51370c;
        double d10 = this.f51371d;
        if (d8 <= d10) {
            if (d8 <= d7 && d7 <= d10) {
                return;
            }
        } else if (d8 <= d7 || d7 <= d10) {
            return;
        }
        if (((d8 - d7) + 360.0d) % 360.0d < ((d7 - d10) + 360.0d) % 360.0d) {
            this.f51370c = d7;
        } else {
            this.f51371d = d7;
        }
    }
}
