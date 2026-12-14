package il;

import dl.H0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final Aj.k f47262a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f47263b;

    /* renamed from: c, reason: collision with root package name */
    public final H0[] f47264c;

    /* renamed from: d, reason: collision with root package name */
    public int f47265d;

    public y(int i10, Aj.k kVar) {
        this.f47262a = kVar;
        this.f47263b = new Object[i10];
        this.f47264c = new H0[i10];
    }

    public final void a(H0 h02, Object obj) {
        int i10 = this.f47265d;
        this.f47263b[i10] = obj;
        this.f47265d = i10 + 1;
        Intrinsics.b(h02, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        this.f47264c[i10] = h02;
    }

    public final void b(Aj.k kVar) {
        H0[] h0Arr = this.f47264c;
        int length = h0Arr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            H0 h02 = h0Arr[length];
            Intrinsics.checkNotNull(h02);
            h02.m(this.f47263b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}
