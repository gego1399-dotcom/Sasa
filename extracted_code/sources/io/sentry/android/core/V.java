package io.sentry.android.core;

import android.os.FileObserver;
import io.sentry.C3884s0;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.io.File;

/* loaded from: classes.dex */
public final class V extends FileObserver {

    /* renamed from: a, reason: collision with root package name */
    public final String f48261a;

    /* renamed from: b, reason: collision with root package name */
    public final C3884s0 f48262b;

    /* renamed from: c, reason: collision with root package name */
    public final ILogger f48263c;

    /* renamed from: d, reason: collision with root package name */
    public final long f48264d;

    public V(String str, C3884s0 c3884s0, ILogger iLogger, long j10) {
        super(str);
        this.f48261a = str;
        this.f48262b = c3884s0;
        io.sentry.util.a.p(iLogger, "Logger is required.");
        this.f48263c = iLogger;
        this.f48264d = j10;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i10, String str) {
        if (str == null || i10 != 8) {
            return;
        }
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        Integer valueOf = Integer.valueOf(i10);
        String str2 = this.f48261a;
        ILogger iLogger = this.f48263c;
        iLogger.n(sentryLevel, "onEvent fired for EnvelopeFileObserver with event type %d on path: %s for file %s.", valueOf, str2, str);
        Hint e10 = io.sentry.util.a.e(new U(this.f48264d, iLogger));
        StringBuilder m = j0.f.m(str2);
        m.append(File.separator);
        m.append(str);
        String sb2 = m.toString();
        C3884s0 c3884s0 = this.f48262b;
        c3884s0.getClass();
        io.sentry.util.a.p(sb2, "Path is required.");
        c3884s0.b(new File(sb2), e10);
    }
}
