package a1;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: a1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1101a {

    /* renamed from: a, reason: collision with root package name */
    public final String f19614a;

    /* renamed from: b, reason: collision with root package name */
    public final kotlin.e f19615b;

    public C1101a(String str, kotlin.e eVar) {
        this.f19614a = str;
        this.f19615b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1101a)) {
            return false;
        }
        C1101a c1101a = (C1101a) obj;
        return Intrinsics.areEqual(this.f19614a, c1101a.f19614a) && Intrinsics.areEqual(this.f19615b, c1101a.f19615b);
    }

    public final int hashCode() {
        String str = this.f19614a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        kotlin.e eVar = this.f19615b;
        return hashCode + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f19614a + ", action=" + this.f19615b + ')';
    }
}
