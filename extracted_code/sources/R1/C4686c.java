package r1;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;

/* renamed from: r1.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4686c implements InterfaceC4684a {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f54512a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f54513b;

    public C4686c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f54512a = fArr;
        this.f54513b = fArr2;
    }

    @Override // r1.InterfaceC4684a
    public final float a(float f6) {
        return C4430a.c(f6, this.f54513b, this.f54512a);
    }

    @Override // r1.InterfaceC4684a
    public final float b(float f6) {
        return C4430a.c(f6, this.f54512a, this.f54513b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4686c)) {
            return false;
        }
        C4686c c4686c = (C4686c) obj;
        return Arrays.equals(this.f54512a, c4686c.f54512a) && Arrays.equals(this.f54513b, c4686c.f54513b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f54513b) + (Arrays.hashCode(this.f54512a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FontScaleConverter{fromSpValues=");
        String arrays = Arrays.toString(this.f54512a);
        Intrinsics.c(arrays, "toString(...)");
        sb2.append(arrays);
        sb2.append(", toDpValues=");
        String arrays2 = Arrays.toString(this.f54513b);
        Intrinsics.c(arrays2, "toString(...)");
        sb2.append(arrays2);
        sb2.append('}');
        return sb2.toString();
    }
}
