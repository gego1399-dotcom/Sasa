package t3;

import jc.g;
import z2.InterfaceC5374C;

/* loaded from: classes3.dex */
public final class b implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final long f55094a;

    /* renamed from: b, reason: collision with root package name */
    public final long f55095b;

    /* renamed from: c, reason: collision with root package name */
    public final long f55096c;

    /* renamed from: d, reason: collision with root package name */
    public final long f55097d;

    /* renamed from: e, reason: collision with root package name */
    public final long f55098e;

    public b(long j10, long j11, long j12, long j13, long j14) {
        this.f55094a = j10;
        this.f55095b = j11;
        this.f55096c = j12;
        this.f55097d = j13;
        this.f55098e = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f55094a == bVar.f55094a && this.f55095b == bVar.f55095b && this.f55096c == bVar.f55096c && this.f55097d == bVar.f55097d && this.f55098e == bVar.f55098e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return g.E(this.f55098e) + ((g.E(this.f55097d) + ((g.E(this.f55096c) + ((g.E(this.f55095b) + ((g.E(this.f55094a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f55094a + ", photoSize=" + this.f55095b + ", photoPresentationTimestampUs=" + this.f55096c + ", videoStartPosition=" + this.f55097d + ", videoSize=" + this.f55098e;
    }
}
