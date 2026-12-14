package kotlin;

import java.io.Serializable;

/* loaded from: classes4.dex */
public final class f implements Lazy, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Object f50861a;

    public f(Object obj) {
        this.f50861a = obj;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        return this.f50861a;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return true;
    }

    public final String toString() {
        return String.valueOf(this.f50861a);
    }
}
