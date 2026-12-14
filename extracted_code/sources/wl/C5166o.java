package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: wl.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5166o extends AbstractC5163m0 {

    /* renamed from: a, reason: collision with root package name */
    public char[] f57233a;

    /* renamed from: b, reason: collision with root package name */
    public int f57234b;

    @Override // wl.AbstractC5163m0
    public final Object a() {
        char[] copyOf = Arrays.copyOf(this.f57233a, this.f57234b);
        Intrinsics.c(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // wl.AbstractC5163m0
    public final void b(int i10) {
        char[] cArr = this.f57233a;
        if (cArr.length < i10) {
            int length = cArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            char[] copyOf = Arrays.copyOf(cArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57233a = copyOf;
        }
    }

    @Override // wl.AbstractC5163m0
    public final int d() {
        return this.f57234b;
    }
}
