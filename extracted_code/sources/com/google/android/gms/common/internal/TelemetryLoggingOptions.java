package com.google.android.gms.common.internal;

/* loaded from: classes.dex */
public class TelemetryLoggingOptions implements Fb.b {

    /* renamed from: b, reason: collision with root package name */
    public static final TelemetryLoggingOptions f29083b = builder().build();

    /* renamed from: a, reason: collision with root package name */
    public final String f29084a;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        public String f29085a;

        private Builder() {
            throw null;
        }

        public TelemetryLoggingOptions build() {
            return new TelemetryLoggingOptions(this.f29085a);
        }

        public Builder setApi(String str) {
            this.f29085a = str;
            return this;
        }
    }

    public /* synthetic */ TelemetryLoggingOptions(String str) {
        this.f29084a = str;
    }

    public static Builder builder() {
        return new Builder();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof TelemetryLoggingOptions) {
            return Objects.equal(this.f29084a, ((TelemetryLoggingOptions) obj).f29084a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f29084a);
    }
}
