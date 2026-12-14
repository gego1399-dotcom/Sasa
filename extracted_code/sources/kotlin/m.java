package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class m implements Lazy, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public Function0 f50907a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f50908b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f50909c;

    public m(Function0 initializer) {
        Intrinsics.d(initializer, "initializer");
        this.f50907a = initializer;
        this.f50908b = r.f50914a;
        this.f50909c = this;
    }

    private final Object writeReplace() {
        return new f(getValue());
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object obj;
        Object obj2 = this.f50908b;
        r rVar = r.f50914a;
        if (obj2 != rVar) {
            return obj2;
        }
        synchronized (this.f50909c) {
            obj = this.f50908b;
            if (obj == rVar) {
                Function0 function0 = this.f50907a;
                Intrinsics.checkNotNull(function0);
                obj = function0.invoke();
                this.f50908b = obj;
                this.f50907a = null;
            }
        }
        return obj;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this.f50908b != r.f50914a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
