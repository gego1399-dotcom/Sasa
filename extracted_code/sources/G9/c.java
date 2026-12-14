package G9;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f5689a;

    /* renamed from: b, reason: collision with root package name */
    public final d f5690b;

    /* renamed from: c, reason: collision with root package name */
    public final b f5691c;

    public c(String email, d dVar, b bVar) {
        Intrinsics.d(email, "email");
        this.f5689a = email;
        this.f5690b = dVar;
        this.f5691c = bVar;
    }

    public static c a(c cVar, d dVar) {
        String email = cVar.f5689a;
        b bVar = cVar.f5691c;
        cVar.getClass();
        Intrinsics.d(email, "email");
        return new c(email, dVar, bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f5689a, cVar.f5689a) && this.f5690b == cVar.f5690b && Intrinsics.areEqual(this.f5691c, cVar.f5691c);
    }

    public final int hashCode() {
        return this.f5691c.hashCode() + ((this.f5690b.hashCode() + (this.f5689a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "AuthenticationViewState(email=" + this.f5689a + ", viewType=" + this.f5690b + ", style=" + this.f5691c + ")";
    }
}
