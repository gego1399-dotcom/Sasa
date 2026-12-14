package R1;

import java.util.Objects;

/* renamed from: R1.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0763j {

    /* renamed from: a, reason: collision with root package name */
    public final String f13170a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13171b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13172c;

    public C0763j(String str, int i10, int i11) {
        this.f13170a = str;
        this.f13171b = i10;
        this.f13172c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0763j)) {
            return false;
        }
        C0763j c0763j = (C0763j) obj;
        return Objects.equals(this.f13170a, c0763j.f13170a) && this.f13171b == c0763j.f13171b && this.f13172c == c0763j.f13172c;
    }

    public final int hashCode() {
        Integer valueOf = Integer.valueOf(this.f13171b);
        Integer valueOf2 = Integer.valueOf(this.f13172c);
        Float valueOf3 = Float.valueOf(1.0f);
        return Objects.hash(this.f13170a, valueOf, valueOf2, valueOf3, 0, 0, 0, valueOf3);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DisplayShapeCompat{ spec=");
        String str = this.f13170a;
        sb2.append(str != null ? Integer.valueOf(str.hashCode()) : "null");
        sb2.append(" displayWidth=");
        sb2.append(this.f13171b);
        sb2.append(" displayHeight=");
        return Rh.C.k(this.f13172c, " physicalPixelDisplaySizeRatio=1.0 rotation=0 offsetX=0 offsetY=0 scale=1.0}", sb2);
    }
}
