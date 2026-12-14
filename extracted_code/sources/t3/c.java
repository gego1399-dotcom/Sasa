package t3;

import jc.g;
import z2.InterfaceC5374C;

/* loaded from: classes.dex */
public final class c implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final long f55099a;

    public c(long j10) {
        this.f55099a = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && c.class == obj.getClass() && this.f55099a == ((c) obj).f55099a;
    }

    public final int hashCode() {
        return g.E(this.f55099a) + 527;
    }

    public final String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.f55099a;
    }
}
