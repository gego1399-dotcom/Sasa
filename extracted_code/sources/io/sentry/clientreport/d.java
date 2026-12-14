package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.EnumC3853e1;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.V0;
import io.sentry.W0;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.LazyEvaluator;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class d implements IClientReportRecorder {

    /* renamed from: a, reason: collision with root package name */
    public final Zg.a f49057a = new Zg.a(23);

    /* renamed from: b, reason: collision with root package name */
    public final SentryOptions f49058b;

    public d(SentryOptions sentryOptions) {
        this.f49058b = sentryOptions;
    }

    public static DataCategory b(EnumC3853e1 enumC3853e1) {
        return EnumC3853e1.Event.equals(enumC3853e1) ? DataCategory.Error : EnumC3853e1.Session.equals(enumC3853e1) ? DataCategory.Session : EnumC3853e1.Transaction.equals(enumC3853e1) ? DataCategory.Transaction : EnumC3853e1.UserFeedback.equals(enumC3853e1) ? DataCategory.UserReport : EnumC3853e1.Feedback.equals(enumC3853e1) ? DataCategory.Feedback : EnumC3853e1.Profile.equals(enumC3853e1) ? DataCategory.Profile : EnumC3853e1.ProfileChunk.equals(enumC3853e1) ? DataCategory.ProfileChunkUi : EnumC3853e1.Attachment.equals(enumC3853e1) ? DataCategory.Attachment : EnumC3853e1.CheckIn.equals(enumC3853e1) ? DataCategory.Monitor : EnumC3853e1.ReplayVideo.equals(enumC3853e1) ? DataCategory.Replay : EnumC3853e1.Log.equals(enumC3853e1) ? DataCategory.LogItem : EnumC3853e1.Span.equals(enumC3853e1) ? DataCategory.Span : EnumC3853e1.TraceMetric.equals(enumC3853e1) ? DataCategory.TraceMetric : DataCategory.Default;
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public final void a(DiscardReason discardReason, DataCategory dataCategory) {
        d(discardReason, dataCategory, 1L);
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public final void c(DiscardReason discardReason, SentryEnvelope sentryEnvelope) {
        if (sentryEnvelope == null) {
            return;
        }
        try {
            Iterator it = sentryEnvelope.f47938b.iterator();
            while (it.hasNext()) {
                f(discardReason, (V0) it.next());
            }
        } catch (Throwable th2) {
            this.f49058b.getLogger().h(SentryLevel.ERROR, th2, "Unable to record lost envelope.", new Object[0]);
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public final void d(DiscardReason discardReason, DataCategory dataCategory, long j10) {
        try {
            g(discardReason.getReason(), dataCategory.getCategory(), Long.valueOf(j10));
            e(discardReason, dataCategory, Long.valueOf(j10));
        } catch (Throwable th2) {
            this.f49058b.getLogger().h(SentryLevel.ERROR, th2, "Unable to record lost event.", new Object[0]);
        }
    }

    public final void e(DiscardReason discardReason, DataCategory dataCategory, Long l10) {
        SentryOptions sentryOptions = this.f49058b;
        if (sentryOptions.getOnDiscard() != null) {
            try {
                sentryOptions.getOnDiscard().execute(discardReason, dataCategory, l10);
            } catch (Throwable th2) {
                sentryOptions.getLogger().j(SentryLevel.ERROR, "The onDiscard callback threw an exception.", th2);
            }
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public final void f(DiscardReason discardReason, V0 v02) {
        long intValue;
        SentryOptions sentryOptions = this.f49058b;
        if (v02 == null) {
            return;
        }
        try {
            W0 w02 = v02.f48047a;
            EnumC3853e1 enumC3853e1 = w02.f48055e;
            if (EnumC3853e1.ClientReport.equals(enumC3853e1)) {
                try {
                    h(v02.f(sentryOptions.getSerializer()));
                    return;
                } catch (Exception unused) {
                    sentryOptions.getLogger().n(SentryLevel.ERROR, "Unable to restore counts from previous client report.", new Object[0]);
                    return;
                }
            }
            DataCategory b7 = b(enumC3853e1);
            if (b7.equals(DataCategory.Transaction)) {
                SentryTransaction i10 = v02.i(sentryOptions.getSerializer());
                if (i10 != null) {
                    ArrayList arrayList = i10.f49281d;
                    String reason = discardReason.getReason();
                    DataCategory dataCategory = DataCategory.Span;
                    g(reason, dataCategory.getCategory(), Long.valueOf(arrayList.size() + 1));
                    e(discardReason, dataCategory, Long.valueOf(arrayList.size() + 1));
                }
                g(discardReason.getReason(), b7.getCategory(), 1L);
                e(discardReason, b7, 1L);
                return;
            }
            if (b7.equals(DataCategory.LogItem)) {
                intValue = w02.f48052b != null ? r3.intValue() : 1L;
                g(discardReason.getReason(), b7.getCategory(), Long.valueOf(intValue));
                g(discardReason.getReason(), DataCategory.LogByte.getCategory(), Long.valueOf(v02.g().length));
                e(discardReason, b7, Long.valueOf(intValue));
                return;
            }
            if (!b7.equals(DataCategory.TraceMetric)) {
                g(discardReason.getReason(), b7.getCategory(), 1L);
                e(discardReason, b7, 1L);
                return;
            }
            intValue = w02.f48052b != null ? r3.intValue() : 1L;
            g(discardReason.getReason(), b7.getCategory(), Long.valueOf(intValue));
            g(discardReason.getReason(), DataCategory.TraceMetricByte.getCategory(), Long.valueOf(v02.g().length));
            e(discardReason, b7, Long.valueOf(intValue));
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Unable to record lost envelope item.", new Object[0]);
        }
    }

    public final void g(String str, String str2, Long l10) {
        AtomicLong atomicLong = (AtomicLong) ((Map) ((LazyEvaluator) this.f49057a.f19319b).a()).get(new c(str, str2));
        if (atomicLong != null) {
            atomicLong.addAndGet(l10.longValue());
        }
    }

    public final void h(b bVar) {
        if (bVar == null) {
            return;
        }
        Iterator it = bVar.f49053b.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            g(fVar.c(), fVar.a(), fVar.b());
        }
    }

    @Override // io.sentry.clientreport.IClientReportRecorder
    public final SentryEnvelope j(SentryEnvelope sentryEnvelope) {
        SentryOptions sentryOptions = this.f49058b;
        Date date = new Date();
        Zg.a aVar = this.f49057a;
        aVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((Map) ((LazyEvaluator) aVar.f19319b).a()).entrySet()) {
            long andSet = ((AtomicLong) entry.getValue()).getAndSet(0L);
            Long valueOf = Long.valueOf(andSet);
            if (andSet > 0) {
                arrayList.add(new f(((c) entry.getKey()).f49055a, ((c) entry.getKey()).f49056b, valueOf));
            }
        }
        b bVar = arrayList.isEmpty() ? null : new b(date, arrayList);
        if (bVar == null) {
            return sentryEnvelope;
        }
        try {
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Attaching client report to envelope.", new Object[0]);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = sentryEnvelope.f47938b.iterator();
            while (it.hasNext()) {
                arrayList2.add((V0) it.next());
            }
            arrayList2.add(V0.b(sentryOptions.getSerializer(), bVar));
            return new SentryEnvelope(sentryEnvelope.f47937a, arrayList2);
        } catch (Throwable th2) {
            sentryOptions.getLogger().h(SentryLevel.ERROR, th2, "Unable to attach client report to envelope.", new Object[0]);
            return sentryEnvelope;
        }
    }
}
