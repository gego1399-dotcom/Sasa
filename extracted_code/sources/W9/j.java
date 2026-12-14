package W9;

/* loaded from: classes3.dex */
public final class j extends k {

    /* renamed from: a, reason: collision with root package name */
    public final int f17839a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17840b;

    public j(int i10, int i11) {
        this.f17839a = i10;
        this.f17840b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f17839a == jVar.f17839a && this.f17840b == jVar.f17840b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f17840b) + (Integer.hashCode(this.f17839a) * 31);
    }

    public final String toString() {
        return j0.f.e(this.f17839a, this.f17840b, "Range(start=", ", end=", ")");
    }
}
