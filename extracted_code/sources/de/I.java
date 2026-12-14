package de;

/* loaded from: classes3.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public final long f42350a;

    /* renamed from: b, reason: collision with root package name */
    public final C2957h f42351b;

    /* renamed from: c, reason: collision with root package name */
    public final le.r f42352c;

    /* renamed from: d, reason: collision with root package name */
    public final C2951b f42353d;

    public I(long j10, C2957h c2957h, le.r rVar) {
        this.f42350a = j10;
        this.f42351b = c2957h;
        this.f42352c = rVar;
        this.f42353d = null;
    }

    public final C2951b a() {
        C2951b c2951b = this.f42353d;
        if (c2951b != null) {
            return c2951b;
        }
        throw new IllegalArgumentException("Can't access merge when write is an overwrite!");
    }

    public final le.r b() {
        le.r rVar = this.f42352c;
        if (rVar != null) {
            return rVar;
        }
        throw new IllegalArgumentException("Can't access overwrite when write is a merge!");
    }

    public final boolean c() {
        return this.f42352c != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || I.class != obj.getClass()) {
            return false;
        }
        I i10 = (I) obj;
        C2951b c2951b = i10.f42353d;
        le.r rVar = i10.f42352c;
        if (this.f42350a != i10.f42350a || !this.f42351b.equals(i10.f42351b)) {
            return false;
        }
        le.r rVar2 = this.f42352c;
        if (rVar2 != null) {
            if (!rVar2.equals(rVar)) {
                return false;
            }
        } else if (rVar != null) {
            return false;
        }
        C2951b c2951b2 = this.f42353d;
        return c2951b2 != null ? c2951b2.equals(c2951b) : c2951b == null;
    }

    public final int hashCode() {
        int hashCode = (this.f42351b.hashCode() + ((Boolean.TRUE.hashCode() + (Long.valueOf(this.f42350a).hashCode() * 31)) * 31)) * 31;
        le.r rVar = this.f42352c;
        int hashCode2 = (hashCode + (rVar != null ? rVar.hashCode() : 0)) * 31;
        C2951b c2951b = this.f42353d;
        return hashCode2 + (c2951b != null ? c2951b.hashCode() : 0);
    }

    public final String toString() {
        return "UserWriteRecord{id=" + this.f42350a + " path=" + this.f42351b + " visible=true overwrite=" + this.f42352c + " merge=" + this.f42353d + "}";
    }

    public I(long j10, C2951b c2951b, C2957h c2957h) {
        this.f42350a = j10;
        this.f42351b = c2957h;
        this.f42352c = null;
        this.f42353d = c2951b;
    }
}
