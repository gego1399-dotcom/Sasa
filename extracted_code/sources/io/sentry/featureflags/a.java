package io.sentry.featureflags;

import io.sentry.protocol.g;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f49097a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f49098b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f49099c;

    public a(String str, boolean z5, Long l10) {
        this.f49097a = str;
        this.f49098b = z5;
        this.f49099c = l10;
    }

    public final g c() {
        return new g(this.f49097a, this.f49098b);
    }
}
