package ji;

import I2.I;
import Rh.J;
import androidx.media3.exoplayer.ExoPlayer;
import java.util.ArrayList;
import z2.G;
import z2.K;
import z2.X;
import z2.Y;

/* loaded from: classes.dex */
public abstract class h implements K {

    /* renamed from: a, reason: collision with root package name */
    public boolean f50111a = false;

    /* renamed from: b, reason: collision with root package name */
    public final ExoPlayer f50112b;

    /* renamed from: c, reason: collision with root package name */
    public final C3946B f50113c;

    public h(ExoPlayer exoPlayer, C3946B c3946b) {
        this.f50112b = exoPlayer;
        this.f50113c = c3946b;
    }

    public abstract void a();

    @Override // z2.K
    public final void onIsPlayingChanged(boolean z5) {
        J j10 = this.f50113c.f50074a;
        ((ArrayList) j10.f14493c).add(new k(z5));
        j10.g0();
    }

    @Override // z2.K
    public final void onPlaybackStateChanged(int i10) {
        p pVar = p.f50131g;
        if (i10 == 1) {
            pVar = p.f50127c;
        } else if (i10 == 2) {
            pVar = p.f50128d;
        } else if (i10 == 3) {
            pVar = p.f50129e;
            if (!this.f50111a) {
                this.f50111a = true;
                a();
            }
        } else if (i10 == 4) {
            pVar = p.f50130f;
        }
        J j10 = this.f50113c.f50074a;
        ((ArrayList) j10.f14493c).add(new u(pVar));
        j10.g0();
    }

    @Override // z2.K
    public final void onPlayerError(G g8) {
        if (g8.f58766a == 1002) {
            Object obj = this.f50112b;
            y yVar = (y) obj;
            yVar.getClass();
            yVar.v(((I) yVar).getCurrentMediaItemIndex(), -9223372036854775807L, false);
            ((I) obj).S();
            return;
        }
        J j10 = this.f50113c.f50074a;
        ((ArrayList) j10.f14493c).add(new v("Video player had error " + g8));
        j10.g0();
    }

    @Override // z2.K
    public final void onTracksChanged(Y y6) {
        String str;
        hd.F listIterator = y6.f58861a.listIterator(0);
        int i10 = 0;
        loop0: while (true) {
            if (!listIterator.hasNext()) {
                str = null;
                break;
            }
            X x10 = (X) listIterator.next();
            if (x10.c() == 1 && x10.d()) {
                for (int i11 = 0; i11 < x10.f58855a; i11++) {
                    if (x10.e(i11)) {
                        str = i10 + "_" + i11;
                        break loop0;
                    }
                }
            }
            i10++;
        }
        J j10 = this.f50113c.f50074a;
        ((ArrayList) j10.f14493c).add(new C3954d(str));
        j10.g0();
    }
}
