package T0;

import Fi.AbstractC0388m;
import a1.C1117q;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;
import o1.EnumC4473j;
import z0.C5365c;

/* renamed from: T0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0897d extends AbstractC0388m {

    /* renamed from: f, reason: collision with root package name */
    public static C0897d f15366f;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC4473j f15367g = EnumC4473j.f53336b;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC4473j f15368h = EnumC4473j.f53335a;

    /* renamed from: d, reason: collision with root package name */
    public d1.J f15369d;

    /* renamed from: e, reason: collision with root package name */
    public C1117q f15370e;

    @Override // Fi.AbstractC0388m
    public final int[] h(int i10) {
        int i11;
        if (m().length() <= 0 || i10 >= m().length()) {
            return null;
        }
        try {
            C1117q c1117q = this.f15370e;
            if (c1117q == null) {
                Intrinsics.k("node");
                throw null;
            }
            C5365c g8 = c1117q.g();
            int round = Math.round(g8.f58663d - g8.f58661b);
            if (i10 <= 0) {
                i10 = 0;
            }
            d1.J j10 = this.f15369d;
            if (j10 == null) {
                Intrinsics.k("layoutResult");
                throw null;
            }
            int d7 = j10.f41636b.d(i10);
            d1.J j11 = this.f15369d;
            if (j11 == null) {
                Intrinsics.k("layoutResult");
                throw null;
            }
            float f6 = j11.f41636b.f(d7) + round;
            d1.J j12 = this.f15369d;
            if (j12 == null) {
                Intrinsics.k("layoutResult");
                throw null;
            }
            if (j12 == null) {
                Intrinsics.k("layoutResult");
                throw null;
            }
            if (f6 < j12.f41636b.f(r0.f41694f - 1)) {
                d1.J j13 = this.f15369d;
                if (j13 == null) {
                    Intrinsics.k("layoutResult");
                    throw null;
                }
                i11 = j13.f41636b.e(f6);
            } else {
                d1.J j14 = this.f15369d;
                if (j14 == null) {
                    Intrinsics.k("layoutResult");
                    throw null;
                }
                i11 = j14.f41636b.f41694f;
            }
            return l(i10, u(i11 - 1, f15368h) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // Fi.AbstractC0388m
    public final int[] r(int i10) {
        int i11;
        if (m().length() <= 0 || i10 <= 0) {
            return null;
        }
        try {
            C1117q c1117q = this.f15370e;
            if (c1117q == null) {
                Intrinsics.k("node");
                throw null;
            }
            C5365c g8 = c1117q.g();
            int round = Math.round(g8.f58663d - g8.f58661b);
            int length = m().length();
            if (length <= i10) {
                i10 = length;
            }
            d1.J j10 = this.f15369d;
            if (j10 == null) {
                Intrinsics.k("layoutResult");
                throw null;
            }
            int d7 = j10.f41636b.d(i10);
            d1.J j11 = this.f15369d;
            if (j11 == null) {
                Intrinsics.k("layoutResult");
                throw null;
            }
            float f6 = j11.f41636b.f(d7) - round;
            if (f6 > BitmapDescriptorFactory.HUE_RED) {
                d1.J j12 = this.f15369d;
                if (j12 == null) {
                    Intrinsics.k("layoutResult");
                    throw null;
                }
                i11 = j12.f41636b.e(f6);
            } else {
                i11 = 0;
            }
            if (i10 == m().length() && i11 < d7) {
                i11++;
            }
            return l(u(i11, f15367g), i10);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int u(int i10, EnumC4473j enumC4473j) {
        d1.J j10 = this.f15369d;
        if (j10 == null) {
            Intrinsics.k("layoutResult");
            throw null;
        }
        int f6 = j10.f(i10);
        d1.J j11 = this.f15369d;
        if (j11 == null) {
            Intrinsics.k("layoutResult");
            throw null;
        }
        if (enumC4473j != j11.g(f6)) {
            d1.J j12 = this.f15369d;
            if (j12 != null) {
                return j12.f(i10);
            }
            Intrinsics.k("layoutResult");
            throw null;
        }
        if (this.f15369d != null) {
            return r6.f41636b.c(i10, false) - 1;
        }
        Intrinsics.k("layoutResult");
        throw null;
    }
}
