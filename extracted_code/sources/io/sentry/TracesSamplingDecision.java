package io.sentry;

/* loaded from: classes.dex */
public final class TracesSamplingDecision {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f48012a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f48013b;

    /* renamed from: c, reason: collision with root package name */
    public final Double f48014c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f48015d;

    /* renamed from: e, reason: collision with root package name */
    public final Double f48016e;

    public TracesSamplingDecision(Boolean bool, Double d7) {
        this(bool, d7, null, Boolean.FALSE, null);
    }

    public TracesSamplingDecision(Boolean bool, Double d7, Double d8) {
        this(bool, d7, d8, Boolean.FALSE, null);
    }

    public TracesSamplingDecision(Boolean bool, Double d7, Double d8, Boolean bool2, Double d10) {
        this.f48012a = bool;
        this.f48013b = d7;
        this.f48014c = d8;
        this.f48015d = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
        this.f48016e = d10;
    }
}
