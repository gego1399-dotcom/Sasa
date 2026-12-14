package ph;

import A.B;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int f53996a;

    /* renamed from: b, reason: collision with root package name */
    public int f53997b;

    /* renamed from: c, reason: collision with root package name */
    public int f53998c;

    /* renamed from: d, reason: collision with root package name */
    public c f53999d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f53996a == dVar.f53996a && this.f53997b == dVar.f53997b && this.f53998c == dVar.f53998c && this.f53999d == dVar.f53999d;
    }

    public final int hashCode() {
        return this.f53999d.hashCode() + B.e(this.f53998c, B.e(this.f53997b, Integer.hashCode(this.f53996a) * 31, 31), 31);
    }

    public final String toString() {
        return "RecordingConfig(sampleRate=" + this.f53996a + ", channels=" + this.f53997b + ", bufferSize=" + this.f53998c + ", audioQuality=" + this.f53999d + ')';
    }
}
