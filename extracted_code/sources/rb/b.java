package rb;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f54590a;

    /* renamed from: b, reason: collision with root package name */
    public final jb.i f54591b;

    /* renamed from: c, reason: collision with root package name */
    public final jb.h f54592c;

    public b(long j10, jb.i iVar, jb.h hVar) {
        this.f54590a = j10;
        this.f54591b = iVar;
        this.f54592c = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f54590a == bVar.f54590a && this.f54591b.equals(bVar.f54591b) && this.f54592c.equals(bVar.f54592c);
    }

    public final int hashCode() {
        long j10 = this.f54590a;
        return ((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f54591b.hashCode()) * 1000003) ^ this.f54592c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f54590a + ", transportContext=" + this.f54591b + ", event=" + this.f54592c + "}";
    }
}
