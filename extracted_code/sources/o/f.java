package O;

import A0.H;
import A0.I;
import A0.M;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;
import q1.o;
import q1.t;
import z0.C5365c;
import z0.C5366d;

/* loaded from: classes3.dex */
public final class f extends a {
    @Override // O.a
    public final a b(b bVar, b bVar2, b bVar3, b bVar4) {
        return new f(bVar, bVar2, bVar3, bVar4);
    }

    @Override // O.a
    public final M d(long j10, float f6, float f10, float f11, float f12, t tVar) {
        if (f6 + f10 + f11 + f12 == BitmapDescriptorFactory.HUE_RED) {
            return new H(o.b(0L, j10));
        }
        C5365c b7 = o.b(0L, j10);
        t tVar2 = t.f54259a;
        float f13 = tVar == tVar2 ? f6 : f10;
        long floatToRawIntBits = (Float.floatToRawIntBits(f13) << 32) | (Float.floatToRawIntBits(f13) & 4294967295L);
        float f14 = tVar == tVar2 ? f10 : f6;
        long floatToRawIntBits2 = (Float.floatToRawIntBits(f14) << 32) | (Float.floatToRawIntBits(f14) & 4294967295L);
        float f15 = tVar == tVar2 ? f11 : f12;
        long floatToRawIntBits3 = (Float.floatToRawIntBits(f15) << 32) | (Float.floatToRawIntBits(f15) & 4294967295L);
        float f16 = tVar == tVar2 ? f12 : f11;
        return new I(new C5366d(b7.f58660a, b7.f58661b, b7.f58662c, b7.f58663d, floatToRawIntBits, floatToRawIntBits2, floatToRawIntBits3, (Float.floatToRawIntBits(f16) << 32) | (Float.floatToRawIntBits(f16) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f10994a, fVar.f10994a) && Intrinsics.areEqual(this.f10995b, fVar.f10995b) && Intrinsics.areEqual(this.f10996c, fVar.f10996c) && Intrinsics.areEqual(this.f10997d, fVar.f10997d);
    }

    public final int hashCode() {
        return this.f10997d.hashCode() + ((this.f10996c.hashCode() + ((this.f10995b.hashCode() + (this.f10994a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f10994a + ", topEnd = " + this.f10995b + ", bottomEnd = " + this.f10996c + ", bottomStart = " + this.f10997d + ')';
    }
}
