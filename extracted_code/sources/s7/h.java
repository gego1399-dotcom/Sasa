package s7;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f54841a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f54842b;

    public h(boolean z5, boolean z6) {
        this.f54841a = z5;
        this.f54842b = z6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f54841a == hVar.f54841a && this.f54842b == hVar.f54842b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f54842b) + (Boolean.hashCode(this.f54841a) * 31);
    }

    public final String toString() {
        return "RetryCardMataDataApiContext(wasRetried=" + this.f54841a + ", secondTimeRetryable=" + this.f54842b + ")";
    }
}
