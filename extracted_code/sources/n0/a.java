package N0;

import A.AbstractC0032a;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public long f10466a;

    /* renamed from: b, reason: collision with root package name */
    public float f10467b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f10466a == aVar.f10466a && Float.compare(this.f10467b, aVar.f10467b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f10467b) + (Long.hashCode(this.f10466a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DataPointAtTime(time=");
        sb2.append(this.f10466a);
        sb2.append(", dataPoint=");
        return AbstractC0032a.g(sb2, this.f10467b, ')');
    }
}
