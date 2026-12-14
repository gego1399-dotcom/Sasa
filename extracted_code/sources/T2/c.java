package T2;

import C2.P;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import i3.C3674j;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c implements l {

    /* renamed from: a, reason: collision with root package name */
    public final MediaCodec f15506a;

    /* renamed from: b, reason: collision with root package name */
    public final f f15507b;

    /* renamed from: c, reason: collision with root package name */
    public final m f15508c;

    /* renamed from: d, reason: collision with root package name */
    public final j f15509d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f15510e;

    /* renamed from: f, reason: collision with root package name */
    public int f15511f = 0;

    public c(MediaCodec mediaCodec, HandlerThread handlerThread, m mVar, j jVar) {
        this.f15506a = mediaCodec;
        this.f15507b = new f(handlerThread);
        this.f15508c = mVar;
        this.f15509d = jVar;
    }

    public static void s(c cVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        j jVar;
        f fVar = cVar.f15507b;
        MediaCodec mediaCodec = cVar.f15506a;
        HandlerThread handlerThread = fVar.f15526b;
        P4.y.x(fVar.f15527c == null);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        mediaCodec.setCallback(fVar, handler);
        fVar.f15527c = handler;
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, i10);
        Trace.endSection();
        cVar.f15508c.start();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (jVar = cVar.f15509d) != null) {
            jVar.a(mediaCodec);
        }
        cVar.f15511f = 1;
    }

    public static String t(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    @Override // T2.l
    public final void a(int i10, H2.b bVar, long j10, int i11) {
        this.f15508c.a(i10, bVar, j10, i11);
    }

    @Override // T2.l
    public final void b(Bundle bundle) {
        this.f15508c.b(bundle);
    }

    @Override // T2.l
    public final void c(int i10, int i11, int i12, long j10) {
        this.f15508c.c(i10, i11, i12, j10);
    }

    @Override // T2.l
    public final MediaFormat d() {
        MediaFormat mediaFormat;
        f fVar = this.f15507b;
        synchronized (fVar.f15525a) {
            try {
                mediaFormat = fVar.f15532h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mediaFormat;
    }

    @Override // T2.l
    public final void e() {
        this.f15506a.detachOutputSurface();
    }

    @Override // T2.l
    public final void f(int i10) {
        this.f15506a.setVideoScalingMode(i10);
    }

    @Override // T2.l
    public final void flush() {
        this.f15508c.flush();
        this.f15506a.flush();
        f fVar = this.f15507b;
        synchronized (fVar.f15525a) {
            fVar.f15536l++;
            Handler handler = fVar.f15527c;
            String str = P.f2293a;
            handler.post(new A2.b(19, fVar));
        }
        this.f15506a.start();
    }

    @Override // T2.l
    public final ByteBuffer g(int i10) {
        return this.f15506a.getInputBuffer(i10);
    }

    @Override // T2.l
    public final void h(Surface surface) {
        this.f15506a.setOutputSurface(surface);
    }

    @Override // T2.l
    public final void i(p pVar) {
        f fVar = this.f15507b;
        Aa.c cVar = new Aa.c(29, this, pVar);
        synchronized (fVar.f15525a) {
            fVar.b();
            cVar.run();
        }
    }

    @Override // T2.l
    public final boolean j(P2.u uVar) {
        f fVar = this.f15507b;
        synchronized (fVar.f15525a) {
            fVar.f15537o = uVar;
        }
        return true;
    }

    @Override // T2.l
    public final void k(int i10) {
        this.f15506a.releaseOutputBuffer(i10, false);
    }

    @Override // T2.l
    public final void l(C3674j c3674j, Handler handler) {
        this.f15506a.setOnFrameRenderedListener(new a(this, c3674j, 0), handler);
    }

    @Override // T2.l
    public final void m(int i10, long j10) {
        this.f15506a.releaseOutputBuffer(i10, j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[Catch: all -> 0x0024, DONT_GENERATE, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000a, B:6:0x0017, B:12:0x0022, B:15:0x0026, B:20:0x0040, B:23:0x0034, B:24:0x0042, B:25:0x0047), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000a, B:6:0x0017, B:12:0x0022, B:15:0x0026, B:20:0x0040, B:23:0x0034, B:24:0x0042, B:25:0x0047), top: B:3:0x000a }] */
    @Override // T2.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int n() {
        /*
            r7 = this;
            T2.m r0 = r7.f15508c
            r0.p()
            T2.f r0 = r7.f15507b
            java.lang.Object r1 = r0.f15525a
            monitor-enter(r1)
            r0.b()     // Catch: java.lang.Throwable -> L24
            long r2 = r0.f15536l     // Catch: java.lang.Throwable -> L24
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 > 0) goto L1e
            boolean r2 = r0.m     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L1c
            goto L1e
        L1c:
            r2 = r3
            goto L1f
        L1e:
            r2 = r4
        L1f:
            r5 = -1
            if (r2 == 0) goto L26
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            return r5
        L24:
            r0 = move-exception
            goto L48
        L26:
            Ac.h r0 = r0.f15528d     // Catch: java.lang.Throwable -> L24
            int r2 = r0.f746b     // Catch: java.lang.Throwable -> L24
            int r6 = r0.f747c     // Catch: java.lang.Throwable -> L24
            if (r2 != r6) goto L2f
            r3 = r4
        L2f:
            if (r3 == 0) goto L32
            goto L40
        L32:
            if (r2 == r6) goto L42
            java.lang.Object r3 = r0.f749e     // Catch: java.lang.Throwable -> L24
            int[] r3 = (int[]) r3     // Catch: java.lang.Throwable -> L24
            r5 = r3[r2]     // Catch: java.lang.Throwable -> L24
            int r2 = r2 + r4
            int r3 = r0.f748d     // Catch: java.lang.Throwable -> L24
            r2 = r2 & r3
            r0.f746b = r2     // Catch: java.lang.Throwable -> L24
        L40:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            return r5
        L42:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException     // Catch: java.lang.Throwable -> L24
            r0.<init>()     // Catch: java.lang.Throwable -> L24
            throw r0     // Catch: java.lang.Throwable -> L24
        L48:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.c.n():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[Catch: all -> 0x0024, DONT_GENERATE, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000a, B:6:0x0017, B:12:0x0022, B:15:0x0027, B:19:0x0032, B:22:0x0036, B:24:0x0044, B:25:0x006b, B:29:0x0061, B:30:0x006d, B:31:0x0072), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0027 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000a, B:6:0x0017, B:12:0x0022, B:15:0x0027, B:19:0x0032, B:22:0x0036, B:24:0x0044, B:25:0x006b, B:29:0x0061, B:30:0x006d, B:31:0x0072), top: B:3:0x000a }] */
    @Override // T2.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int o(android.media.MediaCodec.BufferInfo r11) {
        /*
            r10 = this;
            T2.m r0 = r10.f15508c
            r0.p()
            T2.f r0 = r10.f15507b
            java.lang.Object r1 = r0.f15525a
            monitor-enter(r1)
            r0.b()     // Catch: java.lang.Throwable -> L24
            long r2 = r0.f15536l     // Catch: java.lang.Throwable -> L24
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 > 0) goto L1e
            boolean r2 = r0.m     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L1c
            goto L1e
        L1c:
            r2 = r3
            goto L1f
        L1e:
            r2 = r4
        L1f:
            r5 = -1
            if (r2 == 0) goto L27
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            return r5
        L24:
            r0 = move-exception
            r11 = r0
            goto L73
        L27:
            Ac.h r2 = r0.f15529e     // Catch: java.lang.Throwable -> L24
            int r6 = r2.f746b     // Catch: java.lang.Throwable -> L24
            int r7 = r2.f747c     // Catch: java.lang.Throwable -> L24
            if (r6 != r7) goto L30
            r3 = r4
        L30:
            if (r3 == 0) goto L34
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            return r5
        L34:
            if (r6 == r7) goto L6d
            java.lang.Object r3 = r2.f749e     // Catch: java.lang.Throwable -> L24
            int[] r3 = (int[]) r3     // Catch: java.lang.Throwable -> L24
            r3 = r3[r6]     // Catch: java.lang.Throwable -> L24
            int r6 = r6 + r4
            int r4 = r2.f748d     // Catch: java.lang.Throwable -> L24
            r4 = r4 & r6
            r2.f746b = r4     // Catch: java.lang.Throwable -> L24
            if (r3 < 0) goto L5e
            android.media.MediaFormat r2 = r0.f15532h     // Catch: java.lang.Throwable -> L24
            r2.getClass()     // Catch: java.lang.Throwable -> L24
            java.util.ArrayDeque r0 = r0.f15530f     // Catch: java.lang.Throwable -> L24
            java.lang.Object r0 = r0.remove()     // Catch: java.lang.Throwable -> L24
            android.media.MediaCodec$BufferInfo r0 = (android.media.MediaCodec.BufferInfo) r0     // Catch: java.lang.Throwable -> L24
            int r5 = r0.offset     // Catch: java.lang.Throwable -> L24
            int r6 = r0.size     // Catch: java.lang.Throwable -> L24
            long r7 = r0.presentationTimeUs     // Catch: java.lang.Throwable -> L24
            int r9 = r0.flags     // Catch: java.lang.Throwable -> L24
            r4 = r11
            r4.set(r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L24
            goto L6b
        L5e:
            r11 = -2
            if (r3 != r11) goto L6b
            java.util.ArrayDeque r11 = r0.f15531g     // Catch: java.lang.Throwable -> L24
            java.lang.Object r11 = r11.remove()     // Catch: java.lang.Throwable -> L24
            android.media.MediaFormat r11 = (android.media.MediaFormat) r11     // Catch: java.lang.Throwable -> L24
            r0.f15532h = r11     // Catch: java.lang.Throwable -> L24
        L6b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            return r3
        L6d:
            java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException     // Catch: java.lang.Throwable -> L24
            r11.<init>()     // Catch: java.lang.Throwable -> L24
            throw r11     // Catch: java.lang.Throwable -> L24
        L73:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.c.o(android.media.MediaCodec$BufferInfo):int");
    }

    @Override // T2.l
    public final ByteBuffer p(int i10) {
        return this.f15506a.getOutputBuffer(i10);
    }

    @Override // T2.l
    public final void q(ArrayList arrayList) {
        this.f15506a.subscribeToVendorParameters(arrayList);
    }

    @Override // T2.l
    public final void r(ArrayList arrayList) {
        this.f15506a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // T2.l
    public final void release() {
        j jVar;
        j jVar2;
        try {
            if (this.f15511f == 1) {
                this.f15508c.shutdown();
                f fVar = this.f15507b;
                synchronized (fVar.f15525a) {
                    fVar.m = true;
                    fVar.f15526b.quit();
                    fVar.a();
                }
            }
            this.f15511f = 2;
            if (this.f15510e) {
                return;
            }
            try {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30 && i10 < 33) {
                    this.f15506a.stop();
                }
                if (i10 >= 35 && (jVar2 = this.f15509d) != null) {
                    jVar2.c(this.f15506a);
                }
                this.f15506a.release();
                this.f15510e = true;
            } finally {
            }
        } catch (Throwable th2) {
            if (!this.f15510e) {
                try {
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 30 && i11 < 33) {
                        this.f15506a.stop();
                    }
                    if (i11 >= 35 && (jVar = this.f15509d) != null) {
                        jVar.c(this.f15506a);
                    }
                    this.f15506a.release();
                    this.f15510e = true;
                } finally {
                }
            }
            throw th2;
        }
    }
}
