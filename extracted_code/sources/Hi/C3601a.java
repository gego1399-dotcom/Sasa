package hi;

import A.B;
import I2.I;
import com.google.android.gms.internal.identity.C2111q;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.HashMap;
import z2.G;
import z2.K;
import z2.c0;

/* renamed from: hi.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3601a implements K {

    /* renamed from: a, reason: collision with root package name */
    public final I f46384a;

    /* renamed from: b, reason: collision with root package name */
    public final C2111q f46385b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f46386c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f46387d = false;

    public C3601a(I i10, C2111q c2111q) {
        this.f46384a = i10;
        this.f46385b = c2111q;
    }

    public final void a(boolean z5) {
        p pVar = (p) this.f46385b.f29522b;
        if (this.f46386c == z5) {
            return;
        }
        this.f46386c = z5;
        if (z5) {
            HashMap hashMap = new HashMap();
            hashMap.put("event", "bufferingStart");
            pVar.success(hashMap);
        } else {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("event", "bufferingEnd");
            pVar.success(hashMap2);
        }
    }

    @Override // z2.K
    public final void onIsPlayingChanged(boolean z5) {
        HashMap hashMap = new HashMap();
        hashMap.put("event", "isPlayingStateUpdate");
        hashMap.put("isPlaying", Boolean.valueOf(z5));
        ((p) this.f46385b.f29522b).success(hashMap);
    }

    @Override // z2.K
    public final void onPlaybackStateChanged(int i10) {
        C2111q c2111q = this.f46385b;
        p pVar = (p) c2111q.f29522b;
        I i11 = this.f46384a;
        if (i10 == 2) {
            a(true);
            c2111q.t(i11.F());
        } else if (i10 != 3) {
            if (i10 == 4) {
                HashMap hashMap = new HashMap();
                hashMap.put("event", "completed");
                pVar.success(hashMap);
            }
        } else if (!this.f46387d) {
            this.f46387d = true;
            i11.m0();
            c0 c0Var = i11.f7002o0;
            int i12 = c0Var.f58877a;
            int i13 = c0Var.f58878b;
            long K5 = i11.K();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("event", "initialized");
            B.t(i12, hashMap2, Param.WIDTH, i13, Param.HEIGHT);
            hashMap2.put(Param.DURATION, Long.valueOf(K5));
            pVar.success(hashMap2);
        }
        if (i10 != 2) {
            a(false);
        }
    }

    @Override // z2.K
    public final void onPlayerError(G g8) {
        a(false);
        if (g8.f58766a == 1002) {
            I i10 = this.f46384a;
            i10.v(i10.getCurrentMediaItemIndex(), -9223372036854775807L, false);
            i10.S();
        } else {
            ((p) this.f46385b.f29522b).error("VideoError", "Video player had error " + g8, null);
        }
    }
}
