package yd;

import java.util.Objects;
import od.AbstractC4497b;
import od.C4501f;

/* renamed from: yd.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5341b {

    /* renamed from: a, reason: collision with root package name */
    public final C4501f f58519a;

    /* renamed from: b, reason: collision with root package name */
    public final int f58520b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC4497b f58521c;

    public C5341b(C4501f c4501f, int i10, AbstractC4497b abstractC4497b) {
        this.f58519a = c4501f;
        this.f58520b = i10;
        this.f58521c = abstractC4497b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5341b)) {
            return false;
        }
        C5341b c5341b = (C5341b) obj;
        return this.f58519a == c5341b.f58519a && this.f58520b == c5341b.f58520b && this.f58521c.equals(c5341b.f58521c);
    }

    public final int hashCode() {
        return Objects.hash(this.f58519a, Integer.valueOf(this.f58520b), Integer.valueOf(this.f58521c.hashCode()));
    }

    public final String toString() {
        return String.format("(status=%s, keyId=%s, parameters='%s')", this.f58519a, Integer.valueOf(this.f58520b), this.f58521c);
    }
}
