package z2;

/* loaded from: classes.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public final long f58953a;

    static {
        new r(new C5391q());
        C2.P.L(0);
        C2.P.L(1);
        C2.P.L(2);
        C2.P.L(3);
        C2.P.L(4);
        C2.P.L(5);
        C2.P.L(6);
        C2.P.L(7);
    }

    public r(C5391q c5391q) {
        String str = C2.P.f2293a;
        this.f58953a = c5391q.f58952a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && this.f58953a == ((r) obj).f58953a;
    }

    public final int hashCode() {
        long j10 = this.f58953a;
        return ((((int) 0) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 923521;
    }
}
