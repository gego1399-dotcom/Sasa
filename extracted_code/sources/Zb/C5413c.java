package zb;

import com.google.android.gms.common.internal.Objects;
import rk.C4745q;

/* renamed from: zb.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5413c implements Fb.b {

    /* renamed from: c, reason: collision with root package name */
    public static final C5413c f59140c;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f59141a;

    /* renamed from: b, reason: collision with root package name */
    public final String f59142b;

    static {
        C4745q c4745q = new C4745q(7);
        c4745q.f54677c = Boolean.FALSE;
        f59140c = new C5413c(c4745q);
    }

    public C5413c(C4745q c4745q) {
        this.f59141a = ((Boolean) c4745q.f54677c).booleanValue();
        this.f59142b = (String) c4745q.f54676b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5413c)) {
            return false;
        }
        C5413c c5413c = (C5413c) obj;
        return Objects.equal(null, null) && this.f59141a == c5413c.f59141a && Objects.equal(this.f59142b, c5413c.f59142b);
    }

    public final int hashCode() {
        return Objects.hashCode(null, Boolean.valueOf(this.f59141a), this.f59142b);
    }
}
