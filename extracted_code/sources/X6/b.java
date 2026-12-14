package X6;

import C6.f;
import Y6.g;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public final class b implements f {

    /* renamed from: b, reason: collision with root package name */
    public final Object f18309b;

    public b(Object obj) {
        g.c(obj, "Argument must not be null");
        this.f18309b = obj;
    }

    @Override // C6.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.f18309b.toString().getBytes(f.f2625a));
    }

    @Override // C6.f
    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f18309b.equals(((b) obj).f18309b);
        }
        return false;
    }

    @Override // C6.f
    public final int hashCode() {
        return this.f18309b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f18309b + '}';
    }
}
