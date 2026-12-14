package Z;

import A.B;
import d1.C2836g;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final C2836g f19012a;

    /* renamed from: b, reason: collision with root package name */
    public C2836g f19013b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f19014c = false;

    /* renamed from: d, reason: collision with root package name */
    public d f19015d = null;

    public g(C2836g c2836g, C2836g c2836g2) {
        this.f19012a = c2836g;
        this.f19013b = c2836g2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f19012a, gVar.f19012a) && Intrinsics.areEqual(this.f19013b, gVar.f19013b) && this.f19014c == gVar.f19014c && Intrinsics.areEqual(this.f19015d, gVar.f19015d);
    }

    public final int hashCode() {
        int h6 = B.h((this.f19013b.hashCode() + (this.f19012a.hashCode() * 31)) * 31, 31, this.f19014c);
        d dVar = this.f19015d;
        return h6 + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f19012a) + ", substitution=" + ((Object) this.f19013b) + ", isShowingSubstitution=" + this.f19014c + ", layoutCache=" + this.f19015d + ')';
    }
}
