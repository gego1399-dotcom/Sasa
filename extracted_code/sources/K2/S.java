package K2;

import C2.AbstractC0209b;
import C2.AbstractC0211d;
import C2.C0223p;
import I2.C0485c;
import I2.C0486d;
import I2.C0487e;
import I2.X;
import I2.s0;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import hd.l0;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import k3.AbstractC4010a;
import k3.AbstractC4011b;
import z2.C5379e;
import z2.C5380f;
import z2.C5387m;

/* loaded from: classes.dex */
public final class S extends T2.s implements X {

    /* renamed from: A1, reason: collision with root package name */
    public boolean f8928A1;

    /* renamed from: B1, reason: collision with root package name */
    public androidx.media3.common.b f8929B1;

    /* renamed from: C1, reason: collision with root package name */
    public androidx.media3.common.b f8930C1;

    /* renamed from: D1, reason: collision with root package name */
    public long f8931D1;

    /* renamed from: E1, reason: collision with root package name */
    public boolean f8932E1;

    /* renamed from: F1, reason: collision with root package name */
    public boolean f8933F1;
    public boolean G1;

    /* renamed from: H1, reason: collision with root package name */
    public boolean f8934H1;

    /* renamed from: I1, reason: collision with root package name */
    public int f8935I1;
    public boolean J1;

    /* renamed from: K1, reason: collision with root package name */
    public long f8936K1;

    /* renamed from: v1, reason: collision with root package name */
    public final Context f8937v1;

    /* renamed from: w1, reason: collision with root package name */
    public final C0557w f8938w1;

    /* renamed from: x1, reason: collision with root package name */
    public final Q f8939x1;

    /* renamed from: y1, reason: collision with root package name */
    public final T2.j f8940y1;

    /* renamed from: z1, reason: collision with root package name */
    public int f8941z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(Context context, T2.k kVar, Handler handler, I2.C c2, Q q5) {
        super(context.getApplicationContext(), 1, kVar, 44100.0f);
        T2.j jVar = Build.VERSION.SDK_INT >= 35 ? new T2.j() : null;
        this.f8937v1 = context.getApplicationContext();
        this.f8939x1 = q5;
        this.f8940y1 = jVar;
        this.f8935I1 = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        this.f8938w1 = new C0557w(handler, c2, 0);
        this.f8936K1 = -9223372036854775807L;
        q5.n = new C3.c(this);
    }

    public final int D0(androidx.media3.common.b bVar) {
        C0541f b7;
        Q q5 = this.f8939x1;
        if (q5.f8901X) {
            b7 = C0541f.f8987d;
        } else {
            C0546k b8 = ((I) q5.f8920r).b(q5.g(bVar));
            E3.f fVar = new E3.f();
            fVar.d(b8.f9005a);
            fVar.e(b8.f9006b);
            fVar.f(b8.f9007c);
            b7 = fVar.b();
        }
        if (!b7.f8988a) {
            return 0;
        }
        int i10 = b7.f8989b ? 1536 : 512;
        return b7.f8990c ? i10 | 2048 : i10;
    }

    public final void E0() {
        long j10;
        long j11;
        long j12;
        m();
        Q q5 = this.f8939x1;
        Bd.o oVar = q5.f8906b;
        if (!q5.n() || q5.f8883F) {
            j10 = Long.MIN_VALUE;
            j11 = Long.MIN_VALUE;
        } else {
            long min = Math.min(q5.f8922t.e(), F6.f.l(q5.f8918p, q5.j()));
            ArrayDeque arrayDeque = q5.f8912h;
            while (!arrayDeque.isEmpty() && min >= ((O) arrayDeque.getFirst()).f8873c) {
                q5.f8924w = (O) arrayDeque.remove();
            }
            O o3 = q5.f8924w;
            long j13 = min - o3.f8873c;
            long C9 = C2.P.C(o3.f8871a.f58769a, j13);
            if (arrayDeque.isEmpty()) {
                A2.v vVar = (A2.v) oVar.f1975d;
                if (vVar.i()) {
                    if (vVar.n >= 1024) {
                        long j14 = vVar.m;
                        vVar.f620j.getClass();
                        long c2 = j14 - r10.c();
                        int i10 = vVar.f618h.f567a;
                        int i11 = vVar.f617g.f567a;
                        if (i10 == i11) {
                            j13 = C2.P.Z(j13, c2, vVar.n, RoundingMode.DOWN);
                        } else {
                            j10 = Long.MIN_VALUE;
                            j13 = C2.P.Z(j13, c2 * i10, vVar.n * i11, RoundingMode.DOWN);
                        }
                    } else {
                        j10 = Long.MIN_VALUE;
                        j13 = (long) (vVar.f613c * j13);
                    }
                    O o10 = q5.f8924w;
                    j12 = o10.f8872b + j13;
                    o10.f8874d = j13 - C9;
                }
                j10 = Long.MIN_VALUE;
                O o102 = q5.f8924w;
                j12 = o102.f8872b + j13;
                o102.f8874d = j13 - C9;
            } else {
                j10 = Long.MIN_VALUE;
                O o11 = q5.f8924w;
                j12 = o11.f8872b + C9 + o11.f8874d;
            }
            long j15 = ((U) oVar.f1974c).f8953q;
            j11 = F6.f.l(q5.f8918p, j15) + j12;
            long j16 = q5.f8903Z;
            if (j15 > j16) {
                long l10 = F6.f.l(q5.f8918p, j15 - j16);
                q5.f8903Z = j15;
                q5.f8905a0 += l10;
                if (q5.b0 == null) {
                    q5.b0 = new Handler(Looper.myLooper());
                }
                q5.b0.removeCallbacksAndMessages(null);
                q5.b0.postDelayed(new A2.b(10, q5), 100L);
            }
        }
        if (j11 != j10) {
            if (!this.f8932E1) {
                j11 = Math.max(this.f8931D1, j11);
            }
            this.f8931D1 = j11;
            this.f8932E1 = false;
        }
    }

    @Override // T2.s
    public final C0487e I(T2.o oVar, androidx.media3.common.b bVar, androidx.media3.common.b bVar2) {
        C0487e b7 = oVar.b(bVar, bVar2);
        int i10 = b7.f7190e;
        if (this.f15581H == null && y0(bVar2)) {
            i10 |= 32768;
        }
        "OMX.google.raw.decoder".equals(oVar.f15548a);
        if (bVar2.f21809o > this.f8941z1) {
            i10 |= 64;
        }
        int i11 = i10;
        return new C0487e(oVar.f15548a, bVar, bVar2, i11 != 0 ? 0 : b7.f7189d, i11);
    }

    @Override // T2.s
    public final float P(float f6, androidx.media3.common.b bVar, androidx.media3.common.b[] bVarArr) {
        int i10 = -1;
        for (androidx.media3.common.b bVar2 : bVarArr) {
            int i11 = bVar2.f21787G;
            if (i11 != -1) {
                i10 = Math.max(i10, i11);
            }
        }
        if (i10 == -1) {
            return -1.0f;
        }
        return i10 * f6;
    }

    @Override // T2.s
    public final ArrayList Q(T2.i iVar, androidx.media3.common.b bVar, boolean z5) {
        l0 g8;
        int i10 = 0;
        if (bVar.n == null) {
            g8 = l0.f46302e;
        } else {
            if (this.f8939x1.h(bVar) != 0) {
                List e10 = T2.x.e("audio/raw", false, false);
                T2.o oVar = e10.isEmpty() ? null : (T2.o) e10.get(0);
                if (oVar != null) {
                    g8 = hd.J.H(oVar);
                }
            }
            g8 = T2.x.g(iVar, bVar, z5, false);
        }
        HashMap hashMap = T2.x.f15641a;
        ArrayList arrayList = new ArrayList(g8);
        Collections.sort(arrayList, new T2.t(i10, new Ag.b(5, this.f8937v1, bVar)));
        return arrayList;
    }

    @Override // T2.s
    public final long R(long j10, long j11) {
        long Z10;
        Q q5 = this.f8939x1;
        boolean z5 = q5.l() && this.f8936K1 != -9223372036854775807L;
        if (this.J1) {
            if (!q5.n()) {
                Z10 = -9223372036854775807L;
            } else if (F6.f.g(q5.f8918p)) {
                Z10 = F6.f.l(q5.f8918p, q5.f8922t.c());
            } else {
                long c2 = q5.f8922t.c();
                int d7 = AbstractC4010a.d(F6.f.b(q5.f8918p).f9020a);
                P4.y.x(d7 != -2147483647);
                Z10 = C2.P.Z(c2, 1000000L, d7, RoundingMode.DOWN);
            }
            if (this.f8934H1 && z5 && Z10 != -9223372036854775807L) {
                float min = Math.min(Z10, this.f8936K1 - j10);
                z2.H h6 = q5.f8925x;
                return Math.max(10000L, (long) ((min / (h6 != null ? h6.f58769a : 1.0f)) / 2.0f));
            }
        } else if (z5 || this.f15616g1) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // T2.s
    public final A8.a T(T2.o oVar, androidx.media3.common.b bVar, MediaCrypto mediaCrypto, float f6) {
        androidx.media3.common.b[] bVarArr = this.f7144j;
        bVarArr.getClass();
        String str = oVar.f15548a;
        "OMX.google.raw.decoder".equals(str);
        int i10 = bVar.f21809o;
        String str2 = bVar.n;
        int i11 = bVar.f21786F;
        if (bVarArr.length != 1) {
            for (androidx.media3.common.b bVar2 : bVarArr) {
                if (oVar.b(bVar, bVar2).f7189d != 0) {
                    "OMX.google.raw.decoder".equals(str);
                    i10 = Math.max(i10, bVar2.f21809o);
                }
            }
        }
        this.f8941z1 = i10;
        this.f8928A1 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        String str3 = oVar.f15550c;
        int i12 = this.f8941z1;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str3);
        mediaFormat.setInteger("channel-count", i11);
        int i13 = bVar.f21787G;
        mediaFormat.setInteger("sample-rate", i13);
        AbstractC2093y.H(mediaFormat, bVar.f21811q);
        AbstractC2093y.D(mediaFormat, "max-input-size", i12);
        mediaFormat.setInteger(RemoteMessageConst.Notification.PRIORITY, 0);
        if (f6 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f6);
        }
        if ("audio/ac4".equals(str2)) {
            Pair c2 = AbstractC0211d.c(bVar);
            if (c2 != null) {
                AbstractC2093y.D(mediaFormat, "profile", ((Integer) c2.first).intValue());
                AbstractC2093y.D(mediaFormat, "level", ((Integer) c2.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        int i14 = Build.VERSION.SDK_INT;
        C5387m c5387m = new C5387m();
        c5387m.m = z2.E.p("audio/raw");
        c5387m.f58905E = i11;
        c5387m.f58906F = i13;
        c5387m.f58907G = 4;
        if (this.f8939x1.h(new androidx.media3.common.b(c5387m)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i14 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i14 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f8935I1));
        }
        G(mediaFormat);
        this.f8930C1 = (!"audio/raw".equals(oVar.f15549b) || "audio/raw".equals(str2)) ? null : bVar;
        return A8.a.u(oVar, mediaFormat, bVar, mediaCrypto, this.f8940y1);
    }

    @Override // T2.s
    public final void U(H2.f fVar) {
        androidx.media3.common.b bVar;
        F6.f fVar2;
        if (Build.VERSION.SDK_INT < 29 || (bVar = fVar.f6102b) == null || !Objects.equals(bVar.n, "audio/opus") || !this.f15600U0) {
            return;
        }
        ByteBuffer byteBuffer = fVar.f6107g;
        byteBuffer.getClass();
        androidx.media3.common.b bVar2 = fVar.f6102b;
        bVar2.getClass();
        int i10 = bVar2.f21789I;
        if (byteBuffer.remaining() == 8) {
            int i11 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            Q q5 = this.f8939x1;
            H h6 = q5.f8922t;
            if (h6 == null || !h6.h() || (fVar2 = q5.f8918p) == null || !F6.f.b(fVar2).f9030k) {
                return;
            }
            q5.f8922t.m(i10, i11);
        }
    }

    @Override // I2.X
    public final boolean a() {
        boolean z5 = this.G1;
        this.G1 = false;
        return z5;
    }

    @Override // T2.s
    public final void a0(Exception exc) {
        AbstractC0209b.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        C0557w c0557w = this.f8938w1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new RunnableC0551p(c0557w, exc, 0));
        }
    }

    @Override // T2.s, I2.AbstractC0483a, I2.o0
    public final void b(int i10, Object obj) {
        T2.j jVar;
        Q q5 = this.f8939x1;
        if (i10 == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            if (q5.f8885H != floatValue) {
                q5.f8885H = floatValue;
                if (q5.n()) {
                    q5.f8922t.r(q5.f8885H);
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 3) {
            C5379e c5379e = (C5379e) obj;
            c5379e.getClass();
            if (q5.u.equals(c5379e)) {
                return;
            }
            q5.u = c5379e;
            if (q5.f8899V) {
                return;
            }
            q5.q();
            return;
        }
        if (i10 == 6) {
            C5380f c5380f = (C5380f) obj;
            c5380f.getClass();
            if (q5.f8896S.equals(c5380f)) {
                return;
            }
            if (q5.f8922t != null) {
                q5.f8896S.getClass();
            }
            q5.f8896S = c5380f;
            return;
        }
        if (i10 == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            q5.f8897T = audioDeviceInfo;
            H h6 = q5.f8922t;
            if (h6 != null) {
                h6.q(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i10 == 16) {
            obj.getClass();
            this.f8935I1 = ((Integer) obj).intValue();
            T2.l lVar = this.f15587N;
            if (lVar != null && Build.VERSION.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.f8935I1));
                lVar.b(bundle);
                return;
            }
            return;
        }
        if (i10 == 9) {
            obj.getClass();
            q5.f8926y = ((Boolean) obj).booleanValue();
            O o3 = new O(q5.u() ? z2.H.f58768d : q5.f8925x, -9223372036854775807L, -9223372036854775807L);
            if (q5.n()) {
                q5.f8923v = o3;
                return;
            } else {
                q5.f8924w = o3;
                return;
            }
        }
        if (i10 == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (q5.f8895R) {
                if (q5.f8894Q == intValue) {
                    q5.f8895R = false;
                }
                if (Build.VERSION.SDK_INT >= 35 || (jVar = this.f8940y1) == null) {
                    return;
                }
                jVar.d(intValue);
                return;
            }
            if (q5.f8894Q != intValue) {
                q5.f8894Q = intValue;
                q5.f8893P = intValue != 0;
                q5.q();
            }
            if (Build.VERSION.SDK_INT >= 35) {
                return;
            } else {
                return;
            }
        }
        if (i10 == 19) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            AtomicInteger atomicInteger = Q.c0;
            if (intValue2 == 0 || intValue2 == -1) {
                intValue2 = -1;
            }
            if (q5.f8898U == intValue2) {
                return;
            }
            q5.f8898U = intValue2;
            q5.q();
            return;
        }
        if (i10 != 20) {
            super.b(i10, obj);
            return;
        }
        obj.getClass();
        InterfaceC0550o interfaceC0550o = (InterfaceC0550o) obj;
        if (interfaceC0550o.equals(q5.f8920r)) {
            return;
        }
        ((I) q5.f8920r).d();
        q5.f8920r = interfaceC0550o;
        L l10 = q5.f8921s;
        if (l10 != null) {
            I i11 = (I) interfaceC0550o;
            i11.f();
            if (i11.f8835e == null) {
                C0223p c0223p = new C0223p(Thread.currentThread());
                i11.f8835e = c0223p;
                c0223p.f2367i = false;
            }
            i11.f8835e.a(l10);
        }
        q5.q();
    }

    @Override // T2.s
    public final void b0(String str, long j10, long j11) {
        C0557w c0557w = this.f8938w1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new RunnableC0555u(0, j10, j11, c0557w, str));
        }
    }

    @Override // I2.X
    public final z2.H c() {
        return this.f8939x1.f8925x;
    }

    @Override // T2.s
    public final void c0(C0485c c0485c) {
        C0557w c0557w = this.f8938w1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new Aa.c(17, c0557w, c0485c));
        }
    }

    @Override // I2.X
    public final long d() {
        if (this.f7142h == 2) {
            E0();
        }
        return this.f8931D1;
    }

    @Override // T2.s
    public final void d0(String str) {
        C0557w c0557w = this.f8938w1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new Aa.c(16, c0557w, str));
        }
    }

    @Override // I2.X
    public final void e(z2.H h6) {
        Q q5 = this.f8939x1;
        q5.getClass();
        q5.f8925x = new z2.H(C2.P.i(h6.f58769a, 0.1f, 8.0f), C2.P.i(h6.f58770b, 0.1f, 8.0f));
        if (q5.u()) {
            if (q5.n()) {
                q5.f8922t.o(q5.f8925x);
                q5.f8925x = q5.f8922t.d();
                return;
            }
            return;
        }
        O o3 = new O(h6, -9223372036854775807L, -9223372036854775807L);
        if (q5.n()) {
            q5.f8923v = o3;
        } else {
            q5.f8924w = o3;
        }
    }

    @Override // T2.s
    public final C0487e e0(io.sentry.internal.debugmeta.b bVar) {
        androidx.media3.common.b bVar2 = (androidx.media3.common.b) bVar.f49153c;
        bVar2.getClass();
        this.f8929B1 = bVar2;
        C0487e e02 = super.e0(bVar);
        C0557w c0557w = this.f8938w1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new Ch.b(c0557w, bVar2, e02, 3));
        }
        return e02;
    }

    @Override // T2.s
    public final void f0(androidx.media3.common.b bVar, MediaFormat mediaFormat) {
        androidx.media3.common.b bVar2 = this.f8930C1;
        int[] iArr = null;
        if (bVar2 != null) {
            bVar = bVar2;
        } else if (this.f15587N != null) {
            mediaFormat.getClass();
            int integer = "audio/raw".equals(bVar.n) ? bVar.f21788H : mediaFormat.containsKey("pcm-encoding") ? mediaFormat.getInteger("pcm-encoding") : mediaFormat.containsKey("v-bits-per-sample") ? C2.P.E(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            C5387m c5387m = new C5387m();
            c5387m.m = z2.E.p("audio/raw");
            c5387m.f58907G = integer;
            c5387m.f58908H = bVar.f21789I;
            c5387m.f58909I = bVar.f21790J;
            c5387m.f58925k = bVar.f21808l;
            c5387m.f58915a = bVar.f21797a;
            c5387m.f58916b = bVar.f21798b;
            c5387m.f58917c = hd.J.D(bVar.f21799c);
            c5387m.f58918d = bVar.f21800d;
            c5387m.f58919e = bVar.f21801e;
            c5387m.f58920f = bVar.f21802f;
            c5387m.f58905E = mediaFormat.getInteger("channel-count");
            c5387m.f58906F = mediaFormat.getInteger("sample-rate");
            bVar = new androidx.media3.common.b(c5387m);
            if (this.f8928A1) {
                iArr = AbstractC4011b.r(bVar.f21786F);
            }
        }
        try {
            int i10 = Build.VERSION.SDK_INT;
            Q q5 = this.f8939x1;
            if (i10 >= 29) {
                boolean z5 = true;
                if (this.f15600U0) {
                    s0 s0Var = this.f7138d;
                    s0Var.getClass();
                    if (s0Var.f7350a != 0) {
                        s0 s0Var2 = this.f7138d;
                        s0Var2.getClass();
                        int i11 = s0Var2.f7350a;
                        q5.getClass();
                        if (i10 < 29) {
                            z5 = false;
                        }
                        P4.y.x(z5);
                        q5.f8913i = i11;
                    }
                }
                q5.getClass();
                if (i10 < 29) {
                    z5 = false;
                }
                P4.y.x(z5);
                q5.f8913i = 0;
            }
            q5.c(bVar, iArr);
        } catch (x e10) {
            throw g(e10, e10.f9057a, false, 5001);
        }
    }

    @Override // T2.s
    public final void g0() {
        this.f8939x1.getClass();
    }

    @Override // T2.s
    public final void i0() {
        this.f8939x1.f8882E = true;
    }

    @Override // I2.AbstractC0483a
    public final X j() {
        return this;
    }

    @Override // I2.AbstractC0483a
    public final String k() {
        return "MediaCodecAudioRenderer";
    }

    @Override // T2.s
    public final boolean l0(long j10, long j11, T2.l lVar, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z5, boolean z6, androidx.media3.common.b bVar) {
        int i13;
        int i14;
        byteBuffer.getClass();
        this.f8936K1 = -9223372036854775807L;
        if (this.f8930C1 != null && (i11 & 2) != 0) {
            lVar.getClass();
            lVar.k(i10);
            return true;
        }
        Q q5 = this.f8939x1;
        if (z5) {
            if (lVar != null) {
                lVar.k(i10);
            }
            this.f15620k1.f7178f += i12;
            q5.f8882E = true;
            return true;
        }
        try {
            if (!q5.k(j12, byteBuffer, i12)) {
                this.f8936K1 = j12;
                return false;
            }
            if (lVar != null) {
                lVar.k(i10);
            }
            this.f15620k1.f7177e += i12;
            return true;
        } catch (A e10) {
            if (this.f15600U0) {
                s0 s0Var = this.f7138d;
                s0Var.getClass();
                if (s0Var.f7350a != 0) {
                    i14 = 5003;
                    throw g(e10, bVar, e10.f8791b, i14);
                }
            }
            i14 = 5002;
            throw g(e10, bVar, e10.f8791b, i14);
        } catch (y e11) {
            androidx.media3.common.b bVar2 = this.f8929B1;
            if (this.f15600U0) {
                s0 s0Var2 = this.f7138d;
                s0Var2.getClass();
                if (s0Var2.f7350a != 0) {
                    i13 = 5004;
                    throw g(e11, bVar2, e11.f9058a, i13);
                }
            }
            i13 = 5001;
            throw g(e11, bVar2, e11.f9058a, i13);
        }
    }

    @Override // I2.AbstractC0483a
    public final boolean m() {
        if (!this.f15616g1) {
            return false;
        }
        Q q5 = this.f8939x1;
        if (q5.n()) {
            return q5.f8889L && !q5.l();
        }
        return true;
    }

    @Override // I2.AbstractC0483a
    public final boolean o() {
        return this.f8939x1.l();
    }

    @Override // T2.s
    public final void o0() {
        try {
            Q q5 = this.f8939x1;
            if (!q5.f8889L && q5.n() && q5.e()) {
                q5.o();
                q5.f8889L = true;
            }
            long j10 = this.f15621l1.f15572e;
            if (j10 != -9223372036854775807L) {
                this.f8936K1 = j10;
            }
        } catch (A e10) {
            throw g(e10, e10.f8792c, e10.f8791b, this.f15600U0 ? 5003 : 5002);
        }
    }

    @Override // T2.s, I2.AbstractC0483a
    public final void p() {
        C0557w c0557w = this.f8938w1;
        this.f8933F1 = true;
        this.f8929B1 = null;
        this.f8936K1 = -9223372036854775807L;
        this.f8934H1 = false;
        try {
            this.f8939x1.f();
            try {
                super.p();
            } finally {
            }
        } catch (Throwable th2) {
            try {
                super.p();
                throw th2;
            } finally {
            }
        }
    }

    @Override // I2.AbstractC0483a
    public final void q(boolean z5, boolean z6) {
        C0486d c0486d = new C0486d();
        this.f15620k1 = c0486d;
        C0557w c0557w = this.f8938w1;
        Handler handler = c0557w.f9055a;
        if (handler != null) {
            handler.post(new RunnableC0552q(c0557w, c0486d, 1));
        }
        s0 s0Var = this.f7138d;
        s0Var.getClass();
        boolean z10 = s0Var.f7351b;
        Q q5 = this.f8939x1;
        if (z10) {
            P4.y.x(q5.f8893P);
            if (!q5.f8899V) {
                q5.f8899V = true;
                q5.q();
            }
        } else if (q5.f8899V) {
            q5.f8899V = false;
            q5.q();
        }
        J2.i iVar = this.f7140f;
        iVar.getClass();
        q5.m = iVar;
        C2.I i10 = this.f7141g;
        i10.getClass();
        ((I) q5.f8920r).f8836f = i10;
    }

    @Override // T2.s, I2.AbstractC0483a
    public final void r(long j10, boolean z5, boolean z6) {
        super.r(j10, z5, z6);
        this.f8939x1.f();
        this.f8931D1 = j10;
        this.f8936K1 = -9223372036854775807L;
        this.G1 = false;
        this.f8934H1 = false;
        this.f8932E1 = true;
    }

    @Override // I2.AbstractC0483a
    public final void s() {
        T2.j jVar;
        ((I) this.f8939x1.f8920r).d();
        if (Build.VERSION.SDK_INT < 35 || (jVar = this.f8940y1) == null) {
            return;
        }
        jVar.b();
    }

    @Override // I2.AbstractC0483a
    public final void t() {
        Q q5 = this.f8939x1;
        this.G1 = false;
        this.f8934H1 = false;
        this.f8936K1 = -9223372036854775807L;
        try {
            try {
                this.f15600U0 = false;
                p0();
                n0();
            } finally {
                Fi.N.z(this.f15581H, null);
                this.f15581H = null;
            }
        } finally {
            if (this.f8933F1) {
                this.f8933F1 = false;
                q5.r();
            }
        }
    }

    @Override // I2.AbstractC0483a
    public final void u() {
        Q q5 = this.f8939x1;
        q5.f8892O = true;
        if (q5.n()) {
            q5.f8922t.k();
        }
        this.J1 = true;
    }

    @Override // I2.AbstractC0483a
    public final void v() {
        E0();
        this.J1 = false;
        Q q5 = this.f8939x1;
        q5.f8892O = false;
        if (q5.n()) {
            q5.f8922t.j();
        }
        this.f8934H1 = false;
    }

    @Override // T2.s
    public final boolean y0(androidx.media3.common.b bVar) {
        s0 s0Var = this.f7138d;
        s0Var.getClass();
        if (s0Var.f7350a != 0) {
            int D02 = D0(bVar);
            if ((D02 & 512) != 0) {
                s0 s0Var2 = this.f7138d;
                s0Var2.getClass();
                if (s0Var2.f7350a == 2 || (D02 & 1024) != 0 || (bVar.f21789I == 0 && bVar.f21790J == 0)) {
                    return true;
                }
            }
        }
        return this.f8939x1.h(bVar) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if ((r7.isEmpty() ? null : (T2.o) r7.get(0)) != null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    @Override // T2.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int z0(T2.i r19, androidx.media3.common.b r20) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.S.z0(T2.i, androidx.media3.common.b):int");
    }
}
