package A0;

import android.graphics.Shader;
import android.graphics.SweepGradient;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class U extends O {

    /* renamed from: c, reason: collision with root package name */
    public final long f280c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f281d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f282e;

    public U(long j10, ArrayList arrayList, ArrayList arrayList2) {
        this.f280c = j10;
        this.f281d = arrayList;
        this.f282e = arrayList2;
    }

    @Override // A0.O
    public final Shader b(long j10) {
        long floatToRawIntBits;
        long j11 = this.f280c;
        if ((9223372034707292159L & j11) == 9205357640488583168L) {
            floatToRawIntBits = q1.s.e(j10);
        } else {
            int i10 = (int) (j11 >> 32);
            if (Float.intBitsToFloat(i10) == Float.POSITIVE_INFINITY) {
                i10 = (int) (j10 >> 32);
            }
            float intBitsToFloat = Float.intBitsToFloat(i10);
            int i11 = (int) (j11 & 4294967295L);
            float intBitsToFloat2 = Float.intBitsToFloat(i11) == Float.POSITIVE_INFINITY ? Float.intBitsToFloat((int) (j10 & 4294967295L)) : Float.intBitsToFloat(i11);
            floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        }
        ArrayList arrayList = this.f281d;
        ArrayList arrayList2 = this.f282e;
        M.D(arrayList, arrayList2);
        return new SweepGradient(Float.intBitsToFloat((int) (floatToRawIntBits >> 32)), Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)), M.r(arrayList), CollectionsKt.D0(arrayList2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u = (U) obj;
        return C5364b.b(this.f280c, u.f280c) && Intrinsics.areEqual(this.f281d, u.f281d) && Intrinsics.areEqual(this.f282e, u.f282e);
    }

    public final int hashCode() {
        return this.f282e.hashCode() + ((this.f281d.hashCode() + (Long.hashCode(this.f280c) * 31)) * 31);
    }

    public final String toString() {
        String str;
        long j10 = this.f280c;
        if ((9223372034707292159L & j10) != 9205357640488583168L) {
            str = "center=" + ((Object) C5364b.h(j10)) + ", ";
        } else {
            str = "";
        }
        StringBuilder v10 = Rh.C.v("SweepGradient(", str, "colors=");
        v10.append(this.f281d);
        v10.append(", stops=");
        v10.append(this.f282e);
        v10.append(')');
        return v10.toString();
    }
}
