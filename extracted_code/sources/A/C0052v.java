package A;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4824e;

/* renamed from: A.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0052v extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f208c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f210e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f211f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0052v(long j10, io.sentry.android.replay.capture.h hVar, kotlin.jvm.internal.s sVar) {
        super(1);
        this.f209d = j10;
        this.f210e = hVar;
        this.f211f = sVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f208c) {
            case 0:
                InterfaceC4824e interfaceC4824e = ((C0054x) this.f210e).f217q.f220b;
                Q0.a0.g((Q0.a0) obj, (Q0.b0) this.f211f, interfaceC4824e.a((r0.f12598b & 4294967295L) | (r0.f12597a << 32), this.f209d, q1.t.f54259a));
                return Unit.INSTANCE;
            default:
                io.sentry.android.replay.capture.m it = (io.sentry.android.replay.capture.m) obj;
                io.sentry.android.replay.capture.h hVar = (io.sentry.android.replay.capture.h) this.f210e;
                Intrinsics.d(it, "it");
                SentryReplayEvent sentryReplayEvent = it.f48805a;
                if (sentryReplayEvent.getTimestamp().getTime() >= this.f209d) {
                    return Boolean.FALSE;
                }
                hVar.c(hVar.e() - 1);
                File videoFile = sentryReplayEvent.getVideoFile();
                SentryOptions sentryOptions = hVar.f48797w;
                if (videoFile != null) {
                    try {
                        if (!videoFile.delete()) {
                            sentryOptions.getLogger().n(SentryLevel.ERROR, "Failed to delete replay segment: %s", videoFile.getAbsolutePath());
                        }
                    } catch (Throwable th2) {
                        sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Failed to delete replay segment: %s", videoFile.getAbsolutePath());
                    }
                }
                ((kotlin.jvm.internal.s) this.f211f).f50898a = true;
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0052v(C0054x c0054x, Q0.b0 b0Var, long j10) {
        super(1);
        this.f210e = c0054x;
        this.f211f = b0Var;
        this.f209d = j10;
    }
}
