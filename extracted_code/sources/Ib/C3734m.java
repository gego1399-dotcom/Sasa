package ib;

import java.util.ArrayList;

/* renamed from: ib.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3734m extends AbstractC3745x {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f47086a;

    public C3734m(ArrayList arrayList) {
        this.f47086a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3745x)) {
            return false;
        }
        return this.f47086a.equals(((C3734m) ((AbstractC3745x) obj)).f47086a);
    }

    public final int hashCode() {
        return this.f47086a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f47086a + "}";
    }
}
