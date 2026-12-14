package Rd;

/* loaded from: classes.dex */
public final class Q extends Q0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f14040a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14041b;

    /* renamed from: c, reason: collision with root package name */
    public final K0 f14042c;

    /* renamed from: d, reason: collision with root package name */
    public final L0 f14043d;

    /* renamed from: e, reason: collision with root package name */
    public final M0 f14044e;

    /* renamed from: f, reason: collision with root package name */
    public final P0 f14045f;

    public Q(long j10, String str, K0 k02, L0 l02, M0 m02, P0 p02) {
        this.f14040a = j10;
        this.f14041b = str;
        this.f14042c = k02;
        this.f14043d = l02;
        this.f14044e = m02;
        this.f14045f = p02;
    }

    public final boolean equals(Object obj) {
        M0 m02;
        P0 p02;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Q0) {
            Q q5 = (Q) ((Q0) obj);
            P0 p03 = q5.f14045f;
            M0 m03 = q5.f14044e;
            if (this.f14040a == q5.f14040a && this.f14041b.equals(q5.f14041b) && this.f14042c.equals(q5.f14042c) && this.f14043d.equals(q5.f14043d) && ((m02 = this.f14044e) != null ? m02.equals(m03) : m03 == null) && ((p02 = this.f14045f) != null ? p02.equals(p03) : p03 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f14040a;
        int hashCode = (((((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f14041b.hashCode()) * 1000003) ^ this.f14042c.hashCode()) * 1000003) ^ this.f14043d.hashCode()) * 1000003;
        M0 m02 = this.f14044e;
        int hashCode2 = (hashCode ^ (m02 == null ? 0 : m02.hashCode())) * 1000003;
        P0 p02 = this.f14045f;
        return hashCode2 ^ (p02 != null ? p02.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.f14040a + ", type=" + this.f14041b + ", app=" + this.f14042c + ", device=" + this.f14043d + ", log=" + this.f14044e + ", rollouts=" + this.f14045f + "}";
    }
}
