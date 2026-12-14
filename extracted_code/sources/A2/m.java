package A2;

import C2.P;
import java.util.Objects;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: e, reason: collision with root package name */
    public static final m f566e = new m(-1, -1, -1);

    /* renamed from: a, reason: collision with root package name */
    public final int f567a;

    /* renamed from: b, reason: collision with root package name */
    public final int f568b;

    /* renamed from: c, reason: collision with root package name */
    public final int f569c;

    /* renamed from: d, reason: collision with root package name */
    public final int f570d;

    public m(int i10, int i11, int i12) {
        this.f567a = i10;
        this.f568b = i11;
        this.f569c = i12;
        this.f570d = P.M(i12) ? P.v(i12) * i11 : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f567a == mVar.f567a && this.f568b == mVar.f568b && this.f569c == mVar.f569c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f567a), Integer.valueOf(this.f568b), Integer.valueOf(this.f569c));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AudioFormat[sampleRate=");
        sb2.append(this.f567a);
        sb2.append(", channelCount=");
        sb2.append(this.f568b);
        sb2.append(", encoding=");
        return j0.f.j(sb2, this.f569c, ']');
    }
}
