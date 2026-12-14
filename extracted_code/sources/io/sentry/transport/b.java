package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.N0;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.clientreport.DiscardReason;
import java.io.IOException;
import java.util.Date;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final SentryEnvelope f49548a;

    /* renamed from: b, reason: collision with root package name */
    public final Hint f49549b;

    /* renamed from: c, reason: collision with root package name */
    public final IEnvelopeCache f49550c;

    /* renamed from: d, reason: collision with root package name */
    public final o f49551d = new o(-1);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f49552e;

    public b(c cVar, SentryEnvelope sentryEnvelope, Hint hint, IEnvelopeCache iEnvelopeCache) {
        this.f49552e = cVar;
        io.sentry.util.a.p(sentryEnvelope, "Envelope is required.");
        this.f49548a = sentryEnvelope;
        this.f49549b = hint;
        io.sentry.util.a.p(iEnvelopeCache, "EnvelopeCache is required.");
        this.f49550c = iEnvelopeCache;
    }

    public static /* synthetic */ void a(b bVar, A2.k kVar, io.sentry.hints.k kVar2) {
        bVar.f49552e.f49555c.getLogger().n(SentryLevel.DEBUG, "Marking envelope submission result: %s", Boolean.valueOf(kVar.L()));
        kVar2.b(kVar.L());
    }

    public final A2.k b() {
        Class cls;
        N0 a2;
        SentryEnvelope sentryEnvelope = this.f49548a;
        sentryEnvelope.f47937a.f47868d = null;
        IEnvelopeCache iEnvelopeCache = this.f49550c;
        Hint hint = this.f49549b;
        boolean t02 = iEnvelopeCache.t0(sentryEnvelope, hint);
        Object obj = hint.get("sentry:typeCheckHint");
        boolean isInstance = io.sentry.hints.c.class.isInstance(hint.get("sentry:typeCheckHint"));
        c cVar = this.f49552e;
        if (isInstance && obj != null) {
            io.sentry.hints.c cVar2 = (io.sentry.hints.c) obj;
            SentryOptions sentryOptions = cVar.f49555c;
            if (cVar2.e(sentryEnvelope.f47937a.f47865a)) {
                cVar2.f49121a.countDown();
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Disk flush envelope fired", new Object[0]);
            } else {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Not firing envelope flush as there's an ongoing transaction", new Object[0]);
            }
        }
        SentryOptions sentryOptions2 = cVar.f49555c;
        if (!cVar.f49557e.isConnected()) {
            Object obj2 = hint.get("sentry:typeCheckHint");
            boolean isInstance2 = io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint"));
            o oVar = this.f49551d;
            if (isInstance2 && obj2 != null) {
                ((io.sentry.hints.h) obj2).c(true);
                return oVar;
            }
            if (!t02) {
                Mj.a.J(io.sentry.hints.h.class, obj2, sentryOptions2.getLogger());
                sentryOptions2.getClientReportRecorder().c(DiscardReason.NETWORK_ERROR, sentryEnvelope);
            }
            return oVar;
        }
        SentryEnvelope j10 = sentryOptions2.getClientReportRecorder().j(sentryEnvelope);
        try {
            a2 = sentryOptions2.getDateProvider().a();
            cls = io.sentry.hints.h.class;
        } catch (IOException e10) {
            e = e10;
            cls = io.sentry.hints.h.class;
        }
        try {
            j10.f47937a.f47868d = new Date((long) (a2.d() / 1000000.0d));
            A2.k d7 = cVar.f49558f.d(j10);
            if (d7.L()) {
                iEnvelopeCache.k(sentryEnvelope);
                return d7;
            }
            String str = "The transport failed to send the envelope with response code " + d7.E();
            sentryOptions2.getLogger().n(SentryLevel.ERROR, str, new Object[0]);
            if (d7.E() >= 400) {
                iEnvelopeCache.k(sentryEnvelope);
                if (d7.E() != 429) {
                    sentryOptions2.getClientReportRecorder().c(DiscardReason.SEND_ERROR, j10);
                }
            }
            throw new IllegalStateException(str);
        } catch (IOException e11) {
            e = e11;
            Object obj3 = hint.get("sentry:typeCheckHint");
            Class cls2 = cls;
            if (cls2.isInstance(hint.get("sentry:typeCheckHint")) && obj3 != null) {
                ((io.sentry.hints.h) obj3).c(true);
            } else if (!t02) {
                Mj.a.J(cls2, obj3, sentryOptions2.getLogger());
                sentryOptions2.getClientReportRecorder().c(DiscardReason.NETWORK_ERROR, j10);
            }
            throw new IllegalStateException("Sending the event failed.", e);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f49552e.f49559g = this;
        A2.k kVar = this.f49551d;
        try {
            kVar = b();
            this.f49552e.f49555c.getLogger().n(SentryLevel.DEBUG, "Envelope flushed", new Object[0]);
        } catch (Throwable th2) {
            try {
                this.f49552e.f49555c.getLogger().h(SentryLevel.ERROR, th2, "Envelope submission failed", new Object[0]);
                throw th2;
            } finally {
                Hint hint = this.f49549b;
                Object obj = hint.get("sentry:typeCheckHint");
                if (io.sentry.hints.k.class.isInstance(hint.get("sentry:typeCheckHint")) && obj != null) {
                    a(this, kVar, (io.sentry.hints.k) obj);
                }
                this.f49552e.f49559g = null;
            }
        }
    }
}
