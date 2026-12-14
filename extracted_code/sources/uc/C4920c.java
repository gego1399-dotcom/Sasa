package uc;

import B.Z0;
import com.google.android.gms.common.internal.Objects;

/* renamed from: uc.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4920c implements Fb.b {

    /* renamed from: a, reason: collision with root package name */
    public final int f55461a;

    public C4920c(Z0 z02) {
        this.f55461a = z02.f1104a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4920c) || !Objects.equal(Integer.valueOf(this.f55461a), Integer.valueOf(((C4920c) obj).f55461a)) || !Objects.equal(1, 1) || !Objects.equal(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return Objects.equal(bool, bool);
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f55461a), 1, null, Boolean.TRUE);
    }
}
