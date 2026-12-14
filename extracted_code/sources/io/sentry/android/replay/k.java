package io.sentry.android.replay;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.SentryId;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class k extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48846c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReplayCache f48847d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(ReplayCache replayCache, int i10) {
        super(0);
        this.f48846c = i10;
        this.f48847d = replayCache;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f48846c) {
            case 0:
                ReplayCache replayCache = this.f48847d;
                if (replayCache.c() == null) {
                    return null;
                }
                File file = new File(replayCache.c(), ".ongoing_segment");
                if (!file.exists()) {
                    file.createNewFile();
                }
                return file;
            default:
                ReplayCache replayCache2 = this.f48847d;
                SentryOptions options = replayCache2.f48738a;
                SentryId replayId = replayCache2.f48739b;
                Intrinsics.d(options, "options");
                Intrinsics.d(replayId, "replayId");
                String cacheDirPath = options.getCacheDirPath();
                if (cacheDirPath == null || cacheDirPath.length() == 0) {
                    options.getLogger().n(SentryLevel.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                    return null;
                }
                String cacheDirPath2 = options.getCacheDirPath();
                Intrinsics.checkNotNull(cacheDirPath2);
                File file2 = new File(cacheDirPath2, "replay_" + replayId);
                file2.mkdirs();
                return file2;
        }
    }
}
