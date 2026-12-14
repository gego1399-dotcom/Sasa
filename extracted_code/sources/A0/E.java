package A0;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class E extends O {

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f227c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f228d;

    /* renamed from: e, reason: collision with root package name */
    public final long f229e;

    /* renamed from: f, reason: collision with root package name */
    public final long f230f;

    /* renamed from: g, reason: collision with root package name */
    public final int f231g;

    public E(ArrayList arrayList, ArrayList arrayList2, long j10, long j11, int i10) {
        this.f227c = arrayList;
        this.f228d = arrayList2;
        this.f229e = j10;
        this.f230f = j11;
        this.f231g = i10;
    }

    @Override // A0.O
    public final Shader b(long j10) {
        long j11 = this.f229e;
        int i10 = (int) (j11 >> 32);
        if (Float.intBitsToFloat(i10) == Float.POSITIVE_INFINITY) {
            i10 = (int) (j10 >> 32);
        }
        float intBitsToFloat = Float.intBitsToFloat(i10);
        int i11 = (int) (j11 & 4294967295L);
        if (Float.intBitsToFloat(i11) == Float.POSITIVE_INFINITY) {
            i11 = (int) (j10 & 4294967295L);
        }
        float intBitsToFloat2 = Float.intBitsToFloat(i11);
        long j12 = this.f230f;
        int i12 = (int) (j12 >> 32);
        if (Float.intBitsToFloat(i12) == Float.POSITIVE_INFINITY) {
            i12 = (int) (j10 >> 32);
        }
        float intBitsToFloat3 = Float.intBitsToFloat(i12);
        int i13 = (int) (j12 & 4294967295L);
        if (Float.intBitsToFloat(i13) == Float.POSITIVE_INFINITY) {
            i13 = (int) (j10 & 4294967295L);
        }
        float intBitsToFloat4 = Float.intBitsToFloat(i13);
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L);
        ArrayList arrayList = this.f227c;
        ArrayList arrayList2 = this.f228d;
        M.D(arrayList, arrayList2);
        return new LinearGradient(Float.intBitsToFloat((int) (floatToRawIntBits >> 32)), Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)), Float.intBitsToFloat((int) (floatToRawIntBits2 >> 32)), Float.intBitsToFloat((int) (floatToRawIntBits2 & 4294967295L)), M.r(arrayList), CollectionsKt.D0(arrayList2), M.x(this.f231g));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return Intrinsics.areEqual(this.f227c, e10.f227c) && Intrinsics.areEqual(this.f228d, e10.f228d) && C5364b.b(this.f229e, e10.f229e) && C5364b.b(this.f230f, e10.f230f) && this.f231g == e10.f231g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f231g) + A.B.f(A.B.f((this.f228d.hashCode() + (this.f227c.hashCode() * 31)) * 31, 31, this.f229e), 31, this.f230f);
    }

    public final String toString() {
        String str;
        long j10 = this.f229e;
        String str2 = "";
        if (((((j10 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str = "start=" + ((Object) C5364b.h(j10)) + ", ";
        } else {
            str = "";
        }
        long j11 = this.f230f;
        if (((((j11 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) == 0) {
            str2 = "end=" + ((Object) C5364b.h(j11)) + ", ";
        }
        StringBuilder sb2 = new StringBuilder("LinearGradient(colors=");
        sb2.append(this.f227c);
        sb2.append(", stops=");
        sb2.append(this.f228d);
        sb2.append(", ");
        sb2.append(str);
        sb2.append(str2);
        sb2.append("tileMode=");
        int i10 = this.f231g;
        sb2.append((Object) (i10 == 0 ? "Clamp" : i10 == 1 ? "Repeated" : i10 == 2 ? "Mirror" : i10 == 3 ? "Decal" : "Unknown"));
        sb2.append(')');
        return sb2.toString();
    }
}
