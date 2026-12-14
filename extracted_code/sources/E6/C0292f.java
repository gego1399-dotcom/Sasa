package E6;

import java.security.MessageDigest;

/* renamed from: E6.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0292f implements C6.f {

    /* renamed from: b, reason: collision with root package name */
    public final C6.f f4015b;

    /* renamed from: c, reason: collision with root package name */
    public final C6.f f4016c;

    public C0292f(C6.f fVar, C6.f fVar2) {
        this.f4015b = fVar;
        this.f4016c = fVar2;
    }

    @Override // C6.f
    public final void b(MessageDigest messageDigest) {
        this.f4015b.b(messageDigest);
        this.f4016c.b(messageDigest);
    }

    @Override // C6.f
    public final boolean equals(Object obj) {
        if (obj instanceof C0292f) {
            C0292f c0292f = (C0292f) obj;
            if (this.f4015b.equals(c0292f.f4015b) && this.f4016c.equals(c0292f.f4016c)) {
                return true;
            }
        }
        return false;
    }

    @Override // C6.f
    public final int hashCode() {
        return this.f4016c.hashCode() + (this.f4015b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f4015b + ", signature=" + this.f4016c + '}';
    }
}
