package w0;

import S0.AbstractC0880o;

/* loaded from: classes3.dex */
public abstract class g {
    public static final boolean a(f fVar, long j10) {
        if (!fVar.f54998a.n) {
            return false;
        }
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) AbstractC0880o.g(fVar).f20938E.f14817d;
        if (!aVar.f21001R.n) {
            return false;
        }
        long O6 = aVar.O(0L);
        float intBitsToFloat = Float.intBitsToFloat((int) (O6 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (O6 & 4294967295L));
        long j11 = fVar.f56916q;
        float f6 = ((int) (j11 >> 32)) + intBitsToFloat;
        float f10 = ((int) (j11 & 4294967295L)) + intBitsToFloat2;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j10 >> 32));
        if (intBitsToFloat > intBitsToFloat3 || intBitsToFloat3 > f6) {
            return false;
        }
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return intBitsToFloat2 <= intBitsToFloat4 && intBitsToFloat4 <= f10;
    }
}
