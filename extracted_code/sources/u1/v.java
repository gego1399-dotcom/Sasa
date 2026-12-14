package u1;

import A.B;
import h0.C;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final int f55371a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f55372b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f55373c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f55374d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f55375e;

    public v(int i10) {
        this((i10 & 1) == 0, w.f55376a, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f55371a == vVar.f55371a && this.f55372b == vVar.f55372b && this.f55373c == vVar.f55373c && this.f55374d == vVar.f55374d && this.f55375e == vVar.f55375e;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + B.h(B.h(B.h(B.h(this.f55371a * 31, 31, this.f55372b), 31, this.f55373c), 31, this.f55374d), 31, this.f55375e);
    }

    public v(boolean z5, w wVar, boolean z6) {
        C c2 = h.f55326a;
        int i10 = !z5 ? 262152 : 262144;
        i10 = wVar == w.f55377b ? i10 | JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE : i10;
        i10 = z6 ? i10 : i10 | 512;
        boolean z10 = wVar == w.f55376a;
        this.f55371a = i10;
        this.f55372b = z10;
        this.f55373c = true;
        this.f55374d = true;
        this.f55375e = true;
    }
}
