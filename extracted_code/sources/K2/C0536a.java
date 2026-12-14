package K2;

import android.os.Build;
import java.util.Objects;
import java.util.Set;

/* renamed from: K2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0536a {

    /* renamed from: d, reason: collision with root package name */
    public static final C0536a f8964d;

    /* renamed from: a, reason: collision with root package name */
    public final int f8965a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8966b;

    /* renamed from: c, reason: collision with root package name */
    public final hd.S f8967c;

    static {
        C0536a c0536a;
        if (Build.VERSION.SDK_INT >= 33) {
            hd.P p10 = new hd.P(4);
            for (int i10 = 1; i10 <= 10; i10++) {
                p10.b(Integer.valueOf(C2.P.u(i10)));
            }
            c0536a = new C0536a(2, p10.h());
        } else {
            c0536a = new C0536a(2, 10);
        }
        f8964d = c0536a;
    }

    public C0536a(int i10, Set set) {
        this.f8965a = i10;
        hd.S A9 = hd.S.A(set);
        this.f8967c = A9;
        cc.i it = A9.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            i11 = Math.max(i11, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.f8966b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0536a)) {
            return false;
        }
        C0536a c0536a = (C0536a) obj;
        return this.f8965a == c0536a.f8965a && this.f8966b == c0536a.f8966b && Objects.equals(this.f8967c, c0536a.f8967c);
    }

    public final int hashCode() {
        int i10 = ((this.f8965a * 31) + this.f8966b) * 31;
        hd.S s6 = this.f8967c;
        return i10 + (s6 == null ? 0 : s6.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.f8965a + ", maxChannelCount=" + this.f8966b + ", channelMasks=" + this.f8967c + "]";
    }

    public C0536a(int i10, int i11) {
        this.f8965a = i10;
        this.f8966b = i11;
        this.f8967c = null;
    }
}
