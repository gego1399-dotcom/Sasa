package K2;

import B.V0;
import C2.AbstractC0209b;
import C2.C0223p;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class H {

    /* renamed from: p, reason: collision with root package name */
    public static final Object f8815p = new Object();

    /* renamed from: q, reason: collision with root package name */
    public static ScheduledExecutorService f8816q;

    /* renamed from: r, reason: collision with root package name */
    public static int f8817r;

    /* renamed from: a, reason: collision with root package name */
    public final AudioTrack f8818a;

    /* renamed from: b, reason: collision with root package name */
    public final C0549n f8819b;

    /* renamed from: c, reason: collision with root package name */
    public final C3.c f8820c;

    /* renamed from: d, reason: collision with root package name */
    public V0 f8821d;

    /* renamed from: e, reason: collision with root package name */
    public final J f8822e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8823f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8824g;

    /* renamed from: h, reason: collision with root package name */
    public final G f8825h;

    /* renamed from: i, reason: collision with root package name */
    public final C0223p f8826i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f8827j;

    /* renamed from: k, reason: collision with root package name */
    public long f8828k;

    /* renamed from: l, reason: collision with root package name */
    public long f8829l;
    public long m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f8830o;

    public H(AudioTrack audioTrack, C0549n c0549n, C3.c cVar, C2.I i10) {
        this.f8818a = audioTrack;
        this.f8819b = c0549n;
        this.f8820c = cVar;
        C0223p c0223p = new C0223p(Thread.currentThread());
        this.f8826i = c0223p;
        c0223p.f2367i = false;
        boolean M8 = C2.P.M(c0549n.f9020a);
        this.f8823f = M8;
        if (M8) {
            this.f8824g = C2.P.v(c0549n.f9020a) * Integer.bitCount(c0549n.f9022c);
        } else {
            this.f8824g = -1;
        }
        this.f8822e = new J(new Fi.N(13, this), i10, audioTrack, c0549n.f9020a, this.f8824g, c0549n.f9025f);
        if (cVar != null) {
            this.f8821d = new V0(audioTrack, cVar);
        }
        this.f8825h = h() ? new G(this) : null;
    }

    public final void a(M m) {
        this.f8826i.a(m);
    }

    public final int b() {
        return this.f8818a.getAudioSessionId();
    }

    public final long c() {
        return this.f8818a.getBufferSizeInFrames();
    }

    public final z2.H d() {
        PlaybackParams playbackParams = this.f8818a.getPlaybackParams();
        return new z2.H(playbackParams.getSpeed(), playbackParams.getPitch());
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x020e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long e() {
        /*
            Method dump skipped, instructions count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.H.e():long");
    }

    public final int f() {
        return this.f8818a.getSampleRate();
    }

    public final long g() {
        if (!this.f8823f) {
            return this.f8829l;
        }
        long j10 = this.f8828k;
        long j11 = this.f8824g;
        String str = C2.P.f2293a;
        return ((j10 + j11) - 1) / j11;
    }

    public final boolean h() {
        return Build.VERSION.SDK_INT >= 29 && this.f8818a.isOffloadedPlayback();
    }

    public final boolean i() {
        long g8 = g();
        J j10 = this.f8822e;
        if (j10.f8861v == -9223372036854775807L || g8 <= 0) {
            return false;
        }
        j10.f8844b.getClass();
        return SystemClock.elapsedRealtime() - j10.f8861v >= 200;
    }

    public final void j() {
        J j10 = this.f8822e;
        j10.f8853k = 0L;
        j10.f8860t = 0;
        j10.f8859s = 0;
        j10.f8854l = 0L;
        j10.f8864y = -9223372036854775807L;
        j10.f8865z = -9223372036854775807L;
        if (j10.u == -9223372036854775807L) {
            j10.f8850h.a(0);
        }
        j10.f8862w = j10.a();
        if (!this.f8827j || h()) {
            this.f8818a.pause();
        }
    }

    public final void k() {
        J j10 = this.f8822e;
        if (j10.u != -9223372036854775807L) {
            j10.f8844b.getClass();
            j10.u = C2.P.Q(SystemClock.elapsedRealtime());
        }
        j10.f8852j = C2.P.X(j10.f8847e, j10.a());
        j10.f8850h.a(0);
        if (!this.f8827j || h()) {
            this.f8818a.play();
        }
    }

    public final void l() {
        if (this.f8822e.f8846d.getPlayState() == 3) {
            this.f8818a.pause();
        }
        if (Build.VERSION.SDK_INT >= 29 && h()) {
            G g8 = this.f8825h;
            g8.getClass();
            G.a(g8);
        }
        V0 v02 = this.f8821d;
        if (v02 != null) {
            AudioTrack audioTrack = (AudioTrack) v02.f1080e;
            E e10 = (E) v02.f1079d;
            e10.getClass();
            audioTrack.removeOnRoutingChangedListener(e10);
            v02.f1079d = null;
            this.f8821d = null;
        }
        AudioTrack audioTrack2 = this.f8818a;
        C0223p c0223p = this.f8826i;
        Handler q5 = C2.P.q(null);
        synchronized (f8815p) {
            try {
                if (f8816q == null) {
                    f8816q = Executors.newSingleThreadScheduledExecutor(new C2.O(0));
                }
                f8817r++;
                f8816q.schedule(new Ch.b(audioTrack2, q5, c0223p, 4), 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void m(int i10, int i11) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.f8818a.setOffloadDelayPadding(i10, i11);
    }

    public final void n() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        AudioTrack audioTrack = this.f8818a;
        if (audioTrack.getPlayState() != 3) {
            return;
        }
        audioTrack.setOffloadEndOfStream();
        J j10 = this.f8822e;
        j10.f8841A = true;
        j10.f8850h.f8800a.f8798f = true;
    }

    public final void o(z2.H h6) {
        AudioTrack audioTrack = this.f8818a;
        try {
            audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(h6.f58769a).setPitch(h6.f58770b).setAudioFallbackMode(2));
        } catch (IllegalArgumentException e10) {
            AbstractC0209b.h("AudioTrackAudioOutput", "Failed to set playback params", e10);
        }
        float speed = audioTrack.getPlaybackParams().getSpeed();
        J j10 = this.f8822e;
        j10.f8851i = speed;
        j10.f8850h.a(0);
        j10.f8853k = 0L;
        j10.f8860t = 0;
        j10.f8859s = 0;
        j10.f8854l = 0L;
        j10.f8864y = -9223372036854775807L;
        j10.f8865z = -9223372036854775807L;
    }

    public final void p(J2.i iVar) {
        LogSessionId logSessionId;
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId a2 = iVar.a();
        logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        if (a2.equals(logSessionId)) {
            return;
        }
        this.f8818a.setLogSessionId(a2);
    }

    public final void q(AudioDeviceInfo audioDeviceInfo) {
        this.f8818a.setPreferredDevice(audioDeviceInfo);
    }

    public final void r(float f6) {
        this.f8818a.setVolume(f6);
    }

    public final void s() {
        if (this.f8827j) {
            return;
        }
        this.f8827j = true;
        long g8 = g();
        J j10 = this.f8822e;
        j10.f8862w = j10.a();
        j10.f8844b.getClass();
        j10.u = C2.P.Q(SystemClock.elapsedRealtime());
        j10.f8863x = g8;
        this.f8818a.stop();
    }

    public final boolean t(long j10, ByteBuffer byteBuffer, int i10) {
        int write;
        boolean z5;
        C3.c cVar;
        I i11;
        C0540e c0540e;
        C0549n c0549n = this.f8819b;
        boolean z6 = this.f8823f;
        if (!z6 && this.n == 0) {
            this.n = Q.i(c0549n.f9020a, byteBuffer);
        }
        g();
        AudioTrack audioTrack = this.f8818a;
        int underrunCount = audioTrack.getUnderrunCount();
        boolean z10 = underrunCount > this.f8830o;
        this.f8830o = underrunCount;
        if (z10) {
            this.f8826i.e(-1, new D(0));
        }
        int remaining = byteBuffer.remaining();
        if (c0549n.f9023d) {
            if (j10 == Long.MIN_VALUE) {
                j10 = this.m;
            } else {
                this.m = j10;
            }
            write = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1, j10 * 1000);
        } else {
            write = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (write >= 0) {
            z5 = write == remaining;
            if (z6) {
                this.f8828k += write;
                return z5;
            }
            if (z5) {
                this.f8829l = (this.n * i10) + this.f8829l;
            }
            return z5;
        }
        z5 = write == -6 || write == -32;
        if (z5 && (cVar = this.f8820c) != null && (c0540e = (i11 = (I) cVar.f2418a).f8838h) != null) {
            C0537b c0537b = C0537b.f8968c;
            i11.f8837g = c0537b;
            c0540e.a(c0537b);
        }
        throw new C0542g(write, z5);
    }
}
