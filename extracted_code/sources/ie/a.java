package Ie;

import Od.i;
import kotlin.jvm.internal.Intrinsics;
import nl.C4452c;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final C4452c f7925a;

    /* renamed from: b, reason: collision with root package name */
    public i f7926b = null;

    public a(C4452c c4452c) {
        this.f7925a = c4452c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f7925a, aVar.f7925a) && Intrinsics.areEqual(this.f7926b, aVar.f7926b);
    }

    public final int hashCode() {
        int hashCode = this.f7925a.hashCode() * 31;
        i iVar = this.f7926b;
        return hashCode + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        return "Dependency(mutex=" + this.f7925a + ", subscriber=" + this.f7926b + ')';
    }
}
