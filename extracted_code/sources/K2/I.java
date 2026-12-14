package K2;

import C2.C0223p;
import Em.X;
import Rd.A0;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import z2.C5379e;

/* loaded from: classes.dex */
public final class I implements InterfaceC0550o {

    /* renamed from: a, reason: collision with root package name */
    public final Context f8831a;

    /* renamed from: b, reason: collision with root package name */
    public final N f8832b;

    /* renamed from: c, reason: collision with root package name */
    public final Ae.d f8833c;

    /* renamed from: d, reason: collision with root package name */
    public final C3.c f8834d;

    /* renamed from: e, reason: collision with root package name */
    public C0223p f8835e;

    /* renamed from: f, reason: collision with root package name */
    public C2.I f8836f;

    /* renamed from: g, reason: collision with root package name */
    public C0537b f8837g;

    /* renamed from: h, reason: collision with root package name */
    public C0540e f8838h;

    /* renamed from: i, reason: collision with root package name */
    public Looper f8839i;

    /* renamed from: j, reason: collision with root package name */
    public Context f8840j;

    public I(X x10) {
        Context context = (Context) x10.f4418b;
        this.f8831a = context;
        Ae.d dVar = (Ae.d) x10.f4419c;
        dVar.getClass();
        this.f8833c = dVar;
        this.f8832b = (N) x10.f4420d;
        this.f8837g = (C0537b) x10.f4421e;
        this.f8834d = context == null ? null : new C3.c(this);
        this.f8836f = C2.I.f2278a;
    }

    public final H a(C0549n c0549n) {
        Context context;
        Context context2;
        try {
            int i10 = c0549n.f9027h;
            int i11 = c0549n.f9028i;
            if (i11 == -1 || (context2 = this.f8831a) == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context3 = this.f8840j;
                if (context3 != null) {
                    if (context3.getDeviceId() != i11) {
                    }
                    context = this.f8840j;
                    i10 = 0;
                }
                this.f8840j = context2.createDeviceContext(i11);
                context = this.f8840j;
                i10 = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(c0549n.f9023d ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : c0549n.f9026g.a()).setAudioFormat(new AudioFormat.Builder().setSampleRate(c0549n.f9021b).setChannelMask(c0549n.f9022c).setEncoding(c0549n.f9020a).build()).setTransferMode(1).setBufferSizeInBytes(c0549n.f9025f).setSessionId(i10);
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 29) {
                sessionId.setOffloadedPlayback(c0549n.f9024e);
            }
            if (i12 >= 34 && context != null) {
                sessionId.setContext(context);
            }
            AudioTrack build = sessionId.build();
            if (build.getState() == 1) {
                return new H(build, c0549n, this.f8834d, this.f8836f);
            }
            try {
                build.release();
            } catch (Exception unused) {
            }
            throw new C0547l();
        } catch (IllegalArgumentException e10) {
            e = e10;
            throw new C0547l(e);
        } catch (UnsupportedOperationException e11) {
            e = e11;
            throw new C0547l(e);
        }
    }

    public final C0546k b(C0544i c0544i) {
        e(c0544i);
        androidx.media3.common.b bVar = c0544i.f8993a;
        C5379e c5379e = c0544i.f8994b;
        C0541f s6 = this.f8833c.s(bVar, c5379e);
        C0545j c0545j = new C0545j();
        String str = bVar.n;
        int i10 = bVar.f21788H;
        int i11 = 0;
        if (!Objects.equals(str, "audio/raw") ? this.f8837g.d(bVar, c5379e) != null : i10 == 2) {
            i11 = 2;
        }
        c0545j.b(i11);
        c0545j.c(s6.f8988a);
        c0545j.d(s6.f8989b);
        c0545j.e(s6.f8990c);
        return c0545j.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final K2.C0549n c(K2.C0544i r25) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.I.c(K2.i):K2.n");
    }

    public final void d() {
        C0223p c0223p = this.f8835e;
        if (c0223p != null) {
            c0223p.d();
        }
        C0540e c0540e = this.f8838h;
        if (c0540e != null) {
            Context context = c0540e.f8977a;
            if (c0540e.f8986j) {
                c0540e.f8983g = null;
                A2.k.t(context).unregisterAudioDeviceCallback(c0540e.f8980d);
                context.unregisterReceiver(c0540e.f8981e);
                C0539d c0539d = c0540e.f8982f;
                if (c0539d != null) {
                    c0539d.b();
                }
                c0540e.f8986j = false;
            }
        }
    }

    public final void e(C0544i c0544i) {
        Context context;
        C0537b b7;
        AudioDeviceInfo audioDeviceInfo = c0544i.f8995c;
        C5379e c5379e = c0544i.f8994b;
        f();
        C0540e c0540e = this.f8838h;
        if (c0540e == null && (context = this.f8831a) != null) {
            C0540e c0540e2 = new C0540e(context, new B5.K(7, this), c5379e, audioDeviceInfo);
            this.f8838h = c0540e2;
            if (c0540e2.f8986j) {
                b7 = c0540e2.f8983g;
                b7.getClass();
            } else {
                c0540e2.f8986j = true;
                C0539d c0539d = c0540e2.f8982f;
                if (c0539d != null) {
                    c0539d.a();
                }
                Context context2 = c0540e2.f8977a;
                AudioManager t9 = A2.k.t(context2);
                C0538c c0538c = c0540e2.f8980d;
                Handler handler = c0540e2.f8979c;
                t9.registerAudioDeviceCallback(c0538c, handler);
                b7 = C0537b.b(context2, context2.registerReceiver(c0540e2.f8981e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), c0540e2.f8985i, c0540e2.f8984h);
                c0540e2.f8983g = b7;
            }
            this.f8837g = b7;
        } else if (c0540e != null) {
            if (audioDeviceInfo != null && !audioDeviceInfo.equals(c0540e.f8984h)) {
                c0540e.f8984h = audioDeviceInfo;
                c0540e.a(C0537b.c(c0540e.f8977a, c0540e.f8985i, audioDeviceInfo));
            }
            C0540e c0540e3 = this.f8838h;
            if (!Objects.equals(c5379e, c0540e3.f8985i)) {
                c0540e3.f8985i = c5379e;
                c0540e3.a(C0537b.c(c0540e3.f8977a, c5379e, c0540e3.f8984h));
            }
        }
        this.f8837g.getClass();
    }

    public final void f() {
        if (this.f8831a == null) {
            return;
        }
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f8839i;
        boolean z5 = looper == null || looper == myLooper;
        String name = looper == null ? "null" : looper.getThread().getName();
        String name2 = myLooper != null ? myLooper.getThread().getName() : "null";
        if (!z5) {
            throw new IllegalStateException(A0.C("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", name, name2));
        }
        this.f8839i = myLooper;
    }
}
