package ji;

import C2.P;
import I2.I;
import android.content.Context;
import c3.InterfaceC1549B;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.crypto.tink.shaded.protobuf.AbstractC2606a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import hd.J;
import hd.l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import nc.C4384g0;
import nc.C4390i0;
import nc.InterfaceC4409p0;
import nc.S;
import z2.C5398y;
import z2.M;
import z2.Q;

/* loaded from: classes.dex */
public abstract class y implements InterfaceC4409p0, M {

    /* renamed from: b, reason: collision with root package name */
    public final Object f50144b;

    public /* synthetic */ y(Object obj) {
        this.f50144b = obj;
    }

    public abstract void A(AbstractC2606a abstractC2606a);

    public void B() {
        C4384g0 c4384g0 = ((C4390i0) this.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.B();
    }

    @Override // nc.InterfaceC4409p0
    public W4.f a() {
        throw null;
    }

    @Override // nc.InterfaceC4409p0
    public S b() {
        throw null;
    }

    @Override // nc.InterfaceC4409p0
    public C4384g0 c() {
        throw null;
    }

    @Override // nc.InterfaceC4409p0
    public Context d() {
        throw null;
    }

    @Override // nc.InterfaceC4409p0
    public Clock e() {
        throw null;
    }

    public abstract AbstractC2606a g(AbstractC2606a abstractC2606a);

    public long h() {
        I i10 = (I) this;
        Q currentTimeline = i10.getCurrentTimeline();
        if (currentTimeline.p()) {
            return -9223372036854775807L;
        }
        return P.e0(currentTimeline.m(i10.getCurrentMediaItemIndex(), (z2.P) this.f50144b, 0L).m);
    }

    public abstract C5398y i();

    public abstract InterfaceC1549B j(Context context);

    public int k() {
        I i10 = (I) this;
        Q currentTimeline = i10.getCurrentTimeline();
        if (currentTimeline.p()) {
            return -1;
        }
        int currentMediaItemIndex = i10.getCurrentMediaItemIndex();
        i10.m0();
        int i11 = i10.f6961I;
        if (i11 == 1) {
            i11 = 0;
        }
        i10.m0();
        return currentTimeline.e(currentMediaItemIndex, i11, i10.f6962J);
    }

    public int l() {
        I i10 = (I) this;
        Q currentTimeline = i10.getCurrentTimeline();
        if (currentTimeline.p()) {
            return -1;
        }
        int currentMediaItemIndex = i10.getCurrentMediaItemIndex();
        i10.m0();
        int i11 = i10.f6961I;
        if (i11 == 1) {
            i11 = 0;
        }
        i10.m0();
        return currentTimeline.k(currentMediaItemIndex, i11, i10.f6962J);
    }

    public boolean m() {
        return k() != -1;
    }

    public boolean n() {
        return l() != -1;
    }

    public void o() {
        ((I) this).m0();
    }

    public boolean p() {
        I i10 = (I) this;
        Q currentTimeline = i10.getCurrentTimeline();
        return !currentTimeline.p() && currentTimeline.m(i10.getCurrentMediaItemIndex(), (z2.P) this.f50144b, 0L).f58800i;
    }

    public boolean q() {
        I i10 = (I) this;
        Q currentTimeline = i10.getCurrentTimeline();
        return !currentTimeline.p() && currentTimeline.m(i10.getCurrentMediaItemIndex(), (z2.P) this.f50144b, 0L).a();
    }

    public boolean r() {
        I i10 = (I) this;
        Q currentTimeline = i10.getCurrentTimeline();
        return !currentTimeline.p() && currentTimeline.m(i10.getCurrentMediaItemIndex(), (z2.P) this.f50144b, 0L).f58799h;
    }

    public boolean s() {
        I i10 = (I) this;
        return i10.getPlaybackState() == 3 && i10.getPlayWhenReady() && i10.getPlaybackSuppressionReason() == 0;
    }

    public Map t() {
        return Collections.EMPTY_MAP;
    }

    public abstract AbstractC2606a u(AbstractC2615j abstractC2615j);

    public abstract void v(int i10, long j10, boolean z5);

    public void w(int i10, long j10) {
        v(((I) this).getCurrentMediaItemIndex(), j10, false);
    }

    public void x(int i10, long j10) {
        I i11 = (I) this;
        long currentPosition = i11.getCurrentPosition() + j10;
        long K5 = i11.K();
        if (K5 != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, K5);
        }
        w(i10, Math.max(currentPosition, 0L));
    }

    public void y(int i10) {
        int l10 = l();
        if (l10 == -1) {
            o();
            return;
        }
        I i11 = (I) this;
        if (l10 == i11.getCurrentMediaItemIndex()) {
            v(i11.getCurrentMediaItemIndex(), -9223372036854775807L, true);
        } else {
            v(l10, -9223372036854775807L, false);
        }
    }

    public void z(C5398y c5398y) {
        l0 H4 = J.H(c5398y);
        I i10 = (I) this;
        i10.m0();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < H4.f46304d; i11++) {
            arrayList.add(i10.f7009s.c((C5398y) H4.get(i11)));
        }
        i10.Y(arrayList);
    }

    public y(C4390i0 c4390i0) {
        Preconditions.checkNotNull(c4390i0);
        this.f50144b = c4390i0;
    }

    public y() {
        this.f50144b = new z2.P();
    }
}
