package C6;

import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class i implements f {

    /* renamed from: b, reason: collision with root package name */
    public final Y6.d f2631b = new Y6.d(0);

    @Override // C6.f
    public final void b(MessageDigest messageDigest) {
        int i10 = 0;
        while (true) {
            Y6.d dVar = this.f2631b;
            if (i10 >= dVar.f57902c) {
                return;
            }
            ((h) dVar.f(i10)).c(dVar.j(i10), messageDigest);
            i10++;
        }
    }

    public final Object c(h hVar) {
        Y6.d dVar = this.f2631b;
        return dVar.containsKey(hVar) ? dVar.get(hVar) : hVar.a();
    }

    @Override // C6.f
    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f2631b.equals(((i) obj).f2631b);
        }
        return false;
    }

    @Override // C6.f
    public final int hashCode() {
        return this.f2631b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f2631b + '}';
    }
}
