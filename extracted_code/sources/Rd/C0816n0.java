package Rd;

import java.util.List;

/* renamed from: Rd.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0816n0 extends P0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f14237a;

    public C0816n0(List list) {
        this.f14237a = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof P0)) {
            return false;
        }
        return this.f14237a.equals(((C0816n0) ((P0) obj)).f14237a);
    }

    public final int hashCode() {
        return this.f14237a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f14237a + "}";
    }
}
