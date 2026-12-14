package m9;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f51731a;

    /* renamed from: b, reason: collision with root package name */
    public final String f51732b;

    public j(boolean z5, String str) {
        this.f51731a = z5;
        this.f51732b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f51731a == jVar.f51731a && Intrinsics.areEqual(this.f51732b, jVar.f51732b);
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f51731a) * 31;
        String str = this.f51732b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "StoredCardConsentResult(proceed=" + this.f51731a + ", consumerAuthorization=" + this.f51732b + ")";
    }

    public j() {
        this.f51731a = false;
        this.f51732b = null;
    }
}
