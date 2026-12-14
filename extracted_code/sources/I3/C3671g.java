package i3;

import I2.L;
import K2.C0557w;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import z2.c0;

/* renamed from: i3.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3671g implements InterfaceC3662F {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3675k f46712b;

    public C3671g(C3675k c3675k) {
        this.f46712b = c3675k;
    }

    @Override // i3.InterfaceC3662F
    public final void a() {
        C3675k c3675k = this.f46712b;
        Surface surface = c3675k.M1;
        if (surface != null) {
            C0557w c0557w = c3675k.f46762x1;
            Handler handler = c0557w.f9055a;
            if (handler != null) {
                handler.post(new Od.m(c0557w, surface, SystemClock.elapsedRealtime()));
            }
            c3675k.f46740P1 = true;
        }
    }

    @Override // i3.InterfaceC3662F
    public final void b() {
        C3675k c3675k = this.f46712b;
        if (c3675k.M1 != null) {
            c3675k.R0(0, 1);
        }
    }

    @Override // i3.InterfaceC3662F
    public final void c() {
        L l10 = this.f46712b.f15582I;
        if (l10 != null) {
            l10.b();
        }
    }

    @Override // i3.InterfaceC3662F
    public final void onVideoSizeChanged(c0 c0Var) {
    }
}
