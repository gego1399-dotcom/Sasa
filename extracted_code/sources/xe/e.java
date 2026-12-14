package Xe;

import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.LinkedHashSet;

/* loaded from: classes3.dex */
public final class e implements We.a {

    /* renamed from: a, reason: collision with root package name */
    public final LatLng f18326a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f18327b = new LinkedHashSet();

    public e(LatLng latLng) {
        this.f18326a = latLng;
    }

    @Override // We.a
    public final Collection b() {
        return this.f18327b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return eVar.f18326a.equals(this.f18326a) && eVar.f18327b.equals(this.f18327b);
    }

    @Override // We.a
    public final LatLng getPosition() {
        return this.f18326a;
    }

    @Override // We.a
    public final int getSize() {
        return this.f18327b.size();
    }

    public final int hashCode() {
        return this.f18327b.hashCode() + this.f18326a.hashCode();
    }

    public final String toString() {
        return "StaticCluster{mCenter=" + this.f18326a + ", mItems.size=" + this.f18327b.size() + '}';
    }
}
