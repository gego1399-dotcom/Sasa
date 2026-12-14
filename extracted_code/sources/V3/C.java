package V3;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class C implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final E f16566a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f16567b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16568c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16569d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16570e;

    public C(E e10, Bundle bundle, boolean z5, int i10, boolean z6) {
        this.f16566a = e10;
        this.f16567b = bundle;
        this.f16568c = z5;
        this.f16569d = i10;
        this.f16570e = z6;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C other) {
        Intrinsics.d(other, "other");
        boolean z5 = other.f16570e;
        boolean z6 = other.f16568c;
        Bundle bundle = other.f16567b;
        boolean z10 = this.f16568c;
        if (z10 && !z6) {
            return 1;
        }
        if (!z10 && z6) {
            return -1;
        }
        int i10 = this.f16569d - other.f16569d;
        if (i10 > 0) {
            return 1;
        }
        if (i10 < 0) {
            return -1;
        }
        Bundle bundle2 = this.f16567b;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size();
            Intrinsics.checkNotNull(bundle);
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z11 = this.f16570e;
        if (!z11 || z5) {
            return (z11 || !z5) ? 0 : -1;
        }
        return 1;
    }
}
