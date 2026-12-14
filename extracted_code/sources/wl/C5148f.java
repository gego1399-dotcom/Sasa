package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: wl.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5148f extends AbstractC5163m0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean[] f57199a;

    /* renamed from: b, reason: collision with root package name */
    public int f57200b;

    @Override // wl.AbstractC5163m0
    public final Object a() {
        boolean[] copyOf = Arrays.copyOf(this.f57199a, this.f57200b);
        Intrinsics.c(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // wl.AbstractC5163m0
    public final void b(int i10) {
        boolean[] zArr = this.f57199a;
        if (zArr.length < i10) {
            int length = zArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            boolean[] copyOf = Arrays.copyOf(zArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57199a = copyOf;
        }
    }

    @Override // wl.AbstractC5163m0
    public final int d() {
        return this.f57200b;
    }
}
