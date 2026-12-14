package T0;

import Fi.AbstractC0388m;
import kotlin.jvm.internal.Intrinsics;
import o1.EnumC4473j;

/* renamed from: T0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0895c extends AbstractC0388m {

    /* renamed from: e, reason: collision with root package name */
    public static C0895c f15362e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC4473j f15363f = EnumC4473j.f53336b;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC4473j f15364g = EnumC4473j.f53335a;

    /* renamed from: d, reason: collision with root package name */
    public d1.J f15365d;

    @Override // Fi.AbstractC0388m
    public final int[] h(int i10) {
        int i11;
        if (m().length() <= 0 || i10 >= m().length()) {
            return null;
        }
        EnumC4473j enumC4473j = f15363f;
        if (i10 < 0) {
            d1.J j10 = this.f15365d;
            if (j10 == null) {
                Intrinsics.k("layoutResult");
                throw null;
            }
            i11 = j10.f41636b.d(0);
        } else {
            d1.J j11 = this.f15365d;
            if (j11 == null) {
                Intrinsics.k("layoutResult");
                throw null;
            }
            int d7 = j11.f41636b.d(i10);
            i11 = u(d7, enumC4473j) == i10 ? d7 : d7 + 1;
        }
        d1.J j12 = this.f15365d;
        if (j12 == null) {
            Intrinsics.k("layoutResult");
            throw null;
        }
        if (i11 >= j12.f41636b.f41694f) {
            return null;
        }
        return l(u(i11, enumC4473j), u(i11, f15364g) + 1);
    }

    @Override // Fi.AbstractC0388m
    public final int[] r(int i10) {
        int i11;
        if (m().length() <= 0 || i10 <= 0) {
            return null;
        }
        int length = m().length();
        EnumC4473j enumC4473j = f15364g;
        if (i10 > length) {
            d1.J j10 = this.f15365d;
            if (j10 == null) {
                Intrinsics.k("layoutResult");
                throw null;
            }
            i11 = j10.f41636b.d(m().length());
        } else {
            d1.J j11 = this.f15365d;
            if (j11 == null) {
                Intrinsics.k("layoutResult");
                throw null;
            }
            int d7 = j11.f41636b.d(i10);
            i11 = u(d7, enumC4473j) + 1 == i10 ? d7 : d7 - 1;
        }
        if (i11 < 0) {
            return null;
        }
        return l(u(i11, f15363f), u(i11, enumC4473j) + 1);
    }

    public final int u(int i10, EnumC4473j enumC4473j) {
        d1.J j10 = this.f15365d;
        if (j10 == null) {
            Intrinsics.k("layoutResult");
            throw null;
        }
        int f6 = j10.f(i10);
        d1.J j11 = this.f15365d;
        if (j11 == null) {
            Intrinsics.k("layoutResult");
            throw null;
        }
        if (enumC4473j != j11.g(f6)) {
            d1.J j12 = this.f15365d;
            if (j12 != null) {
                return j12.f(i10);
            }
            Intrinsics.k("layoutResult");
            throw null;
        }
        if (this.f15365d != null) {
            return r6.f41636b.c(i10, false) - 1;
        }
        Intrinsics.k("layoutResult");
        throw null;
    }
}
