package de;

/* loaded from: classes3.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public final long f42349a;

    public G(long j10) {
        this.f42349a = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && G.class == obj.getClass() && this.f42349a == ((G) obj).f42349a;
    }

    public final int hashCode() {
        long j10 = this.f42349a;
        return (int) (j10 ^ (j10 >>> 32));
    }

    public final String toString() {
        return Rh.C.r(new StringBuilder("Tag{tagNumber="), this.f42349a, '}');
    }
}
