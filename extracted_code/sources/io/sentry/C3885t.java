package io.sentry;

import java.io.File;

/* renamed from: io.sentry.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3885t extends AbstractC3877p {

    /* renamed from: e, reason: collision with root package name */
    public final IScopes f49528e;

    /* renamed from: f, reason: collision with root package name */
    public final ISerializer f49529f;

    /* renamed from: g, reason: collision with root package name */
    public final ILogger f49530g;

    public C3885t(IScopes iScopes, ISerializer iSerializer, ILogger iLogger, long j10, int i10) {
        super(iScopes, iLogger, j10, i10);
        io.sentry.util.a.p(iScopes, "Scopes are required.");
        this.f49528e = iScopes;
        io.sentry.util.a.p(iSerializer, "Serializer is required.");
        this.f49529f = iSerializer;
        io.sentry.util.a.p(iLogger, "Logger is required.");
        this.f49530g = iLogger;
    }

    public static void c(C3885t c3885t, File file, io.sentry.hints.h hVar) {
        ILogger iLogger = c3885t.f49530g;
        if (hVar.a()) {
            iLogger.n(SentryLevel.INFO, "File not deleted since retry was marked. %s.", file.getAbsolutePath());
            return;
        }
        try {
            if (!file.delete()) {
                iLogger.n(SentryLevel.ERROR, "Failed to delete '%s' %s", file.getAbsolutePath(), "after trying to capture it");
            }
        } catch (Throwable th2) {
            iLogger.h(SentryLevel.ERROR, th2, "Failed to delete '%s' %s", file.getAbsolutePath(), "after trying to capture it");
        }
        iLogger.n(SentryLevel.DEBUG, "Deleted file %s.", file.getAbsolutePath());
    }

    @Override // io.sentry.AbstractC3877p
    public final boolean a(String str) {
        return str.endsWith(".envelope");
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0140, code lost:
    
        if (r2 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0117, code lost:
    
        c(r8, r9, (io.sentry.hints.h) r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0163, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0160, code lost:
    
        if (r2 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0115, code lost:
    
        if (r2 != null) goto L56;
     */
    @Override // io.sentry.AbstractC3877p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.io.File r9, io.sentry.Hint r10) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C3885t.b(java.io.File, io.sentry.Hint):void");
    }
}
