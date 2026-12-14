package Z8;

import b9.C1483C;
import h1.AbstractC3533l;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f19160a;

    /* renamed from: b, reason: collision with root package name */
    public final C1483C f19161b;

    /* renamed from: c, reason: collision with root package name */
    public final C1483C f19162c;

    /* renamed from: d, reason: collision with root package name */
    public final C1483C f19163d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f19164e;

    public c(String email, C1483C c1483c, C1483C c1483c2, C1483C c1483c3, boolean z5) {
        Intrinsics.d(email, "email");
        this.f19160a = email;
        this.f19161b = c1483c;
        this.f19162c = c1483c2;
        this.f19163d = c1483c3;
        this.f19164e = z5;
    }

    public static c a(c cVar, boolean z5) {
        String email = cVar.f19160a;
        C1483C c1483c = cVar.f19161b;
        C1483C c1483c2 = cVar.f19162c;
        C1483C c1483c3 = cVar.f19163d;
        cVar.getClass();
        Intrinsics.d(email, "email");
        return new c(email, c1483c, c1483c2, c1483c3, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f19160a, cVar.f19160a) && Intrinsics.areEqual(this.f19161b, cVar.f19161b) && Intrinsics.areEqual(this.f19162c, cVar.f19162c) && Intrinsics.areEqual(this.f19163d, cVar.f19163d) && this.f19164e == cVar.f19164e;
    }

    public final int hashCode() {
        int hashCode = this.f19160a.hashCode() * 31;
        C1483C c1483c = this.f19161b;
        int hashCode2 = (hashCode + (c1483c == null ? 0 : c1483c.hashCode())) * 31;
        C1483C c1483c2 = this.f19162c;
        int hashCode3 = (hashCode2 + (c1483c2 == null ? 0 : c1483c2.hashCode())) * 31;
        C1483C c1483c3 = this.f19163d;
        return Boolean.hashCode(this.f19164e) + ((hashCode3 + (c1483c3 != null ? c1483c3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChallengeViewState(email=");
        sb2.append(this.f19160a);
        sb2.append(", whatsappHint=");
        sb2.append(this.f19161b);
        sb2.append(", emailHint=");
        sb2.append(this.f19162c);
        sb2.append(", phoneHint=");
        sb2.append(this.f19163d);
        sb2.append(", isLoading=");
        return AbstractC3533l.l(sb2, this.f19164e, ")");
    }
}
