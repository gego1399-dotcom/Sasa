package io.sentry;

import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class SentryEnvelope {

    /* renamed from: a, reason: collision with root package name */
    public final P0 f47937a;

    /* renamed from: b, reason: collision with root package name */
    public final Iterable f47938b;

    public SentryEnvelope(P0 p02, List list) {
        io.sentry.util.a.p(p02, "SentryEnvelopeHeader is required.");
        this.f47937a = p02;
        io.sentry.util.a.p(list, "SentryEnvelope items are required.");
        this.f47938b = list;
    }

    public SentryEnvelope(SentryId sentryId, SdkVersion sdkVersion, V0 v02) {
        this.f47937a = new P0(sentryId, sdkVersion, null);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(v02);
        this.f47938b = arrayList;
    }
}
