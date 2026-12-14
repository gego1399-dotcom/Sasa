package Ye;

import com.google.android.gms.maps.model.LatLng;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final lc.f f18809a;

    /* renamed from: b, reason: collision with root package name */
    public LatLng f18810b;

    public o(lc.f fVar) {
        this.f18809a = fVar;
        this.f18810b = fVar.b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        return this.f18809a.equals(((o) obj).f18809a);
    }

    public final int hashCode() {
        return this.f18809a.hashCode();
    }
}
