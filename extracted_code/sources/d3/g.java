package D3;

import java.util.Objects;
import z2.InterfaceC5374C;

/* loaded from: classes3.dex */
public final class g implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final float f3269a;

    /* renamed from: b, reason: collision with root package name */
    public final f f3270b;

    /* renamed from: c, reason: collision with root package name */
    public final f f3271c;

    public g(float f6, f fVar, f fVar2) {
        this.f3269a = f6;
        this.f3270b = fVar;
        this.f3271c = fVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f3269a, gVar.f3269a) == 0 && Objects.equals(this.f3270b, gVar.f3270b) && Objects.equals(this.f3271c, gVar.f3271c);
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(this.f3269a) * 31;
        f fVar = this.f3270b;
        int hashCode2 = (hashCode + (fVar != null ? fVar.hashCode() : 0)) * 31;
        f fVar2 = this.f3271c;
        return hashCode2 + (fVar2 != null ? fVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.f3269a + ", field 1=" + this.f3270b + ", field 2=" + this.f3271c;
    }
}
