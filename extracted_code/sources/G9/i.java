package G9;

import W9.p;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i implements j {

    /* renamed from: a, reason: collision with root package name */
    public final p f5710a;

    /* renamed from: b, reason: collision with root package name */
    public final Z9.c f5711b;

    public i(p pVar, Z9.c cVar) {
        this.f5710a = pVar;
        this.f5711b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.areEqual(this.f5710a, iVar.f5710a) && Intrinsics.areEqual(this.f5711b, iVar.f5711b);
    }

    public final int hashCode() {
        return this.f5711b.hashCode() + (this.f5710a.hashCode() * 31);
    }

    public final String toString() {
        return "Card(cardItem=" + this.f5710a + ", schemeImage=" + this.f5711b + ")";
    }
}
