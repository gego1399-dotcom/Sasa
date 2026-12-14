package f0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;
import t0.C4828i;

/* loaded from: classes3.dex */
public final class N implements x {

    /* renamed from: a, reason: collision with root package name */
    public final C4828i f44324a;

    /* renamed from: b, reason: collision with root package name */
    public final int f44325b;

    public N(C4828i c4828i, int i10) {
        this.f44324a = c4828i;
        this.f44325b = i10;
    }

    @Override // f0.x
    public final int a(q1.p pVar, long j10, int i10) {
        int i11 = (int) (j10 & 4294967295L);
        int i12 = this.f44325b;
        if (i10 < i11 - (i12 * 2)) {
            return androidx.room.I.U(this.f44324a.a(i10, i11), i12, (i11 - i12) - i10);
        }
        return Math.round((1 + BitmapDescriptorFactory.HUE_RED) * ((i11 - i10) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n = (N) obj;
        return Intrinsics.areEqual(this.f44324a, n.f44324a) && this.f44325b == n.f44325b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f44325b) + (Float.hashCode(this.f44324a.f54988a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(alignment=");
        sb2.append(this.f44324a);
        sb2.append(", margin=");
        return j0.f.j(sb2, this.f44325b, ')');
    }
}
