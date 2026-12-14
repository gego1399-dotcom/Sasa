package Qj;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c extends a {
    static {
        new c((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        char c2 = this.f12950a;
        char c4 = this.f12951b;
        if (Intrinsics.e(c2, c4) > 0) {
            c cVar = (c) obj;
            if (Intrinsics.e(cVar.f12950a, cVar.f12951b) > 0) {
                return true;
            }
        }
        c cVar2 = (c) obj;
        return c2 == cVar2.f12950a && c4 == cVar2.f12951b;
    }

    public final int hashCode() {
        char c2 = this.f12950a;
        char c4 = this.f12951b;
        if (Intrinsics.e(c2, c4) > 0) {
            return -1;
        }
        return (c2 * 31) + c4;
    }

    public final String toString() {
        return this.f12950a + ".." + this.f12951b;
    }
}
