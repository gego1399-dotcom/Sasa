package Ye;

import com.google.android.gms.maps.model.LatLng;
import lc.C4150a;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final lc.f f18765a;

    /* renamed from: b, reason: collision with root package name */
    public LatLng f18766b;

    public h(C4150a c4150a) {
        this.f18765a = c4150a;
        this.f18766b = c4150a.b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        return this.f18765a.equals(((h) obj).f18765a);
    }

    public final int hashCode() {
        return this.f18765a.hashCode();
    }
}
