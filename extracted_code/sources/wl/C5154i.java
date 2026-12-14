package wl;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: wl.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5154i extends AbstractC5163m0 {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f57207a;

    /* renamed from: b, reason: collision with root package name */
    public int f57208b;

    @Override // wl.AbstractC5163m0
    public final Object a() {
        byte[] copyOf = Arrays.copyOf(this.f57207a, this.f57208b);
        Intrinsics.c(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // wl.AbstractC5163m0
    public final void b(int i10) {
        byte[] bArr = this.f57207a;
        if (bArr.length < i10) {
            int length = bArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57207a = copyOf;
        }
    }

    @Override // wl.AbstractC5163m0
    public final int d() {
        return this.f57208b;
    }
}
