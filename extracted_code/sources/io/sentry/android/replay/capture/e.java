package io.sentry.android.replay.capture;

import Em.X;
import Gl.C;
import d1.y;
import i1.C3642E;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;
import java.io.Serializable;
import java.util.Date;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import mi.AbstractC4307q;
import mi.C4279c;
import mi.C4310s;

/* loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48785a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f48786b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48787c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f48788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f48789e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f48790f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Serializable f48791g;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ e(h hVar, long j10, Date date, SentryId sentryId, ScreenshotRecorderConfig screenshotRecorderConfig, Function1 function1) {
        this.f48787c = hVar;
        this.f48786b = j10;
        this.f48788d = date;
        this.f48789e = sentryId;
        this.f48790f = screenshotRecorderConfig;
        this.f48791g = (Lambda) function1;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f48785a;
        Serializable serializable = this.f48791g;
        Object obj = this.f48790f;
        Object obj2 = this.f48789e;
        Object obj3 = this.f48788d;
        Object obj4 = this.f48787c;
        switch (i10) {
            case 0:
                h hVar = (h) obj4;
                ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) obj;
                int e10 = hVar.e();
                int recordingHeight = screenshotRecorderConfig.getRecordingHeight();
                int recordingWidth = screenshotRecorderConfig.getRecordingWidth();
                int frameRate = screenshotRecorderConfig.getFrameRate();
                int bitRate = screenshotRecorderConfig.getBitRate();
                ((Lambda) serializable).invoke(d.l(hVar, this.f48786b, (Date) obj3, (SentryId) obj2, e10, recordingHeight, recordingWidth, frameRate, bitRate));
                break;
            default:
                mi.r rVar = (mi.r) obj4;
                String urlArg = (String) obj3;
                String userAgentArg = (String) obj2;
                String contentDispositionArg = (String) obj;
                String mimetypeArg = (String) serializable;
                C4310s c4310s = rVar.f52056a;
                y yVar = new y(29);
                Intrinsics.d(urlArg, "urlArg");
                Intrinsics.d(userAgentArg, "userAgentArg");
                Intrinsics.d(contentDispositionArg, "contentDispositionArg");
                Intrinsics.d(mimetypeArg, "mimetypeArg");
                C c2 = c4310s.f51959a;
                c2.getClass();
                if (!((C4279c) c2.f5825c).d(rVar)) {
                    Result.Companion companion = Result.INSTANCE;
                    AbstractC4307q.l("missing-instance-error", "Callback to `DownloadListener.onDownloadStart` failed because native instance was not in the instance manager.", "");
                    break;
                } else {
                    new X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart", c2.e(), null, 3).p(CollectionsKt.listOf(rVar, urlArg, userAgentArg, contentDispositionArg, mimetypeArg, Long.valueOf(this.f48786b)), new C3642E(10, yVar));
                    break;
                }
        }
    }

    public /* synthetic */ e(mi.r rVar, String str, String str2, String str3, String str4, long j10) {
        this.f48787c = rVar;
        this.f48788d = str;
        this.f48789e = str2;
        this.f48790f = str3;
        this.f48791g = str4;
        this.f48786b = j10;
    }
}
