package Xe;

import cf.C1602a;
import ci.C1611G;
import com.google.android.gms.maps.model.LatLng;
import df.InterfaceC2964a;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes3.dex */
public final class a implements InterfaceC2964a, We.a {

    /* renamed from: a, reason: collision with root package name */
    public final C1611G f18314a;

    /* renamed from: b, reason: collision with root package name */
    public final C1602a f18315b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f18316c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f18317d;

    public a(C1611G c1611g) {
        this.f18314a = c1611g;
        LatLng latLng = c1611g.f23779a.f30728a;
        this.f18316c = latLng;
        double d7 = (latLng.f30724b / 360.0d) + 0.5d;
        double sin = Math.sin(Math.toRadians(latLng.f30723a));
        this.f18315b = new C1602a(d7 * 1.0d, (((Math.log((sin + 1.0d) / (1.0d - sin)) * 0.5d) / (-6.283185307179586d)) + 0.5d) * 1.0d);
        this.f18317d = Collections.singleton(c1611g);
    }

    @Override // df.InterfaceC2964a
    public final C1602a a() {
        return this.f18315b;
    }

    @Override // We.a
    public final Collection b() {
        return this.f18317d;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).f18314a.equals(this.f18314a);
        }
        return false;
    }

    @Override // We.a
    public final LatLng getPosition() {
        return this.f18316c;
    }

    @Override // We.a
    public final int getSize() {
        return 1;
    }

    public final int hashCode() {
        return this.f18314a.hashCode();
    }
}
