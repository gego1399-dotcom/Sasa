package Z8;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f19155a;

    /* renamed from: b, reason: collision with root package name */
    public final b f19156b;

    public a(String email, b bVar) {
        Intrinsics.d(email, "email");
        this.f19155a = email;
        this.f19156b = bVar;
    }

    public static a a(a aVar, b bVar) {
        String email = aVar.f19155a;
        aVar.getClass();
        Intrinsics.d(email, "email");
        return new a(email, bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f19155a, aVar.f19155a) && this.f19156b == aVar.f19156b;
    }

    public final int hashCode() {
        return this.f19156b.hashCode() + (this.f19155a.hashCode() * 31);
    }

    public final String toString() {
        return "AuthenticationViewState(email=" + this.f19155a + ", viewType=" + this.f19156b + ")";
    }
}
