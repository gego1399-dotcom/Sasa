package bf;

import cf.C1602a;
import com.google.android.gms.maps.model.LatLng;
import df.InterfaceC2964a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e implements InterfaceC2964a {

    /* renamed from: d, reason: collision with root package name */
    public static final cf.b f23115d = new cf.b(1.0d);

    /* renamed from: a, reason: collision with root package name */
    public final LatLng f23116a;

    /* renamed from: b, reason: collision with root package name */
    public final C1602a f23117b;

    /* renamed from: c, reason: collision with root package name */
    public final double f23118c;

    public e(LatLng latLng, double d7) {
        C1602a b7 = f23115d.b(latLng);
        d7 = d7 < 0.0d ? 1.0d : d7;
        this.f23116a = latLng;
        this.f23117b = b7;
        this.f23118c = d7;
    }

    @Override // df.InterfaceC2964a
    public final C1602a a() {
        return this.f23117b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f23116a, eVar.f23116a) && Intrinsics.areEqual(this.f23117b, eVar.f23117b) && Double.compare(this.f23118c, eVar.f23118c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f23118c) + ((this.f23117b.hashCode() + (this.f23116a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "WeightedLatLng(latLng=" + this.f23116a + ", point=" + this.f23117b + ", intensity=" + this.f23118c + ")";
    }
}
