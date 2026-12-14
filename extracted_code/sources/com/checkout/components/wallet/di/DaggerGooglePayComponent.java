package com.checkout.components.wallet.di;

/* loaded from: classes3.dex */
public final class DaggerGooglePayComponent {

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        private GooglePayModule f26522a;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        public final GooglePayComponent build() {
            if (this.f26522a == null) {
                this.f26522a = new GooglePayModule();
            }
            return new a(this.f26522a);
        }

        public final Builder googlePayModule(GooglePayModule googlePayModule) {
            googlePayModule.getClass();
            this.f26522a = googlePayModule;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder(0);
    }

    public static GooglePayComponent create() {
        return new Builder(0).build();
    }
}
