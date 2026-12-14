package L;

import h0.H0;
import h0.InterfaceC3475b0;
import h0.O0;
import h0.W;

/* loaded from: classes3.dex */
public final class t implements O0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3475b0 f9498a;

    /* renamed from: b, reason: collision with root package name */
    public int f9499b;

    public t(int i10) {
        int i11 = (i10 / 30) * 30;
        this.f9498a = androidx.compose.runtime.d.i(androidx.room.I.U1(Math.max(i11 - 100, 0), i11 + 130), W.f45776f);
        this.f9499b = i10;
    }

    @Override // h0.O0
    public final Object getValue() {
        return (Qj.g) ((H0) this.f9498a).getValue();
    }
}
