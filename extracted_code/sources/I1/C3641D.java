package i1;

import d1.C2836g;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: i1.D, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3641D {

    /* renamed from: a, reason: collision with root package name */
    public final C2836g f46575a;

    /* renamed from: b, reason: collision with root package name */
    public final q f46576b;

    public C3641D(C2836g c2836g, q qVar) {
        this.f46575a = c2836g;
        this.f46576b = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3641D)) {
            return false;
        }
        C3641D c3641d = (C3641D) obj;
        return Intrinsics.areEqual(this.f46575a, c3641d.f46575a) && Intrinsics.areEqual(this.f46576b, c3641d.f46576b);
    }

    public final int hashCode() {
        return this.f46576b.hashCode() + (this.f46575a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f46575a) + ", offsetMapping=" + this.f46576b + ')';
    }
}
