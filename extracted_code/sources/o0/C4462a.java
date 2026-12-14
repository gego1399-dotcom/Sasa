package o0;

import j0.f;

/* renamed from: o0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4462a {

    /* renamed from: a, reason: collision with root package name */
    public int f53317a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4462a) && this.f53317a == ((C4462a) obj).f53317a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f53317a);
    }

    public final String toString() {
        return f.j(new StringBuilder("DeltaCounter(count="), this.f53317a, ')');
    }
}
