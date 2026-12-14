package D;

import android.widget.Magnifier;

/* loaded from: classes3.dex */
public final class s0 extends q0 {
    @Override // D.q0, D.o0
    public final void a(long j10, long j11) {
        if (!Float.isNaN(Float.NaN)) {
            ((Magnifier) this.f2983a).setZoom(Float.NaN);
        }
        if ((9223372034707292159L & j11) != 9205357640488583168L) {
            ((Magnifier) this.f2983a).show(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)));
        } else {
            ((Magnifier) this.f2983a).show(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        }
    }
}
