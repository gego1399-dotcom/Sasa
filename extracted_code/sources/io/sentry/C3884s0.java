package io.sentry;

import com.adjust.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* renamed from: io.sentry.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3884s0 extends AbstractC3877p {

    /* renamed from: i, reason: collision with root package name */
    public static final Charset f49521i = Charset.forName(Constants.ENCODING);

    /* renamed from: e, reason: collision with root package name */
    public final IScopes f49522e;

    /* renamed from: f, reason: collision with root package name */
    public final IEnvelopeReader f49523f;

    /* renamed from: g, reason: collision with root package name */
    public final ISerializer f49524g;

    /* renamed from: h, reason: collision with root package name */
    public final ILogger f49525h;

    public C3884s0(IScopes iScopes, IEnvelopeReader iEnvelopeReader, ISerializer iSerializer, ILogger iLogger, long j10, int i10) {
        super(iScopes, iLogger, j10, i10);
        io.sentry.util.a.p(iScopes, "Scopes are required.");
        this.f49522e = iScopes;
        io.sentry.util.a.p(iEnvelopeReader, "Envelope reader is required.");
        this.f49523f = iEnvelopeReader;
        io.sentry.util.a.p(iSerializer, "Serializer is required.");
        this.f49524g = iSerializer;
        io.sentry.util.a.p(iLogger, "Logger is required.");
        this.f49525h = iLogger;
    }

    public static /* synthetic */ void c(C3884s0 c3884s0, File file, io.sentry.hints.h hVar) {
        ILogger iLogger = c3884s0.f49525h;
        if (hVar.a()) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            iLogger.n(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
        } catch (RuntimeException e10) {
            iLogger.h(SentryLevel.ERROR, e10, "Failed to delete: %s", file.getAbsolutePath());
        }
    }

    @Override // io.sentry.AbstractC3877p
    public final boolean a(String str) {
        return (str == null || str.startsWith("session") || str.startsWith("previous_session") || str.startsWith("startup_crash")) ? false : true;
    }

    @Override // io.sentry.AbstractC3877p
    public final void b(File file, Hint hint) {
        boolean a2 = a(file.getName());
        ILogger iLogger = this.f49525h;
        try {
            if (!a2) {
                iLogger.n(SentryLevel.DEBUG, "File '%s' should be ignored.", file.getAbsolutePath());
                return;
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    SentryEnvelope a10 = this.f49523f.a(bufferedInputStream);
                    if (a10 == null) {
                        iLogger.n(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", file.getAbsolutePath());
                    } else {
                        e(a10, hint);
                        iLogger.n(SentryLevel.DEBUG, "File '%s' is done.", file.getAbsolutePath());
                    }
                    bufferedInputStream.close();
                    Object obj = hint.get("sentry:typeCheckHint");
                    if (!io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) || obj == null) {
                        Mj.a.J(io.sentry.hints.h.class, obj, iLogger);
                    } else {
                        c(this, file, (io.sentry.hints.h) obj);
                    }
                } catch (Throwable th2) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                iLogger.j(SentryLevel.ERROR, "Error processing envelope.", e10);
                Object obj2 = hint.get("sentry:typeCheckHint");
                if (!io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) || obj2 == null) {
                    Mj.a.J(io.sentry.hints.h.class, obj2, iLogger);
                } else {
                    c(this, file, (io.sentry.hints.h) obj2);
                }
            }
        } catch (Throwable th4) {
            Object obj3 = hint.get("sentry:typeCheckHint");
            if (!io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) || obj3 == null) {
                Mj.a.J(io.sentry.hints.h.class, obj3, iLogger);
            } else {
                c(this, file, (io.sentry.hints.h) obj3);
            }
            throw th4;
        }
    }

    public final TracesSamplingDecision d(TraceContext traceContext) {
        String str;
        ILogger iLogger = this.f49525h;
        if (traceContext != null && (str = traceContext.f48006g) != null) {
            try {
                Double valueOf = Double.valueOf(Double.parseDouble(str));
                if (io.sentry.util.a.l(valueOf, false)) {
                    String str2 = traceContext.f48007h;
                    if (str2 != null) {
                        Double valueOf2 = Double.valueOf(Double.parseDouble(str2));
                        if (io.sentry.util.a.l(valueOf2, false)) {
                            return new TracesSamplingDecision(Boolean.TRUE, valueOf, valueOf2);
                        }
                    }
                    return io.sentry.util.a.b(new TracesSamplingDecision(Boolean.TRUE, valueOf));
                }
                iLogger.n(SentryLevel.ERROR, "Invalid sample rate parsed from TraceContext: %s", str);
            } catch (Exception unused) {
                iLogger.n(SentryLevel.ERROR, "Unable to parse sample rate from TraceContext: %s", str);
            }
        }
        return new TracesSamplingDecision(Boolean.TRUE, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0284 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x028b A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(io.sentry.SentryEnvelope r20, io.sentry.Hint r21) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C3884s0.e(io.sentry.SentryEnvelope, io.sentry.Hint):void");
    }

    public final boolean f(Hint hint) {
        Object obj = hint.get("sentry:typeCheckHint");
        if (obj instanceof io.sentry.hints.f) {
            return ((io.sentry.hints.f) obj).d();
        }
        Mj.a.J(io.sentry.hints.f.class, obj, this.f49525h);
        return true;
    }
}
