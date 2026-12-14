package K2;

import android.media.AudioTrack;
import android.os.Build;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.math.RoundingMode;

/* loaded from: classes3.dex */
public final class J {

    /* renamed from: A, reason: collision with root package name */
    public boolean f8841A;

    /* renamed from: B, reason: collision with root package name */
    public long f8842B;

    /* renamed from: a, reason: collision with root package name */
    public final Fi.N f8843a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.I f8844b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f8845c;

    /* renamed from: d, reason: collision with root package name */
    public final AudioTrack f8846d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8847e;

    /* renamed from: f, reason: collision with root package name */
    public final long f8848f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f8849g;

    /* renamed from: h, reason: collision with root package name */
    public final C f8850h;

    /* renamed from: i, reason: collision with root package name */
    public float f8851i;

    /* renamed from: j, reason: collision with root package name */
    public long f8852j;

    /* renamed from: k, reason: collision with root package name */
    public long f8853k;

    /* renamed from: l, reason: collision with root package name */
    public long f8854l;
    public Method m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public long f8855o;

    /* renamed from: p, reason: collision with root package name */
    public long f8856p;

    /* renamed from: q, reason: collision with root package name */
    public long f8857q;

    /* renamed from: r, reason: collision with root package name */
    public long f8858r;

    /* renamed from: s, reason: collision with root package name */
    public int f8859s;

    /* renamed from: t, reason: collision with root package name */
    public int f8860t;
    public long u;

    /* renamed from: v, reason: collision with root package name */
    public long f8861v;

    /* renamed from: w, reason: collision with root package name */
    public long f8862w;

    /* renamed from: x, reason: collision with root package name */
    public long f8863x;

    /* renamed from: y, reason: collision with root package name */
    public long f8864y;

    /* renamed from: z, reason: collision with root package name */
    public long f8865z;

    public J(Fi.N n, C2.I i10, AudioTrack audioTrack, int i11, int i12, int i13) {
        this.f8843a = n;
        this.f8844b = i10;
        this.f8846d = audioTrack;
        try {
            this.m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f8845c = new long[10];
        this.f8865z = -9223372036854775807L;
        this.f8864y = -9223372036854775807L;
        this.f8850h = new C(audioTrack, n);
        int sampleRate = audioTrack.getSampleRate();
        this.f8847e = sampleRate;
        boolean M8 = C2.P.M(i11);
        this.f8849g = M8;
        this.f8848f = M8 ? C2.P.X(sampleRate, i13 / i12) : -9223372036854775807L;
        this.f8857q = 0L;
        this.f8858r = 0L;
        this.f8841A = false;
        this.f8842B = 0L;
        this.u = -9223372036854775807L;
        this.f8861v = -9223372036854775807L;
        this.f8855o = 0L;
        this.n = 0L;
        this.f8851i = 1.0f;
        this.f8852j = -9223372036854775807L;
    }

    public final long a() {
        if (this.u != -9223372036854775807L) {
            return Math.min(this.f8863x, c());
        }
        this.f8844b.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.f8856p >= 5) {
            int playState = this.f8846d.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = r4.getPlaybackHeadPosition() & 4294967295L;
                if (Build.VERSION.SDK_INT <= 29) {
                    if (playbackHeadPosition != 0 || this.f8857q <= 0 || playState != 3) {
                        this.f8861v = -9223372036854775807L;
                    } else if (this.f8861v == -9223372036854775807L) {
                        this.f8861v = elapsedRealtime;
                    }
                }
                long j10 = this.f8857q;
                if (j10 > playbackHeadPosition) {
                    if (this.f8841A) {
                        this.f8842B += j10;
                        this.f8841A = false;
                    } else {
                        this.f8858r++;
                    }
                }
                this.f8857q = playbackHeadPosition;
            }
            this.f8856p = elapsedRealtime;
        }
        return this.f8857q + this.f8842B + (this.f8858r << 32);
    }

    public final long b(long j10) {
        int i10 = this.f8860t;
        int i11 = this.f8847e;
        long max = Math.max(0L, (i10 == 0 ? this.u != -9223372036854775807L ? C2.P.X(i11, c()) : C2.P.X(i11, a()) : C2.P.C(this.f8851i, j10 + this.f8853k)) - this.n);
        return this.u != -9223372036854775807L ? Math.min(C2.P.X(i11, this.f8863x), max) : max;
    }

    public final long c() {
        if (this.f8846d.getPlayState() == 2) {
            return this.f8862w;
        }
        this.f8844b.getClass();
        return this.f8862w + C2.P.Z(C2.P.C(this.f8851i, C2.P.Q(SystemClock.elapsedRealtime()) - this.u), this.f8847e, 1000000L, RoundingMode.UP);
    }

    public final void d(long j10) {
        long j11 = this.f8852j;
        if (j11 == -9223372036854775807L || j10 < j11) {
            return;
        }
        long F5 = C2.P.F(this.f8851i, j10 - j11);
        this.f8844b.getClass();
        long currentTimeMillis = System.currentTimeMillis() - C2.P.e0(F5);
        this.f8852j = -9223372036854775807L;
        ((H) this.f8843a.f5207b).f8826i.e(-1, new Ih.h(currentTimeMillis));
    }
}
