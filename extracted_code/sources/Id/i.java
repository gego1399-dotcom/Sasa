package Id;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final t f7897a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7898b;

    public i(t tVar, boolean z5) {
        this.f7897a = tVar;
        this.f7898b = z5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (iVar.f7897a.equals(this.f7897a) && iVar.f7898b == this.f7898b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f7897a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f7898b).hashCode();
    }
}
