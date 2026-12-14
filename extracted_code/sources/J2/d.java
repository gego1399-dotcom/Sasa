package J2;

import A0.x;
import C2.C0223p;
import C2.I;
import C2.InterfaceC0220m;
import I2.A;
import I2.C0493k;
import I2.C0501t;
import P4.y;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import c3.C1550C;
import c3.C1575t;
import c3.C1580y;
import c3.InterfaceC1556I;
import com.adjust.sdk.network.ErrorCodes;
import hd.F;
import hd.J;
import hd.l0;
import hd.q0;
import java.io.IOException;
import java.util.List;
import vd.l;
import z2.C5373B;
import z2.C5379e;
import z2.C5398y;
import z2.D;
import z2.G;
import z2.H;
import z2.K;
import z2.L;
import z2.M;
import z2.O;
import z2.P;
import z2.Q;
import z2.W;
import z2.Y;
import z2.c0;

/* loaded from: classes.dex */
public final class d implements K, InterfaceC1556I, O2.f {

    /* renamed from: a, reason: collision with root package name */
    public final I f8144a;

    /* renamed from: b, reason: collision with root package name */
    public final O f8145b;

    /* renamed from: c, reason: collision with root package name */
    public final P f8146c;

    /* renamed from: d, reason: collision with root package name */
    public final l f8147d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f8148e;

    /* renamed from: f, reason: collision with root package name */
    public C0223p f8149f;

    /* renamed from: g, reason: collision with root package name */
    public M f8150g;

    /* renamed from: h, reason: collision with root package name */
    public C2.K f8151h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f8152i;

    public d(I i10) {
        i10.getClass();
        this.f8144a = i10;
        String str = C2.P.f2293a;
        Looper myLooper = Looper.myLooper();
        this.f8149f = new C0223p((myLooper == null ? Looper.getMainLooper() : myLooper).getThread());
        O o3 = new O();
        this.f8145b = o3;
        this.f8146c = new P();
        l lVar = new l();
        lVar.f56806a = o3;
        F f6 = J.f46228b;
        lVar.f56807b = l0.f46302e;
        lVar.f56808c = q0.f46321g;
        this.f8147d = lVar;
        this.f8148e = new SparseArray();
    }

    @Override // c3.InterfaceC1556I
    public final void a(int i10, C1550C c1550c, C1575t c1575t, C1580y c1580y) {
        a j10 = j(i10, c1550c);
        l(j10, 1002, new c(j10, c1575t, c1580y, 1));
    }

    @Override // c3.InterfaceC1556I
    public final void b(int i10, C1550C c1550c, C1575t c1575t, C1580y c1580y) {
        a j10 = j(i10, c1550c);
        l(j10, 1001, new c(j10, c1575t, c1580y, 3));
    }

    @Override // c3.InterfaceC1556I
    public final void c(int i10, C1550C c1550c, C1575t c1575t, C1580y c1580y, int i11) {
        l(j(i10, c1550c), 1000, new D3.d(17));
    }

    @Override // c3.InterfaceC1556I
    public final void d(int i10, C1550C c1550c, C1580y c1580y) {
        a j10 = j(i10, c1550c);
        l(j10, ErrorCodes.PROTOCOL_EXCEPTION, new Ag.b(2, j10, c1580y));
    }

    @Override // c3.InterfaceC1556I
    public final void e(int i10, C1550C c1550c, C1580y c1580y) {
        a j10 = j(i10, c1550c);
        l(j10, ErrorCodes.SOCKET_TIMEOUT_EXCEPTION, new c(j10, c1580y, 7));
    }

    @Override // c3.InterfaceC1556I
    public final void f(int i10, C1550C c1550c, C1575t c1575t, C1580y c1580y, IOException iOException, boolean z5) {
        a j10 = j(i10, c1550c);
        l(j10, 1003, new Ch.d(j10, c1575t, c1580y, iOException, z5));
    }

    public final a g() {
        return h((C1550C) this.f8147d.f56809d);
    }

    public final a h(C1550C c1550c) {
        this.f8150g.getClass();
        Q q5 = c1550c == null ? null : (Q) ((q0) this.f8147d.f56808c).get(c1550c);
        if (c1550c != null && q5 != null) {
            return i(q5, q5.g(c1550c.f23255a, this.f8145b).f58785c, c1550c);
        }
        int currentMediaItemIndex = this.f8150g.getCurrentMediaItemIndex();
        Q currentTimeline = this.f8150g.getCurrentTimeline();
        if (currentMediaItemIndex >= currentTimeline.o()) {
            currentTimeline = Q.f58806a;
        }
        return i(currentTimeline, currentMediaItemIndex, null);
    }

    public final a i(Q q5, int i10, C1550C c1550c) {
        C1550C c1550c2 = q5.p() ? null : c1550c;
        this.f8144a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z5 = q5.equals(this.f8150g.getCurrentTimeline()) && i10 == this.f8150g.getCurrentMediaItemIndex();
        long j10 = 0;
        if (c1550c2 == null || !c1550c2.b()) {
            if (z5) {
                j10 = this.f8150g.getContentPosition();
            } else if (!q5.p()) {
                j10 = C2.P.e0(q5.m(i10, this.f8146c, 0L).f58803l);
            }
        } else if (z5 && this.f8150g.getCurrentAdGroupIndex() == c1550c2.f23256b && this.f8150g.getCurrentAdIndexInAdGroup() == c1550c2.f23257c) {
            j10 = this.f8150g.getCurrentPosition();
        }
        return new a(elapsedRealtime, q5, i10, c1550c2, j10, this.f8150g.getCurrentTimeline(), this.f8150g.getCurrentMediaItemIndex(), (C1550C) this.f8147d.f56809d, this.f8150g.getCurrentPosition(), this.f8150g.getTotalBufferedDuration());
    }

    public final a j(int i10, C1550C c1550c) {
        this.f8150g.getClass();
        if (c1550c != null) {
            return ((Q) ((q0) this.f8147d.f56808c).get(c1550c)) != null ? h(c1550c) : i(Q.f58806a, i10, c1550c);
        }
        Q currentTimeline = this.f8150g.getCurrentTimeline();
        if (i10 >= currentTimeline.o()) {
            currentTimeline = Q.f58806a;
        }
        return i(currentTimeline, i10, null);
    }

    public final a k() {
        return h((C1550C) this.f8147d.f56811f);
    }

    public final void l(a aVar, int i10, InterfaceC0220m interfaceC0220m) {
        this.f8148e.put(i10, aVar);
        this.f8149f.e(i10, interfaceC0220m);
    }

    public final void m(I2.I i10, Looper looper) {
        y.x(this.f8150g == null || ((J) this.f8147d.f56807b).isEmpty());
        i10.getClass();
        this.f8150g = i10;
        this.f8151h = this.f8144a.a(looper, null);
        C0223p c0223p = this.f8149f;
        Ca.c cVar = new Ca.c(3, this, i10);
        c0223p.getClass();
        I i11 = this.f8144a;
        y.x(i11 != null);
        this.f8149f = new C0223p(c0223p.f2362d, looper, looper.getThread(), i11, cVar, c0223p.f2367i);
    }

    @Override // z2.K
    public final void onAudioAttributesChanged(C5379e c5379e) {
        l(k(), 20, new D3.d(15));
    }

    @Override // z2.K
    public final void onAudioSessionIdChanged(int i10) {
        l(k(), 21, new D3.d(18));
    }

    @Override // z2.K
    public final void onAvailableCommandsChanged(z2.I i10) {
        l(g(), 13, new D3.d(20));
    }

    @Override // z2.K
    public final void onCues(List list) {
        a g8 = g();
        l(g8, 27, new x(g8, list, 29));
    }

    @Override // z2.K
    public final void onEvents(M m, z2.J j10) {
    }

    @Override // z2.K
    public final void onIsLoadingChanged(boolean z5) {
        l(g(), 3, new D3.d(19));
    }

    @Override // z2.K
    public final void onIsPlayingChanged(boolean z5) {
        a g8 = g();
        l(g8, 7, new x(g8, z5));
    }

    @Override // z2.K
    public final void onLoadingChanged(boolean z5) {
    }

    @Override // z2.K
    public final void onMediaItemTransition(C5398y c5398y, int i10) {
        l(g(), 1, new D3.d(13));
    }

    @Override // z2.K
    public final void onMediaMetadataChanged(C5373B c5373b) {
        a g8 = g();
        l(g8, 14, new c(g8, c5373b, 11));
    }

    @Override // z2.K
    public final void onMetadata(D d7) {
        a g8 = g();
        l(g8, 28, new x(g8, d7, 20));
    }

    @Override // z2.K
    public final void onPlayWhenReadyChanged(boolean z5, int i10) {
        a g8 = g();
        l(g8, 5, new x(g8, z5, i10));
    }

    @Override // z2.K
    public final void onPlaybackParametersChanged(H h6) {
        a g8 = g();
        l(g8, 12, new x(g8, h6, 17));
    }

    @Override // z2.K
    public final void onPlaybackStateChanged(int i10) {
        l(g(), 4, new D3.d(16));
    }

    @Override // z2.K
    public final void onPlaybackSuppressionReasonChanged(int i10) {
        a g8 = g();
        l(g8, 6, new x(g8, i10));
    }

    @Override // z2.K
    public final void onPlayerError(G g8) {
        C1550C c1550c;
        a g9 = (!(g8 instanceof C0493k) || (c1550c = ((C0493k) g8).f7260h) == null) ? g() : h(c1550c);
        l(g9, 10, new Ch.d(g9, (Object) g8, 16));
    }

    @Override // z2.K
    public final void onPlayerErrorChanged(G g8) {
        C1550C c1550c;
        a g9 = (!(g8 instanceof C0493k) || (c1550c = ((C0493k) g8).f7260h) == null) ? g() : h(c1550c);
        l(g9, 10, new x(g9, g8, 26));
    }

    @Override // z2.K
    public final void onPlayerStateChanged(boolean z5, int i10) {
        l(g(), -1, new D3.d(14));
    }

    @Override // z2.K
    public final void onPlaylistMetadataChanged(C5373B c5373b) {
        a g8 = g();
        l(g8, 15, new c(g8, c5373b, 4));
    }

    @Override // z2.K
    public final void onPositionDiscontinuity(int i10) {
    }

    @Override // z2.K
    public final void onRenderedFirstFrame() {
    }

    @Override // z2.K
    public final void onRepeatModeChanged(int i10) {
        a g8 = g();
        l(g8, 8, new c(g8, i10));
    }

    @Override // z2.K
    public final void onShuffleModeEnabledChanged(boolean z5) {
        a g8 = g();
        l(g8, 9, new c(g8, z5, 10));
    }

    @Override // z2.K
    public final void onSkipSilenceEnabledChanged(boolean z5) {
        a k10 = k();
        l(k10, 23, new c(k10, z5, 23));
    }

    @Override // z2.K
    public final void onSurfaceSizeChanged(int i10, int i11) {
        a k10 = k();
        l(k10, 24, new c(k10, i10, i11));
    }

    @Override // z2.K
    public final void onTimelineChanged(Q q5, int i10) {
        M m = this.f8150g;
        m.getClass();
        l lVar = this.f8147d;
        lVar.f56809d = l.h(m, (J) lVar.f56807b, (C1550C) lVar.f56810e, (O) lVar.f56806a);
        lVar.p(m.getCurrentTimeline());
        l(g(), 0, new D3.d(21));
    }

    @Override // z2.K
    public final void onTrackSelectionParametersChanged(W w6) {
        a g8 = g();
        l(g8, 19, new c(g8, w6, 26));
    }

    @Override // z2.K
    public final void onTracksChanged(Y y6) {
        a g8 = g();
        l(g8, 2, new x(g8, y6, 23));
    }

    @Override // z2.K
    public final void onVideoSizeChanged(c0 c0Var) {
        a k10 = k();
        l(k10, 25, new A(k10, c0Var));
    }

    @Override // z2.K
    public final void onVolumeChanged(float f6) {
        a k10 = k();
        l(k10, 22, new x(k10, f6));
    }

    @Override // z2.K
    public final void onPositionDiscontinuity(L l10, L l11, int i10) {
        if (i10 == 1) {
            this.f8152i = false;
        }
        M m = this.f8150g;
        m.getClass();
        l lVar = this.f8147d;
        lVar.f56809d = l.h(m, (J) lVar.f56807b, (C1550C) lVar.f56810e, (O) lVar.f56806a);
        a g8 = g();
        l(g8, 11, new C0501t(g8, i10, l10, l11));
    }

    @Override // z2.K
    public final void onCues(B2.d dVar) {
        a g8 = g();
        l(g8, 27, new c(g8, dVar, 2));
    }
}
