package qg;

import Cm.l;
import android.content.Context;
import android.media.MediaRecorder;
import java.util.ArrayList;
import kg.C4044d;
import kg.EnumC4045e;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rg.C4721b;

/* renamed from: qg.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4665c implements InterfaceC4664b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f54405a;

    /* renamed from: b, reason: collision with root package name */
    public final C4721b f54406b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f54407c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f54408d;

    /* renamed from: e, reason: collision with root package name */
    public MediaRecorder f54409e;

    /* renamed from: f, reason: collision with root package name */
    public double f54410f;

    /* renamed from: g, reason: collision with root package name */
    public C4044d f54411g;

    public C4665c(Context context, C4721b recorderStateStreamHandler) {
        Intrinsics.d(context, "context");
        Intrinsics.d(recorderStateStreamHandler, "recorderStateStreamHandler");
        this.f54405a = context;
        this.f54406b = recorderStateStreamHandler;
        this.f54410f = -160.0d;
    }

    @Override // qg.InterfaceC4664b
    public final ArrayList a() {
        double d7;
        if (this.f54407c) {
            Intrinsics.checkNotNull(this.f54409e);
            d7 = Math.log10(r2.getMaxAmplitude() / 32768.0d) * 20;
            if (d7 > this.f54410f) {
                this.f54410f = d7;
            }
        } else {
            d7 = -160.0d;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Double.valueOf(d7));
        arrayList.add(Double.valueOf(this.f54410f));
        return arrayList;
    }

    @Override // qg.InterfaceC4664b
    public final boolean b() {
        return this.f54408d;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    @Override // qg.InterfaceC4664b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(kg.C4044d r11) {
        /*
            r10 = this;
            kg.a r0 = r11.f50699r
            r10.f()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 >= r2) goto L11
            android.media.MediaRecorder r2 = new android.media.MediaRecorder
            r2.<init>()
            goto L19
        L11:
            android.media.MediaRecorder r2 = new android.media.MediaRecorder
            android.content.Context r2 = r10.f54405a
            android.media.MediaRecorder r2 = I1.d.b(r2)
        L19:
            int r3 = r11.f50695l
            r2.setAudioSource(r3)
            int r3 = r11.f50685b
            r2.setAudioEncodingBitRate(r3)
            int r3 = r11.f50686c
            r2.setAudioSamplingRate(r3)
            int r3 = r11.f50697p
            r4 = 1
            if (r4 >= r3) goto L2e
            goto L2f
        L2e:
            r3 = r4
        L2f:
            r5 = 2
            if (r5 <= r3) goto L33
            goto L34
        L33:
            r3 = r5
        L34:
            r2.setAudioChannels(r3)
            int r3 = r0.ordinal()
            r6 = 29
            r7 = 7
            r8 = 4
            r9 = 3
            if (r3 == 0) goto L53
            if (r3 == r4) goto L53
            if (r3 == r5) goto L53
            if (r3 == r9) goto L55
            if (r3 == r8) goto L55
            if (r3 == r7) goto L4e
            r3 = 0
            goto L56
        L4e:
            if (r1 < r6) goto L53
            r3 = 11
            goto L56
        L53:
            r3 = r5
            goto L56
        L55:
            r3 = r4
        L56:
            r2.setOutputFormat(r3)
            int r0 = r0.ordinal()
            if (r0 == 0) goto L69
            if (r0 == r4) goto L73
            if (r0 == r5) goto L71
            if (r0 == r9) goto L74
            if (r0 == r8) goto L6f
            if (r0 == r7) goto L6b
        L69:
            r4 = r9
            goto L74
        L6b:
            if (r1 < r6) goto L69
            r4 = r7
            goto L74
        L6f:
            r4 = r5
            goto L74
        L71:
            r4 = r8
            goto L74
        L73:
            r4 = 5
        L74:
            r2.setAudioEncoder(r4)
            java.lang.String r0 = r11.f50684a
            r2.setOutputFile(r0)
            r2.prepare()     // Catch: java.lang.IllegalStateException -> L8c java.io.IOException -> L8e
            r2.start()     // Catch: java.lang.IllegalStateException -> L8c java.io.IOException -> L8e
            r10.f54411g = r11     // Catch: java.lang.IllegalStateException -> L8c java.io.IOException -> L8e
            r10.f54409e = r2     // Catch: java.lang.IllegalStateException -> L8c java.io.IOException -> L8e
            kg.e r11 = kg.EnumC4045e.f50701c     // Catch: java.lang.IllegalStateException -> L8c java.io.IOException -> L8e
            r10.g(r11)     // Catch: java.lang.IllegalStateException -> L8c java.io.IOException -> L8e
            return
        L8c:
            r11 = move-exception
            goto L90
        L8e:
            r11 = move-exception
            goto L99
        L90:
            r2.release()
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>(r11)
            throw r0
        L99:
            r2.release()
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qg.C4665c.c(kg.d):void");
    }

    @Override // qg.InterfaceC4664b
    public final void cancel() {
        f();
        C4044d c4044d = this.f54411g;
        l.u(c4044d != null ? c4044d.f50684a : null);
    }

    @Override // qg.InterfaceC4664b
    public final boolean d() {
        return this.f54407c;
    }

    @Override // qg.InterfaceC4664b
    public final void dispose() {
        f();
    }

    @Override // qg.InterfaceC4664b
    public final void e(Function1 function1) {
        f();
        C4044d c4044d = this.f54411g;
        function1.invoke(c4044d != null ? c4044d.f50684a : null);
    }

    public final void f() {
        MediaRecorder mediaRecorder = this.f54409e;
        if (mediaRecorder != null) {
            try {
            } catch (RuntimeException unused) {
            } catch (Throwable th2) {
                MediaRecorder mediaRecorder2 = this.f54409e;
                Intrinsics.checkNotNull(mediaRecorder2);
                mediaRecorder2.reset();
                MediaRecorder mediaRecorder3 = this.f54409e;
                Intrinsics.checkNotNull(mediaRecorder3);
                mediaRecorder3.release();
                this.f54409e = null;
                throw th2;
            }
            if (!this.f54407c) {
                if (this.f54408d) {
                }
                MediaRecorder mediaRecorder4 = this.f54409e;
                Intrinsics.checkNotNull(mediaRecorder4);
                mediaRecorder4.reset();
                MediaRecorder mediaRecorder5 = this.f54409e;
                Intrinsics.checkNotNull(mediaRecorder5);
                mediaRecorder5.release();
                this.f54409e = null;
            }
            Intrinsics.checkNotNull(mediaRecorder);
            mediaRecorder.stop();
            MediaRecorder mediaRecorder42 = this.f54409e;
            Intrinsics.checkNotNull(mediaRecorder42);
            mediaRecorder42.reset();
            MediaRecorder mediaRecorder52 = this.f54409e;
            Intrinsics.checkNotNull(mediaRecorder52);
            mediaRecorder52.release();
            this.f54409e = null;
        }
        g(EnumC4045e.f50702d);
        this.f54410f = -160.0d;
    }

    public final void g(EnumC4045e enumC4045e) {
        int ordinal = enumC4045e.ordinal();
        C4721b c4721b = this.f54406b;
        if (ordinal == 0) {
            this.f54407c = true;
            this.f54408d = true;
            c4721b.a(EnumC4045e.f50700b);
        } else if (ordinal == 1) {
            this.f54407c = true;
            this.f54408d = false;
            c4721b.a(EnumC4045e.f50701c);
        } else {
            if (ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.f54407c = false;
            this.f54408d = false;
            c4721b.a(EnumC4045e.f50702d);
        }
    }

    @Override // qg.InterfaceC4664b
    public final void pause() {
        MediaRecorder mediaRecorder = this.f54409e;
        if (mediaRecorder != null) {
            try {
                if (this.f54407c) {
                    Intrinsics.checkNotNull(mediaRecorder);
                    mediaRecorder.pause();
                    g(EnumC4045e.f50700b);
                }
            } catch (IllegalStateException e10) {
                kotlin.text.l.Y0("\n                        Did you call pause() before before start() or after stop()?\n                        " + e10.getMessage() + "\n                        ");
            }
        }
    }

    @Override // qg.InterfaceC4664b
    public final void resume() {
        MediaRecorder mediaRecorder = this.f54409e;
        if (mediaRecorder != null) {
            try {
                if (this.f54408d) {
                    Intrinsics.checkNotNull(mediaRecorder);
                    mediaRecorder.resume();
                    g(EnumC4045e.f50701c);
                }
            } catch (IllegalStateException e10) {
                kotlin.text.l.Y0("\n                        Did you call resume() before before start() or after stop()?\n                        " + e10.getMessage() + "\n                        ");
            }
        }
    }
}
