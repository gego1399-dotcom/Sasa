package ak;

import kotlin.jvm.internal.Intrinsics;
import xj.C5222f;

/* loaded from: classes4.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f20034a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f20035b;

    public i0(String str, boolean z5) {
        this.f20034a = str;
        this.f20035b = z5;
    }

    public Integer a(i0 visibility) {
        Intrinsics.d(visibility, "visibility");
        C5222f c5222f = h0.f20033a;
        if (this == visibility) {
            return 0;
        }
        C5222f c5222f2 = h0.f20033a;
        Integer num = (Integer) c5222f2.get(this);
        Integer num2 = (Integer) c5222f2.get(visibility);
        if (num == null || num2 == null || Intrinsics.areEqual(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    public String b() {
        return this.f20034a;
    }

    public i0 c() {
        return this;
    }

    public final String toString() {
        return b();
    }
}
