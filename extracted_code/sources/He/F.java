package He;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final String f6332a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6333b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6334c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f6335d;

    public F(String str, int i10, int i11, boolean z5) {
        this.f6332a = str;
        this.f6333b = i10;
        this.f6334c = i11;
        this.f6335d = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f6 = (F) obj;
        return Intrinsics.areEqual(this.f6332a, f6.f6332a) && this.f6333b == f6.f6333b && this.f6334c == f6.f6334c && this.f6335d == f6.f6335d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f6335d) + A.B.e(this.f6334c, A.B.e(this.f6333b, this.f6332a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails(processName=");
        sb2.append(this.f6332a);
        sb2.append(", pid=");
        sb2.append(this.f6333b);
        sb2.append(", importance=");
        sb2.append(this.f6334c);
        sb2.append(", isDefaultProcess=");
        return AbstractC0032a.h(sb2, this.f6335d, ')');
    }
}
