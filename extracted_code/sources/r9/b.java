package R9;

import Rh.C;
import Uj.o0;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import dl.G;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import z9.C5408e;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13814a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13815b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f13816c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f13817d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f13818e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f13819f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f13820g;

    /* renamed from: h, reason: collision with root package name */
    public Object f13821h;

    public b(SentryOptions options, io.sentry.android.replay.video.a aVar) {
        Intrinsics.d(options, "options");
        this.f13814a = options;
        this.f13815b = aVar;
        kotlin.j jVar = kotlin.j.f50884b;
        Lazy a2 = LazyKt.a(jVar, io.sentry.android.replay.video.c.f48963c);
        this.f13816c = a2;
        MediaCodec createByCodecName = ((Boolean) a2.getValue()).booleanValue() ? MediaCodec.createByCodecName("c2.android.avc.encoder") : MediaCodec.createEncoderByType(aVar.f48956f);
        Intrinsics.checkNotNull(createByCodecName);
        this.f13817d = createByCodecName;
        this.f13818e = LazyKt.a(jVar, new o0(18, this));
        this.f13819f = new MediaCodec.BufferInfo();
        String absolutePath = aVar.f48951a.getAbsolutePath();
        Intrinsics.c(absolutePath, "getAbsolutePath(...)");
        this.f13820g = new io.sentry.android.replay.video.b(absolutePath, aVar.f48954d);
    }

    public void a(boolean z5) {
        ByteBuffer byteBuffer;
        io.sentry.android.replay.video.b bVar = (io.sentry.android.replay.video.b) this.f13820g;
        MediaCodec.BufferInfo bufferInfo = (MediaCodec.BufferInfo) this.f13819f;
        MediaCodec mediaCodec = (MediaCodec) this.f13817d;
        SentryOptions sentryOptions = (SentryOptions) this.f13814a;
        if (sentryOptions.getSessionReplay().isDebug()) {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "[Encoder]: drainCodec(" + z5 + ')', new Object[0]);
        }
        if (z5) {
            if (sentryOptions.getSessionReplay().isDebug()) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "[Encoder]: sending EOS to encoder", new Object[0]);
            }
            mediaCodec.signalEndOfInputStream();
        }
        ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
        int i10 = 0;
        do {
            int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 100000L);
            if (dequeueOutputBuffer != -1) {
                if (dequeueOutputBuffer == -3) {
                    outputBuffers = mediaCodec.getOutputBuffers();
                } else if (dequeueOutputBuffer == -2) {
                    if (bVar.f48959c) {
                        throw new RuntimeException("format changed twice");
                    }
                    MediaFormat outputFormat = mediaCodec.getOutputFormat();
                    Intrinsics.c(outputFormat, "getOutputFormat(...)");
                    if (sentryOptions.getSessionReplay().isDebug()) {
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, "[Encoder]: encoder output format changed: " + outputFormat, new Object[0]);
                    }
                    MediaMuxer mediaMuxer = bVar.f48958b;
                    bVar.f48960d = mediaMuxer.addTrack(outputFormat);
                    mediaMuxer.start();
                    bVar.f48959c = true;
                } else if (dequeueOutputBuffer < 0) {
                    if (sentryOptions.getSessionReplay().isDebug()) {
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, j0.f.f(dequeueOutputBuffer, "[Encoder]: unexpected result from encoder.dequeueOutputBuffer: "), new Object[0]);
                    }
                    i10++;
                } else {
                    if (outputBuffers == null || (byteBuffer = outputBuffers[dequeueOutputBuffer]) == null) {
                        throw new RuntimeException(C.j(dequeueOutputBuffer, "encoderOutputBuffer ", " was null"));
                    }
                    if ((bufferInfo.flags & 2) != 0) {
                        if (sentryOptions.getSessionReplay().isDebug()) {
                            sentryOptions.getLogger().n(SentryLevel.DEBUG, "[Encoder]: ignoring BUFFER_FLAG_CODEC_CONFIG", new Object[0]);
                        }
                        bufferInfo.size = 0;
                    }
                    if (bufferInfo.size != 0) {
                        if (!bVar.f48959c) {
                            throw new RuntimeException("muxer hasn't started");
                        }
                        long j10 = bVar.f48957a;
                        int i11 = bVar.f48961e;
                        bVar.f48961e = i11 + 1;
                        long j11 = j10 * i11;
                        bVar.f48962f = j11;
                        bufferInfo.presentationTimeUs = j11;
                        bVar.f48958b.writeSampleData(bVar.f48960d, byteBuffer, bufferInfo);
                        if (sentryOptions.getSessionReplay().isDebug()) {
                            sentryOptions.getLogger().n(SentryLevel.DEBUG, C.k(bufferInfo.size, " bytes to muxer", new StringBuilder("[Encoder]: sent ")), new Object[0]);
                        }
                    }
                    mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                    if ((bufferInfo.flags & 4) != 0) {
                        if (sentryOptions.getSessionReplay().isDebug()) {
                            if (z5) {
                                sentryOptions.getLogger().n(SentryLevel.DEBUG, "[Encoder]: end of stream reached", new Object[0]);
                                return;
                            } else {
                                sentryOptions.getLogger().n(SentryLevel.DEBUG, "[Encoder]: reached end of stream unexpectedly", new Object[0]);
                                return;
                            }
                        }
                        return;
                    }
                }
                i10 = 0;
            } else {
                if (!z5) {
                    return;
                }
                i10++;
                if (sentryOptions.getSessionReplay().isDebug()) {
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "[Encoder]: no output available, spinning to await EOS", new Object[0]);
                }
            }
        } while (i10 < 10);
        sentryOptions.getLogger().n(SentryLevel.WARNING, C.j(i10, "[Encoder]: encoder made no progress for ", " iterations, dropping the remaining frames"), new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(android.graphics.Bitmap r6) {
        /*
            r5 = this;
            java.lang.String r0 = "image"
            kotlin.jvm.internal.Intrinsics.d(r6, r0)
            java.lang.String r0 = android.os.Build.MANUFACTURER
            java.lang.String r1 = "MANUFACTURER"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            java.lang.String r1 = "xiaomi"
            r2 = 1
            boolean r1 = kotlin.text.StringsKt.w1(r0, r1, r2)
            r3 = 0
            if (r1 != 0) goto L46
            java.lang.String r1 = "motorola"
            boolean r0 = kotlin.text.StringsKt.w1(r0, r1, r2)
            if (r0 != 0) goto L46
            io.sentry.android.replay.util.e r0 = io.sentry.android.replay.util.e.SOC_MANUFACTURER
            java.lang.String r1 = io.sentry.android.replay.util.g.a(r0)
            java.lang.String r4 = "spreadtrum"
            boolean r1 = kotlin.text.p.e1(r1, r4, r2)
            if (r1 != 0) goto L46
            java.lang.String r0 = io.sentry.android.replay.util.g.a(r0)
            java.lang.String r1 = "unisoc"
            boolean r0 = kotlin.text.p.e1(r0, r1, r2)
            if (r0 == 0) goto L39
            goto L46
        L39:
            java.lang.Object r0 = r5.f13821h
            android.view.Surface r0 = (android.view.Surface) r0
            if (r0 == 0) goto L44
            android.graphics.Canvas r0 = r0.lockHardwareCanvas()
            goto L50
        L44:
            r0 = r3
            goto L50
        L46:
            java.lang.Object r0 = r5.f13821h
            android.view.Surface r0 = (android.view.Surface) r0
            if (r0 == 0) goto L44
            android.graphics.Canvas r0 = r0.lockCanvas(r3)
        L50:
            if (r0 == 0) goto L56
            r1 = 0
            r0.drawBitmap(r6, r1, r1, r3)
        L56:
            java.lang.Object r6 = r5.f13821h
            android.view.Surface r6 = (android.view.Surface) r6
            if (r6 == 0) goto L5f
            r6.unlockCanvasAndPost(r0)
        L5f:
            r6 = 0
            r5.a(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: R9.b.b(android.graphics.Bitmap):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(Cj.c r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.f13814a
            dl.G r0 = (dl.G) r0
            java.lang.Object r1 = r12.f13821h
            F9.b r1 = (F9.b) r1
            java.lang.Object r2 = r12.f13820g
            z9.e r2 = (z9.C5408e) r2
            boolean r3 = r13 instanceof v9.C5039a
            if (r3 == 0) goto L1f
            r3 = r13
            v9.a r3 = (v9.C5039a) r3
            int r4 = r3.m
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1f
            int r4 = r4 - r5
            r3.m = r4
            goto L24
        L1f:
            v9.a r3 = new v9.a
            r3.<init>(r12, r13)
        L24:
            java.lang.Object r13 = r3.f56721k
            java.lang.Object r4 = Bj.h.getCOROUTINE_SUSPENDED()
            int r5 = r3.m
            r6 = 3
            r7 = 0
            r8 = 0
            r9 = 1
            if (r5 == 0) goto L42
            if (r5 != r9) goto L3a
            F9.i r1 = r3.f56720j
            kotlin.ResultKt.a(r13)
            goto L9c
        L3a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L42:
            kotlin.ResultKt.a(r13)
            java.lang.Object r13 = r12.f13818e
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            java.lang.Object r13 = r13.invoke()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto Lce
            gl.V r13 = r2.f59076b
            gl.j0 r13 = r13.f45566a
            java.lang.Object r13 = r13.getValue()
            com.checkout.components.interfaces.model.PaymentState r13 = (com.checkout.components.interfaces.model.PaymentState) r13
            boolean r13 = com.checkout.components.interfaces.model.extensions.PaymentStateExtensionsKt.isInProgressOrCompleted(r13)
            if (r13 == 0) goto L67
            goto Lce
        L67:
            if (r1 == 0) goto L6e
            W7.f r13 = r1.f5000b
            r13.invoke()
        L6e:
            java.lang.Object r13 = r12.f13816c
            com.checkout.components.interfaces.data.PrimitiveStateFlowRepository r13 = (com.checkout.components.interfaces.data.PrimitiveStateFlowRepository) r13
            gl.j0 r13 = r13.getFlow()
            java.lang.Object r13 = r13.getValue()
            F9.i r13 = (F9.i) r13
            if (r13 == 0) goto Lcb
            java.lang.String r5 = r13.f5044a
            java.lang.String r10 = "ADD_CARD_ITEM_ID"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r10)
            if (r5 == 0) goto Lc1
            if (r1 == 0) goto La8
            kotlin.jvm.functions.Function1 r1 = r1.f5002d
            if (r1 == 0) goto La8
            r3.f56720j = r13
            r3.m = r9
            java.lang.Object r1 = r1.invoke(r3)
            if (r1 != r4) goto L99
            return r4
        L99:
            r11 = r1
            r1 = r13
            r13 = r11
        L9c:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto La7
            r13 = r1
            r8 = r9
            goto La8
        La7:
            r13 = r1
        La8:
            if (r8 == 0) goto Lad
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        Lad:
            gl.T r1 = r2.f59075a
            com.checkout.components.interfaces.model.PaymentState$InProgress r2 = com.checkout.components.interfaces.model.PaymentState.InProgress.INSTANCE
            gl.l0 r1 = (gl.l0) r1
            r1.i(r2)
            com.shakebugs.shake.internal.V r1 = new com.shakebugs.shake.internal.V
            r2 = 25
            r1.<init>(r12, r13, r7, r2)
            dl.J.x(r0, r7, r7, r1, r6)
            goto Lcb
        Lc1:
            hh.b r13 = new hh.b
            r1 = 10
            r13.<init>(r12, r7, r1)
            dl.J.x(r0, r7, r7, r13, r6)
        Lcb:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        Lce:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: R9.b.c(Cj.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r2v5, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v14, types: [io.sentry.SentryLevel] */
    /* JADX WARN: Type inference failed for: r3v16, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r3v3, types: [io.sentry.SentryLevel] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v12, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.RuntimeException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r6v2, types: [io.sentry.ILogger] */
    /* JADX WARN: Type inference failed for: r6v5, types: [io.sentry.ILogger] */
    public void d() {
        MediaCodec mediaCodec;
        MediaCodec mediaCodec2;
        String str;
        MediaCodec mediaCodec3;
        MediaCodec mediaCodec4;
        String str2;
        io.sentry.android.replay.video.b bVar = (io.sentry.android.replay.video.b) this.f13820g;
        String str3 = "Failed to release Surface";
        String str4 = "Failed to release MediaCodec";
        MediaCodec mediaCodec5 = (MediaCodec) this.f13817d;
        SentryOptions sentryOptions = (SentryOptions) this.f13814a;
        try {
            try {
                a(true);
                mediaCodec5.stop();
                try {
                    mediaCodec5.release();
                    mediaCodec3 = mediaCodec5;
                } catch (RuntimeException e10) {
                    sentryOptions.getLogger().j(SentryLevel.DEBUG, "Failed to release MediaCodec", e10);
                    mediaCodec3 = e10;
                }
                try {
                    ?? r32 = (Surface) this.f13821h;
                    str2 = r32;
                    mediaCodec4 = mediaCodec3;
                    if (r32 != 0) {
                        r32.release();
                        str2 = r32;
                        mediaCodec4 = mediaCodec3;
                    }
                } catch (RuntimeException e11) {
                    ?? logger = sentryOptions.getLogger();
                    logger.j(SentryLevel.DEBUG, "Failed to release Surface", e11);
                    str2 = e11;
                    mediaCodec4 = logger;
                }
                try {
                    bVar.a();
                    bVar = bVar;
                    str3 = str3;
                    str4 = str2;
                    mediaCodec5 = mediaCodec4;
                } catch (RuntimeException e12) {
                    ?? logger2 = sentryOptions.getLogger();
                    ?? r33 = SentryLevel.DEBUG;
                    logger2.j(r33, "Failed to release MediaMuxer", e12);
                    bVar = e12;
                    str3 = logger2;
                    str4 = r33;
                    mediaCodec5 = mediaCodec4;
                }
            } catch (Throwable th2) {
                try {
                    mediaCodec5.release();
                } catch (RuntimeException e13) {
                    sentryOptions.getLogger().j(SentryLevel.DEBUG, str4, e13);
                }
                try {
                    Surface surface = (Surface) this.f13821h;
                    if (surface != null) {
                        surface.release();
                    }
                } catch (RuntimeException e14) {
                    sentryOptions.getLogger().j(SentryLevel.DEBUG, str3, e14);
                }
                try {
                    bVar.a();
                    throw th2;
                } catch (RuntimeException e15) {
                    sentryOptions.getLogger().j(SentryLevel.DEBUG, "Failed to release MediaMuxer", e15);
                    throw th2;
                }
            }
        } catch (RuntimeException e16) {
            sentryOptions.getLogger().j(SentryLevel.DEBUG, "Failed to properly release video encoder", e16);
            try {
                mediaCodec5.release();
                mediaCodec = mediaCodec5;
            } catch (RuntimeException e17) {
                sentryOptions.getLogger().j(SentryLevel.DEBUG, "Failed to release MediaCodec", e17);
                mediaCodec = e17;
            }
            try {
                ?? r34 = (Surface) this.f13821h;
                str = r34;
                mediaCodec2 = mediaCodec;
                if (r34 != 0) {
                    r34.release();
                    str = r34;
                    mediaCodec2 = mediaCodec;
                }
            } catch (RuntimeException e18) {
                ?? logger3 = sentryOptions.getLogger();
                logger3.j(SentryLevel.DEBUG, "Failed to release Surface", e18);
                str = e18;
                mediaCodec2 = logger3;
            }
            try {
                bVar.a();
                bVar = bVar;
                str3 = str3;
                str4 = str;
                mediaCodec5 = mediaCodec2;
            } catch (RuntimeException e19) {
                ?? logger4 = sentryOptions.getLogger();
                ?? r35 = SentryLevel.DEBUG;
                logger4.j(r35, "Failed to release MediaMuxer", e19);
                bVar = e19;
                str3 = logger4;
                str4 = r35;
                mediaCodec5 = mediaCodec2;
            }
        }
    }

    public b(G networkScope, PrimitiveStateFlowRepository jwtTokenRepository, Kj.o oVar, Function0 function0, O9.q submitSavedCardUseCase, PrimitiveStateFlowRepository viewStateRepository, C5408e paymentStateRepository, F9.b bVar) {
        Intrinsics.d(networkScope, "networkScope");
        Intrinsics.d(jwtTokenRepository, "jwtTokenRepository");
        Intrinsics.d(submitSavedCardUseCase, "submitSavedCardUseCase");
        Intrinsics.d(viewStateRepository, "viewStateRepository");
        Intrinsics.d(paymentStateRepository, "paymentStateRepository");
        this.f13814a = networkScope;
        this.f13815b = jwtTokenRepository;
        this.f13817d = oVar;
        this.f13818e = function0;
        this.f13819f = submitSavedCardUseCase;
        this.f13816c = viewStateRepository;
        this.f13820g = paymentStateRepository;
        this.f13821h = bVar;
    }
}
