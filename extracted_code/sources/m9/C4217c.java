package m9;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: m9.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4217c {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f51708a;

    /* renamed from: b, reason: collision with root package name */
    public final q f51709b;

    public C4217c(boolean z5, q qVar) {
        this.f51708a = z5;
        this.f51709b = qVar;
    }

    public final boolean a() {
        return !this.f51708a && this.f51709b == null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4217c)) {
            return false;
        }
        C4217c c4217c = (C4217c) obj;
        return this.f51708a == c4217c.f51708a && Intrinsics.areEqual(this.f51709b, c4217c.f51709b);
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f51708a) * 31;
        q qVar = this.f51709b;
        return hashCode + (qVar == null ? 0 : qVar.hashCode());
    }

    public final String toString() {
        return "StoredCardAvailability(isExpired=" + this.f51708a + ", reason=" + this.f51709b + ")";
    }
}
