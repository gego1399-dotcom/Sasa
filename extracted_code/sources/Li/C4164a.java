package li;

import I2.I;
import Rh.J;
import androidx.media3.exoplayer.ExoPlayer;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.Objects;
import ji.C3946B;
import ji.h;
import ji.j;
import z2.c0;

/* renamed from: li.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4164a extends h {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f51479d;

    public C4164a(ExoPlayer exoPlayer, C3946B c3946b, boolean z5) {
        super(exoPlayer, c3946b);
        this.f51479d = z5;
    }

    @Override // ji.h
    public final void a() {
        I i10 = (I) this.f50112b;
        i10.m0();
        c0 c0Var = i10.f7002o0;
        int i11 = c0Var.f58877a;
        int i12 = c0Var.f58878b;
        int i13 = 1;
        if (i11 != 0 && i12 != 0 && !this.f51479d) {
            i10.m0();
            androidx.media3.common.b bVar = i10.f6975W;
            Objects.requireNonNull(bVar);
            try {
                i13 = AbstractC3533l.a(bVar.f21819z);
            } catch (IllegalArgumentException unused) {
            }
        }
        long K5 = i10.K();
        int c2 = AbstractC3533l.c(i13);
        J j10 = this.f50113c.f50074a;
        ((ArrayList) j10.f14493c).add(new j(K5, i11, i12, c2));
        j10.g0();
    }
}
