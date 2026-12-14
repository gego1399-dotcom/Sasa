package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: wl.v, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5172v extends AbstractC5163m0 {

    /* renamed from: a, reason: collision with root package name */
    public double[] f57250a;

    /* renamed from: b, reason: collision with root package name */
    public int f57251b;

    @Override // wl.AbstractC5163m0
    public final Object a() {
        double[] copyOf = Arrays.copyOf(this.f57250a, this.f57251b);
        Intrinsics.c(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // wl.AbstractC5163m0
    public final void b(int i10) {
        double[] dArr = this.f57250a;
        if (dArr.length < i10) {
            int length = dArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            double[] copyOf = Arrays.copyOf(dArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57250a = copyOf;
        }
    }

    @Override // wl.AbstractC5163m0
    public final int d() {
        return this.f57251b;
    }
}
