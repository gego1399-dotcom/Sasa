package O;

import A0.AbstractC0069m;
import A0.C0067k;
import A0.G;
import A0.H;
import A0.M;
import android.graphics.Path;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;
import q1.o;
import q1.t;

/* loaded from: classes3.dex */
public final class c extends a {
    @Override // O.a
    public final a b(b bVar, b bVar2, b bVar3, b bVar4) {
        return new c(bVar, bVar2, bVar3, bVar4);
    }

    @Override // O.a
    public final M d(long j10, float f6, float f10, float f11, float f12, t tVar) {
        if (f6 + f10 + f12 + f11 == BitmapDescriptorFactory.HUE_RED) {
            return new H(o.b(0L, j10));
        }
        C0067k a2 = AbstractC0069m.a();
        Path path = a2.f309a;
        t tVar2 = t.f54259a;
        float f13 = tVar == tVar2 ? f6 : f10;
        path.moveTo(BitmapDescriptorFactory.HUE_RED, f13);
        a2.c(f13, BitmapDescriptorFactory.HUE_RED);
        if (tVar == tVar2) {
            f6 = f10;
        }
        int i10 = (int) (j10 >> 32);
        a2.c(Float.intBitsToFloat(i10) - f6, BitmapDescriptorFactory.HUE_RED);
        a2.c(Float.intBitsToFloat(i10), f6);
        float f14 = tVar == tVar2 ? f11 : f12;
        int i11 = (int) (j10 & 4294967295L);
        a2.c(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11) - f14);
        a2.c(Float.intBitsToFloat(i10) - f14, Float.intBitsToFloat(i11));
        if (tVar == tVar2) {
            f11 = f12;
        }
        a2.c(f11, Float.intBitsToFloat(i11));
        a2.c(BitmapDescriptorFactory.HUE_RED, Float.intBitsToFloat(i11) - f11);
        path.close();
        return new G(a2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f10994a, cVar.f10994a) && Intrinsics.areEqual(this.f10995b, cVar.f10995b) && Intrinsics.areEqual(this.f10996c, cVar.f10996c) && Intrinsics.areEqual(this.f10997d, cVar.f10997d);
    }

    public final int hashCode() {
        return this.f10997d.hashCode() + ((this.f10996c.hashCode() + ((this.f10995b.hashCode() + (this.f10994a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CutCornerShape(topStart = " + this.f10994a + ", topEnd = " + this.f10995b + ", bottomEnd = " + this.f10996c + ", bottomStart = " + this.f10997d + ')';
    }
}
