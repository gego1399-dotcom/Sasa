package A0;

import A.AbstractC0032a;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import z0.C5364b;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class K extends O {

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f238c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f239d;

    /* renamed from: e, reason: collision with root package name */
    public final long f240e;

    /* renamed from: f, reason: collision with root package name */
    public final float f241f;

    /* renamed from: g, reason: collision with root package name */
    public final int f242g;

    public K(ArrayList arrayList, ArrayList arrayList2, long j10, float f6, int i10) {
        this.f238c = arrayList;
        this.f239d = arrayList2;
        this.f240e = j10;
        this.f241f = f6;
        this.f242g = i10;
    }

    @Override // A0.O
    public final Shader b(long j10) {
        float intBitsToFloat;
        float intBitsToFloat2;
        long j11 = this.f240e;
        if ((9223372034707292159L & j11) == 9205357640488583168L) {
            long e10 = q1.s.e(j10);
            intBitsToFloat = Float.intBitsToFloat((int) (e10 >> 32));
            intBitsToFloat2 = Float.intBitsToFloat((int) (e10 & 4294967295L));
        } else {
            int i10 = (int) (j11 >> 32);
            if (Float.intBitsToFloat(i10) == Float.POSITIVE_INFINITY) {
                i10 = (int) (j10 >> 32);
            }
            intBitsToFloat = Float.intBitsToFloat(i10);
            int i11 = (int) (j11 & 4294967295L);
            if (Float.intBitsToFloat(i11) == Float.POSITIVE_INFINITY) {
                i11 = (int) (j10 & 4294967295L);
            }
            intBitsToFloat2 = Float.intBitsToFloat(i11);
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        float f6 = this.f241f;
        if (f6 == Float.POSITIVE_INFINITY) {
            f6 = C5367e.c(j10) / 2;
        }
        float f10 = f6;
        ArrayList arrayList = this.f238c;
        ArrayList arrayList2 = this.f239d;
        M.D(arrayList, arrayList2);
        return new RadialGradient(Float.intBitsToFloat((int) (floatToRawIntBits >> 32)), Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)), f10, M.r(arrayList), CollectionsKt.D0(arrayList2), M.x(this.f242g));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k10 = (K) obj;
        return Intrinsics.areEqual(this.f238c, k10.f238c) && Intrinsics.areEqual(this.f239d, k10.f239d) && C5364b.b(this.f240e, k10.f240e) && this.f241f == k10.f241f && this.f242g == k10.f242g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f242g) + AbstractC0032a.c(this.f241f, A.B.f((this.f239d.hashCode() + (this.f238c.hashCode() * 31)) * 31, 31, this.f240e), 31);
    }

    public final String toString() {
        String str;
        long j10 = this.f240e;
        String str2 = "";
        if ((9223372034707292159L & j10) != 9205357640488583168L) {
            str = "center=" + ((Object) C5364b.h(j10)) + ", ";
        } else {
            str = "";
        }
        float f6 = this.f241f;
        if ((Float.floatToRawIntBits(f6) & Integer.MAX_VALUE) < 2139095040) {
            str2 = "radius=" + f6 + ", ";
        }
        StringBuilder sb2 = new StringBuilder("RadialGradient(colors=");
        sb2.append(this.f238c);
        sb2.append(", stops=");
        sb2.append(this.f239d);
        sb2.append(", ");
        sb2.append(str);
        sb2.append(str2);
        sb2.append("tileMode=");
        int i10 = this.f242g;
        sb2.append((Object) (i10 == 0 ? "Clamp" : i10 == 1 ? "Repeated" : i10 == 2 ? "Mirror" : i10 == 3 ? "Decal" : "Unknown"));
        sb2.append(')');
        return sb2.toString();
    }
}
