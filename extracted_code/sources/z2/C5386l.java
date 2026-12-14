package z2;

import android.util.SparseBooleanArray;

/* renamed from: z2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5386l {

    /* renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f58900a;

    public C5386l(SparseBooleanArray sparseBooleanArray) {
        this.f58900a = sparseBooleanArray;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5386l) {
            return this.f58900a.equals(((C5386l) obj).f58900a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f58900a.hashCode();
    }
}
