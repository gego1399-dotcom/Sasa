package T0;

import Fi.AbstractC0388m;
import java.text.BreakIterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: T0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0893b extends AbstractC0388m {

    /* renamed from: f, reason: collision with root package name */
    public static C0893b f15355f;

    /* renamed from: g, reason: collision with root package name */
    public static C0893b f15356g;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f15357d;

    /* renamed from: e, reason: collision with root package name */
    public BreakIterator f15358e;

    @Override // Fi.AbstractC0388m
    public final int[] h(int i10) {
        switch (this.f15357d) {
            case 0:
                int length = m().length();
                if (length <= 0 || i10 >= length) {
                    return null;
                }
                if (i10 < 0) {
                    i10 = 0;
                }
                do {
                    BreakIterator breakIterator = this.f15358e;
                    if (breakIterator == null) {
                        Intrinsics.k("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i10)) {
                        BreakIterator breakIterator2 = this.f15358e;
                        if (breakIterator2 == null) {
                            Intrinsics.k("impl");
                            throw null;
                        }
                        int following = breakIterator2.following(i10);
                        if (following == -1) {
                            return null;
                        }
                        return l(i10, following);
                    }
                    BreakIterator breakIterator3 = this.f15358e;
                    if (breakIterator3 == null) {
                        Intrinsics.k("impl");
                        throw null;
                    }
                    i10 = breakIterator3.following(i10);
                } while (i10 != -1);
                return null;
            default:
                if (m().length() <= 0 || i10 >= m().length()) {
                    return null;
                }
                if (i10 < 0) {
                    i10 = 0;
                }
                while (!w(i10) && (!w(i10) || (i10 != 0 && w(i10 - 1)))) {
                    BreakIterator breakIterator4 = this.f15358e;
                    if (breakIterator4 == null) {
                        Intrinsics.k("impl");
                        throw null;
                    }
                    i10 = breakIterator4.following(i10);
                    if (i10 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = this.f15358e;
                if (breakIterator5 == null) {
                    Intrinsics.k("impl");
                    throw null;
                }
                int following2 = breakIterator5.following(i10);
                if (following2 == -1 || !v(following2)) {
                    return null;
                }
                return l(i10, following2);
        }
    }

    @Override // Fi.AbstractC0388m
    public final int[] r(int i10) {
        switch (this.f15357d) {
            case 0:
                int length = m().length();
                if (length <= 0 || i10 <= 0) {
                    return null;
                }
                if (i10 > length) {
                    i10 = length;
                }
                do {
                    BreakIterator breakIterator = this.f15358e;
                    if (breakIterator == null) {
                        Intrinsics.k("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i10)) {
                        BreakIterator breakIterator2 = this.f15358e;
                        if (breakIterator2 == null) {
                            Intrinsics.k("impl");
                            throw null;
                        }
                        int preceding = breakIterator2.preceding(i10);
                        if (preceding == -1) {
                            return null;
                        }
                        return l(preceding, i10);
                    }
                    BreakIterator breakIterator3 = this.f15358e;
                    if (breakIterator3 == null) {
                        Intrinsics.k("impl");
                        throw null;
                    }
                    i10 = breakIterator3.preceding(i10);
                } while (i10 != -1);
                return null;
            default:
                int length2 = m().length();
                if (length2 <= 0 || i10 <= 0) {
                    return null;
                }
                if (i10 > length2) {
                    i10 = length2;
                }
                while (i10 > 0 && !w(i10 - 1) && !v(i10)) {
                    BreakIterator breakIterator4 = this.f15358e;
                    if (breakIterator4 == null) {
                        Intrinsics.k("impl");
                        throw null;
                    }
                    i10 = breakIterator4.preceding(i10);
                    if (i10 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = this.f15358e;
                if (breakIterator5 == null) {
                    Intrinsics.k("impl");
                    throw null;
                }
                int preceding2 = breakIterator5.preceding(i10);
                if (preceding2 == -1 || !w(preceding2)) {
                    return null;
                }
                if (preceding2 == 0 || !w(preceding2 - 1)) {
                    return l(preceding2, i10);
                }
                return null;
        }
    }

    public final void u(String str) {
        switch (this.f15357d) {
            case 0:
                this.f5235b = str;
                BreakIterator breakIterator = this.f15358e;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    Intrinsics.k("impl");
                    throw null;
                }
            default:
                this.f5235b = str;
                BreakIterator breakIterator2 = this.f15358e;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    Intrinsics.k("impl");
                    throw null;
                }
        }
    }

    public boolean v(int i10) {
        if (i10 <= 0 || !w(i10 - 1)) {
            return false;
        }
        return i10 == m().length() || !w(i10);
    }

    public boolean w(int i10) {
        if (i10 < 0 || i10 >= m().length()) {
            return false;
        }
        return Character.isLetterOrDigit(m().codePointAt(i10));
    }
}
