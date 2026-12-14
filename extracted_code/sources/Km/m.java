package Km;

import B.I;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Jm.e f9385a;

    /* renamed from: b, reason: collision with root package name */
    public final Jm.f f9386b;

    /* renamed from: c, reason: collision with root package name */
    public Jm.a f9387c;

    /* renamed from: d, reason: collision with root package name */
    public final Ae.d f9388d;

    /* renamed from: e, reason: collision with root package name */
    public g f9389e;

    /* renamed from: f, reason: collision with root package name */
    public Lm.c f9390f;

    /* renamed from: g, reason: collision with root package name */
    public float f9391g;

    /* renamed from: h, reason: collision with root package name */
    public float f9392h;

    /* renamed from: i, reason: collision with root package name */
    public float f9393i;

    /* renamed from: j, reason: collision with root package name */
    public Jm.h f9394j;

    /* renamed from: k, reason: collision with root package name */
    public Jm.g f9395k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f9396l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public int f9397o;

    /* renamed from: p, reason: collision with root package name */
    public final f f9398p;

    public m(Jm.e ref, Jm.f fVar, Jm.a aVar, Ae.d soundPoolManager) {
        Intrinsics.d(ref, "ref");
        Intrinsics.d(soundPoolManager, "soundPoolManager");
        this.f9385a = ref;
        this.f9386b = fVar;
        this.f9387c = aVar;
        this.f9388d = soundPoolManager;
        this.f9391g = 1.0f;
        this.f9393i = 1.0f;
        this.f9394j = Jm.h.f8644a;
        this.f9395k = Jm.g.f8642a;
        this.f9396l = true;
        this.f9397o = -1;
        this.f9398p = new f(this, new I(11, this), new B9.e(14, this));
    }

    public static void o(g gVar, float f6, float f10) {
        gVar.j0(Math.min(1.0f, 1.0f - f10) * f6, Math.min(1.0f, f10 + 1.0f) * f6);
    }

    public final void a(g gVar) {
        o(gVar, this.f9391g, this.f9392h);
        gVar.L(this.f9394j == Jm.h.f8645b);
        gVar.a();
    }

    public final g b() {
        int ordinal = this.f9395k.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return new k(this, this.f9388d);
            }
            throw new NoWhenBranchMatchedException();
        }
        Y.i iVar = new Y.i();
        iVar.f18534a = this;
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: Km.a
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) {
                g gVar;
                m mVar = m.this;
                mVar.m(true);
                mVar.f9385a.getClass();
                Jm.f fVar = mVar.f9386b;
                Integer d7 = mVar.d();
                fVar.a("audio.onDuration", y.p(new Pair(AppMeasurementSdk.ConditionalUserProperty.VALUE, Integer.valueOf(d7 != null ? d7.intValue() : 0))));
                if (mVar.n) {
                    mVar.j();
                }
                if (mVar.f9397o >= 0) {
                    g gVar2 = mVar.f9389e;
                    if ((gVar2 == null || !gVar2.x0()) && (gVar = mVar.f9389e) != null) {
                        gVar.seekTo(mVar.f9397o);
                    }
                }
            }
        });
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: Km.b
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) {
                m mVar = m.this;
                if (mVar.f9394j != Jm.h.f8645b) {
                    mVar.p();
                }
                mVar.f9385a.getClass();
                mVar.f9386b.a("audio.onComplete", new HashMap());
            }
        });
        mediaPlayer.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: Km.c
            @Override // android.media.MediaPlayer.OnSeekCompleteListener
            public final void onSeekComplete(MediaPlayer mediaPlayer2) {
                m mVar = m.this;
                mVar.f9385a.getClass();
                mVar.f9386b.a("audio.onSeekComplete", new HashMap());
            }
        });
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: Km.d
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i10, int i11) {
                String str;
                String str2;
                if (i10 == 100) {
                    str = "MEDIA_ERROR_SERVER_DIED";
                } else {
                    str = "MEDIA_ERROR_UNKNOWN {what:" + i10 + '}';
                }
                if (i11 == Integer.MIN_VALUE) {
                    str2 = "MEDIA_ERROR_SYSTEM";
                } else if (i11 == -1010) {
                    str2 = "MEDIA_ERROR_UNSUPPORTED";
                } else if (i11 == -1007) {
                    str2 = "MEDIA_ERROR_MALFORMED";
                } else if (i11 == -1004) {
                    str2 = "MEDIA_ERROR_IO";
                } else if (i11 != -110) {
                    str2 = "MEDIA_ERROR_UNKNOWN {extra:" + i11 + '}';
                } else {
                    str2 = "MEDIA_ERROR_TIMED_OUT";
                }
                m mVar = m.this;
                if (!mVar.m && Intrinsics.areEqual(str2, "MEDIA_ERROR_SYSTEM")) {
                    mVar.f("AndroidAudioError", "Failed to set source. For troubleshooting, see: https://github.com/bluefireteam/audioplayers/blob/main/troubleshooting.md", j0.f.i(str, ", ", str2));
                    return false;
                }
                mVar.m(false);
                mVar.f("AndroidAudioError", str, str2);
                return false;
            }
        });
        mediaPlayer.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener() { // from class: Km.e
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public final void onBufferingUpdate(MediaPlayer mediaPlayer2, int i10) {
                m.this.getClass();
            }
        });
        mediaPlayer.setAudioAttributes(this.f9387c.a());
        iVar.f18535b = mediaPlayer;
        return iVar;
    }

    public final void c() {
        i();
        Jm.f fVar = this.f9386b;
        Sh.h hVar = fVar.f8641b;
        if (hVar != null) {
            hVar.a();
            fVar.f8641b = null;
        }
        fVar.f8640a.a(null);
    }

    public final Integer d() {
        g gVar;
        if (!this.m || (gVar = this.f9389e) == null) {
            return null;
        }
        return gVar.getDuration();
    }

    public final Jm.f e() {
        return this.f9386b;
    }

    public final void f(String str, String str2, String str3) {
        this.f9385a.getClass();
        Sh.h hVar = this.f9386b.f8641b;
        if (hVar != null) {
            hVar.error(str, str2, str3);
        }
    }

    public final void g(String message) {
        Intrinsics.d(message, "message");
        this.f9385a.getClass();
        this.f9386b.a("audio.onLog", y.p(new Pair(AppMeasurementSdk.ConditionalUserProperty.VALUE, message)));
    }

    public final void h() {
        g gVar;
        if (this.n) {
            this.n = false;
            if (!this.m || (gVar = this.f9389e) == null) {
                return;
            }
            gVar.pause();
        }
    }

    public final void i() {
        g gVar;
        this.f9398p.I();
        if (this.f9396l) {
            return;
        }
        if (this.n && (gVar = this.f9389e) != null) {
            gVar.stop();
        }
        n(null);
        this.f9389e = null;
    }

    public final void j() {
        f fVar = this.f9398p;
        fVar.getClass();
        Jm.a aVar = (Jm.a) fVar.f9363e;
        m mVar = (m) fVar.f9360b;
        if (!Intrinsics.areEqual(aVar, mVar.f9387c)) {
            fVar.f9363e = mVar.f9387c;
            fVar.R();
        }
        if (((AudioFocusRequest) fVar.f9364f) == null) {
            ((I) fVar.f9361c).invoke();
            return;
        }
        AudioManager a2 = mVar.f9385a.a();
        AudioFocusRequest audioFocusRequest = (AudioFocusRequest) fVar.f9364f;
        Intrinsics.checkNotNull(audioFocusRequest);
        fVar.H(a2.requestAudioFocus(audioFocusRequest));
    }

    public final void k(int i10) {
        g gVar;
        if (this.m && ((gVar = this.f9389e) == null || !gVar.x0())) {
            g gVar2 = this.f9389e;
            if (gVar2 != null) {
                gVar2.seekTo(i10);
            }
            i10 = -1;
        }
        this.f9397o = i10;
    }

    public final void l(Jm.g gVar) {
        Object m66constructorimpl;
        if (this.f9395k != gVar) {
            this.f9395k = gVar;
            g gVar2 = this.f9389e;
            if (gVar2 != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Integer currentPosition = gVar2.getCurrentPosition();
                    if (currentPosition != null && currentPosition.intValue() == 0) {
                        currentPosition = null;
                    }
                    m66constructorimpl = Result.m66constructorimpl(currentPosition);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
                }
                Integer num = (Integer) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl);
                this.f9397o = num != null ? num.intValue() : -1;
                m(false);
                gVar2.release();
            }
            g b7 = b();
            this.f9389e = b7;
            Lm.c cVar = this.f9390f;
            if (cVar != null) {
                b7.p0(cVar);
                a(b7);
            }
        }
    }

    public final void m(boolean z5) {
        if (this.m != z5) {
            this.m = z5;
            this.f9385a.getClass();
            Jm.e.c(this, z5);
        }
    }

    public final void n(Lm.c cVar) {
        if (Intrinsics.areEqual(this.f9390f, cVar)) {
            this.f9385a.getClass();
            Jm.e.c(this, true);
            return;
        }
        if (cVar != null) {
            g gVar = this.f9389e;
            if (this.f9396l || gVar == null) {
                gVar = b();
                this.f9389e = gVar;
                this.f9396l = false;
            } else if (this.m) {
                gVar.reset();
                m(false);
            }
            gVar.p0(cVar);
            a(gVar);
        } else {
            this.f9396l = true;
            m(false);
            this.n = false;
            g gVar2 = this.f9389e;
            if (gVar2 != null) {
                gVar2.release();
            }
        }
        this.f9390f = cVar;
    }

    public final void p() {
        this.f9398p.I();
        if (this.f9396l) {
            return;
        }
        if (this.f9394j == Jm.h.f8644a) {
            i();
            return;
        }
        h();
        if (this.m) {
            g gVar = this.f9389e;
            if (gVar == null || !gVar.x0()) {
                k(0);
                return;
            }
            g gVar2 = this.f9389e;
            if (gVar2 != null) {
                gVar2.stop();
            }
            m(false);
            g gVar3 = this.f9389e;
            if (gVar3 != null) {
                gVar3.a();
            }
        }
    }

    public final void q(Jm.a aVar) {
        if (Intrinsics.areEqual(this.f9387c, aVar)) {
            return;
        }
        if (this.f9387c.f8630e != 0 && aVar.f8630e == 0) {
            this.f9398p.I();
        }
        this.f9387c = Jm.a.b(aVar);
        Jm.e eVar = this.f9385a;
        eVar.a().setMode(this.f9387c.f8631f);
        eVar.a().setSpeakerphoneOn(this.f9387c.f8626a);
        g gVar = this.f9389e;
        if (gVar != null) {
            gVar.stop();
            m(false);
            gVar.u0(this.f9387c);
            Lm.c cVar = this.f9390f;
            if (cVar != null) {
                gVar.p0(cVar);
                a(gVar);
            }
        }
    }
}
