package f0;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;
import t0.C4825f;

/* loaded from: classes3.dex */
public final class M implements w {

    /* renamed from: a, reason: collision with root package name */
    public final C4825f f44323a;

    public M(C4825f c4825f) {
        this.f44323a = c4825f;
    }

    @Override // f0.w
    public final int a(q1.p pVar, long j10, int i10, q1.t tVar) {
        int i11 = (int) (j10 >> 32);
        if (i10 < i11) {
            return androidx.room.I.U(this.f44323a.a(i10, i11, tVar), 0, i11 - i10);
        }
        float f6 = (i11 - i10) / 2.0f;
        q1.t tVar2 = q1.t.f54259a;
        float f10 = BitmapDescriptorFactory.HUE_RED;
        if (tVar != tVar2) {
            f10 = BitmapDescriptorFactory.HUE_RED * (-1);
        }
        return Math.round((1 + f10) * f6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof M) && Intrinsics.areEqual(this.f44323a, ((M) obj).f44323a);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + (Float.hashCode(this.f44323a.f54985a) * 31);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.f44323a + ", margin=0)";
    }
}
