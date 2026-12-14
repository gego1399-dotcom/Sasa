package D2;

import z2.InterfaceC5374C;

/* loaded from: classes3.dex */
public final class c implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final int f3163a;

    public c(int i10) {
        this.f3163a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f3163a == ((c) obj).f3163a;
    }

    public final int hashCode() {
        return this.f3163a;
    }

    public final String toString() {
        return "Mp4AlternateGroup: " + this.f3163a;
    }
}
