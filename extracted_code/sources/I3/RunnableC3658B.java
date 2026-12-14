package i3;

import C2.P;
import Em.X;
import I2.C0485c;
import I2.I;
import K2.C0557w;
import S0.C0;
import android.app.Activity;
import android.app.Application;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.graphics.SurfaceTexture;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.Surface;
import com.braze.ui.banners.BannerView;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import i1.C3642E;
import io.flutter.plugin.common.MethodCall;
import io.sentry.D0;
import io.sentry.ILogger;
import io.sentry.ISentryExecutorService;
import io.sentry.ISpan;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.A0;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.FeedbackShakeIntegration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.anr.AnrProfilingIntegration;
import io.sentry.android.core.v0;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.ReplayExecutorService;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import l.ExecutorC4108o;
import ll.C4173b;
import ll.C4176e;
import ll.InterfaceC4177f;
import mi.AbstractC4307q;
import mi.C4258A;
import mi.C4279c;
import mi.C4324z;
import nc.J0;
import nh.AbstractC4432a;
import o2.BinderC4485j;
import o2.C4479d;
import o2.C4481f;
import p2.C4559a;
import z2.c0;

/* renamed from: i3.B, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC3658B implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46675a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f46676b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46677c;

    public /* synthetic */ RunnableC3658B(int i10, Object obj, Object obj2) {
        this.f46675a = i10;
        this.f46676b = obj;
        this.f46677c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        J0 j02;
        A0 a02 = null;
        nh.j jVar = null;
        boolean z5 = false;
        switch (this.f46675a) {
            case 0:
                C0557w c0557w = (C0557w) this.f46676b;
                C0485c c0485c = (C0485c) this.f46677c;
                I2.C c2 = c0557w.f9056b;
                String str = P.f2293a;
                Ae.d.h(c2.f6940a.f6960H, c0485c);
                return;
            case 1:
                C0557w c0557w2 = (C0557w) this.f46676b;
                c0 c0Var = (c0) this.f46677c;
                I2.C c4 = c0557w2.f9056b;
                String str2 = P.f2293a;
                I i10 = c4.f6940a;
                i10.f7002o0 = c0Var;
                i10.n.e(25, new I2.A(c0Var));
                return;
            case 2:
                C0557w c0557w3 = (C0557w) this.f46676b;
                Exception exc = (Exception) this.f46677c;
                I2.C c10 = c0557w3.f9056b;
                String str3 = P.f2293a;
                J2.d dVar = c10.f6940a.f7011t;
                J2.a k10 = dVar.k();
                dVar.l(k10, 1030, new A0.x(k10, exc, 19));
                return;
            case 3:
                C0557w c0557w4 = (C0557w) this.f46676b;
                String str4 = (String) this.f46677c;
                I2.C c11 = c0557w4.f9056b;
                String str5 = P.f2293a;
                J2.d dVar2 = c11.f6940a.f7011t;
                J2.a k11 = dVar2.k();
                dVar2.l(k11, 1019, new A0.x(k11, str4, 25));
                return;
            case 4:
                ((ISentryExecutorService) this.f46677c).a(((D0) this.f46676b).getOptions().getShutdownTimeoutMillis());
                return;
            case 5:
                ActivityLifecycleIntegration.c((ISpan) this.f46676b, (ISpan) this.f46677c);
                return;
            case 6:
                FeedbackShakeIntegration feedbackShakeIntegration = (FeedbackShakeIntegration) this.f46676b;
                SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f46677c;
                v0 v0Var = feedbackShakeIntegration.f48157b;
                Application application = feedbackShakeIntegration.f48156a;
                ILogger logger = sentryAndroidOptions.getLogger();
                synchronized (v0Var) {
                    v0Var.f48667f = logger;
                    v0Var.b(application);
                }
                return;
            case 7:
                FeedbackShakeIntegration feedbackShakeIntegration2 = (FeedbackShakeIntegration) this.f46676b;
                Activity activity = (Activity) this.f46677c;
                if (!feedbackShakeIntegration2.f48159d || feedbackShakeIntegration2.a(activity) || activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                try {
                    feedbackShakeIntegration2.f48162g.getClass();
                    A0 a03 = new A0(activity, null, null);
                    try {
                        a03.show();
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        a02 = a03;
                        if (a02 != null) {
                            feedbackShakeIntegration2.b(a02);
                        }
                        feedbackShakeIntegration2.f48158c.getLogger().j(SentryLevel.ERROR, "Failed to show feedback dialog on shake.", th);
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                break;
            case 8:
                A0 a04 = (A0) this.f46676b;
                Activity activity2 = (Activity) this.f46677c;
                a04.getClass();
                if (activity2.isFinishing() || activity2.isDestroyed()) {
                    return;
                }
                a04.show();
                return;
            case 9:
                AnrProfilingIntegration anrProfilingIntegration = (AnrProfilingIntegration) this.f46676b;
                io.sentry.android.core.anr.d dVar3 = (io.sentry.android.core.anr.d) this.f46677c;
                anrProfilingIntegration.getClass();
                if (dVar3 == null) {
                    return;
                }
                try {
                    dVar3.close();
                    return;
                } catch (IOException unused) {
                    anrProfilingIntegration.f48301i.n(SentryLevel.WARNING, "Failed to close AnrProfileManager", new Object[0]);
                    return;
                }
            case 10:
                ReplayIntegration.close$lambda$0((ReplayIntegration) this.f46676b, (CountDownLatch) this.f46677c);
                return;
            case 11:
                ((io.sentry.android.replay.capture.d) this.f46676b).i((Date) this.f46677c);
                return;
            case 12:
                File file = (File) this.f46676b;
                io.sentry.android.replay.capture.h hVar = (io.sentry.android.replay.capture.h) this.f46677c;
                io.sentry.util.a.f(file);
                hVar.c(-1);
                return;
            case 13:
                io.sentry.android.replay.n nVar = (io.sentry.android.replay.n) this.f46676b;
                SentryOptions sentryOptions = (SentryOptions) this.f46677c;
                try {
                    nVar.run();
                    return;
                } catch (Throwable th4) {
                    sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to execute task ReplayIntegration.finalize_previous_replay", th4);
                    return;
                }
            case 14:
                Runnable runnable = (Runnable) this.f46676b;
                ReplayExecutorService replayExecutorService = (ReplayExecutorService) this.f46677c;
                try {
                    runnable.run();
                    return;
                } catch (Throwable th5) {
                    ILogger logger2 = replayExecutorService.f48938b.getLogger();
                    SentryLevel sentryLevel = SentryLevel.ERROR;
                    StringBuilder sb2 = new StringBuilder("Failed to execute task ");
                    sb2.append(runnable instanceof io.sentry.android.replay.util.d ? ((io.sentry.android.replay.util.d) runnable).f48948a : "");
                    logger2.j(sentryLevel, sb2.toString(), th5);
                    return;
                }
            case 15:
                io.sentry.flutter.c cVar = (io.sentry.flutter.c) this.f46676b;
                ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.f46677c;
                try {
                    cVar.f49110a.replayConfigChanged(screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getRecordingHeight(), screenshotRecorderConfig.getFrameRate());
                    return;
                } catch (Exception e10) {
                    Log.w("Sentry", "Failed to propagate configuration change to Flutter", e10);
                    return;
                }
            case 16:
                j3.k kVar = (j3.k) this.f46676b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.f46677c;
                SurfaceTexture surfaceTexture2 = kVar.f49823g;
                Surface surface = kVar.f49824h;
                Surface surface2 = new Surface(surfaceTexture);
                kVar.f49823g = surfaceTexture;
                kVar.f49824h = surface2;
                Iterator it = kVar.f49817a.iterator();
                while (it.hasNext()) {
                    ((I2.C) it.next()).f6940a.c0(surface2);
                }
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 17:
                ExecutorC4108o executorC4108o = (ExecutorC4108o) this.f46676b;
                Runnable runnable2 = (Runnable) this.f46677c;
                executorC4108o.getClass();
                try {
                    runnable2.run();
                    return;
                } finally {
                    executorC4108o.a();
                }
            case 18:
                ((C4176e) ((InterfaceC4177f) this.f46676b)).g((C4173b) this.f46677c, Unit.INSTANCE);
                return;
            case 19:
                ((BannerView) this.f46676b).loadHtmlData((String) this.f46677c);
                return;
            case 20:
                ((md.C) this.f46676b).s((ListenableFuture) this.f46677c);
                return;
            case 21:
                ((md.C) this.f46676b).p((hd.C) this.f46677c);
                return;
            case 22:
                C4324z c4324z = (C4324z) this.f46676b;
                String messageArg = (String) this.f46677c;
                C4258A c4258a = c4324z.f52076b;
                d1.y yVar = new d1.y(29);
                Intrinsics.d(messageArg, "messageArg");
                Gl.C c12 = c4258a.f51967a;
                c12.getClass();
                if (((C4279c) c12.f5825c).d(c4324z)) {
                    new X((Sh.f) c12.f5824b, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage", c12.e(), null, 3).p(CollectionsKt.listOf(c4324z, messageArg), new C3642E(11, yVar));
                    return;
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    AbstractC4307q.l("missing-instance-error", "Callback to `JavaScriptChannel.postMessage` failed because native instance was not in the instance manager.", "");
                    return;
                }
            case 23:
                nh.e eVar = (nh.e) this.f46676b;
                oh.c cVar2 = (oh.c) this.f46677c;
                HashMap hashMap = eVar.f53051g;
                MethodCall methodCall = cVar2.f53535d;
                Integer num = (Integer) methodCall.a("cursorId");
                int intValue = num.intValue();
                boolean equals = Boolean.TRUE.equals(methodCall.a("cancel"));
                if (AbstractC4432a.a(eVar.f53048d)) {
                    eVar.h();
                }
                if (equals) {
                    nh.j jVar2 = (nh.j) hashMap.get(num);
                    if (jVar2 != null) {
                        eVar.b(jVar2);
                    }
                    cVar2.success(null);
                    return;
                }
                nh.j jVar3 = (nh.j) hashMap.get(num);
                try {
                    try {
                        if (jVar3 == null) {
                            throw new IllegalStateException("Cursor " + intValue + " not found");
                        }
                        Cursor cursor = jVar3.f53074c;
                        HashMap c13 = nh.e.c(cursor, Integer.valueOf(jVar3.f53073b));
                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                            z5 = true;
                        }
                        if (z5) {
                            c13.put("cursorId", num);
                        }
                        cVar2.success(c13);
                        if (z5) {
                            return;
                        }
                        eVar.b(jVar3);
                        return;
                    } catch (Exception e11) {
                        eVar.i(e11, cVar2);
                        if (jVar3 != null) {
                            eVar.b(jVar3);
                        } else {
                            jVar = jVar3;
                        }
                        if (0 != 0 || jVar == null) {
                            return;
                        }
                        eVar.b(jVar);
                        return;
                    }
                } catch (Throwable th6) {
                    if (0 == 0 && jVar3 != null) {
                        eVar.b(jVar3);
                    }
                    throw th6;
                }
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                nh.g gVar = (nh.g) this.f46676b;
                nh.f fVar = (nh.f) this.f46677c;
                gVar.getClass();
                fVar.f53058b.run();
                gVar.f53064f = fVar;
                gVar.f53063e.run();
                return;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                nh.i iVar = (nh.i) this.f46676b;
                nh.g gVar2 = (nh.g) this.f46677c;
                synchronized (iVar) {
                    try {
                        HashSet hashSet = new HashSet((HashSet) iVar.f53069e);
                        ((HashSet) iVar.f53070f).remove(gVar2);
                        ((HashSet) iVar.f53069e).add(gVar2);
                        nh.f fVar2 = gVar2.f53064f;
                        if (fVar2 == null || (j02 = fVar2.f53057a) == null || !((nh.e) j02.f52359b).j()) {
                            nh.f fVar3 = gVar2.f53064f;
                            if ((fVar3 != null ? fVar3.a() : null) != null) {
                                HashMap hashMap2 = (HashMap) iVar.f53071g;
                                nh.f fVar4 = gVar2.f53064f;
                                hashMap2.remove(fVar4 != null ? fVar4.a() : null);
                            }
                        }
                        iVar.e(gVar2);
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            iVar.e((nh.g) it2.next());
                        }
                    } finally {
                    }
                }
                return;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                ((Qf.g) this.f46677c).accept((o2.v) ((C4479d) this.f46676b).f53358b);
                return;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                ((Q1.a) this.f46676b).accept((o2.v) this.f46677c);
                return;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                BinderC4485j binderC4485j = (BinderC4485j) this.f46676b;
                AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) this.f46677c;
                C0 c0 = binderC4485j.f53362b;
                v1.i iVar2 = binderC4485j.f53361a;
                c0.w(iVar2);
                try {
                    iVar2.a(AbstractC2083t.E(assetFileDescriptor, c0.f14636a, false));
                    return;
                } catch (IOException e12) {
                    e = e12;
                    iVar2.b(new o2.m("Retrieving result failed: " + e.getMessage()));
                    return;
                } catch (UnsupportedOperationException e13) {
                    e = e13;
                    iVar2.b(new o2.m("Retrieving result failed: " + e.getMessage()));
                    return;
                } catch (C4559a e14) {
                    if (e14.getMessage() != null) {
                        iVar2.b(new C4481f(e14.getMessage()));
                        return;
                    } else {
                        iVar2.b(new C4481f());
                        return;
                    }
                }
            default:
                byte[] bArr = (byte[]) this.f46676b;
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = (ParcelFileDescriptor.AutoCloseOutputStream) this.f46677c;
                try {
                    try {
                        autoCloseOutputStream.write(bArr);
                        autoCloseOutputStream.flush();
                    } catch (IOException e15) {
                        Log.e("JavaScriptEngineUtils", "Writing to outputStream failed", e15);
                    }
                    try {
                        return;
                    } catch (IOException unused2) {
                        return;
                    }
                } finally {
                    try {
                        autoCloseOutputStream.close();
                    } catch (IOException unused3) {
                    }
                }
        }
    }

    public /* synthetic */ RunnableC3658B(ActivityLifecycleIntegration activityLifecycleIntegration, ISpan iSpan, ISpan iSpan2) {
        this.f46675a = 5;
        this.f46676b = iSpan;
        this.f46677c = iSpan2;
    }

    public /* synthetic */ RunnableC3658B(md.C c2, int i10, ListenableFuture listenableFuture) {
        this.f46675a = 20;
        this.f46676b = c2;
        this.f46677c = listenableFuture;
    }
}
