package io.sentry;

/* loaded from: classes4.dex */
public final class CheckIn implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f47753a;

    /* renamed from: b, reason: collision with root package name */
    public String f47754b;

    public final String a() {
        return this.f47754b;
    }

    public final String b() {
        return this.f47753a;
    }

    public final void c(String str) {
        this.f47754b = str;
    }

    public final void d(String str) {
        this.f47753a = str;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("check_in_id");
        throw null;
    }
}
