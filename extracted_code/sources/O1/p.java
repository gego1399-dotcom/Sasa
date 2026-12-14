package o1;

import A.AbstractC0032a;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static final p f53345c = new p(1.0f, BitmapDescriptorFactory.HUE_RED);

    /* renamed from: a, reason: collision with root package name */
    public final float f53346a;

    /* renamed from: b, reason: collision with root package name */
    public final float f53347b;

    public p(float f6, float f10) {
        this.f53346a = f6;
        this.f53347b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f53346a == pVar.f53346a && this.f53347b == pVar.f53347b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f53347b) + (Float.hashCode(this.f53346a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextGeometricTransform(scaleX=");
        sb2.append(this.f53346a);
        sb2.append(", skewX=");
        return AbstractC0032a.g(sb2, this.f53347b, ')');
    }
}
