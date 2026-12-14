package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: wl.C, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5130C extends AbstractC5163m0 {

    /* renamed from: a, reason: collision with root package name */
    public float[] f57135a;

    /* renamed from: b, reason: collision with root package name */
    public int f57136b;

    @Override // wl.AbstractC5163m0
    public final Object a() {
        float[] copyOf = Arrays.copyOf(this.f57135a, this.f57136b);
        Intrinsics.c(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // wl.AbstractC5163m0
    public final void b(int i10) {
        float[] fArr = this.f57135a;
        if (fArr.length < i10) {
            int length = fArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            float[] copyOf = Arrays.copyOf(fArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57135a = copyOf;
        }
    }

    @Override // wl.AbstractC5163m0
    public final int d() {
        return this.f57136b;
    }
}
