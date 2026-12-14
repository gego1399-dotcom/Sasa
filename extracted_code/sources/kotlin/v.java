package kotlin;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class v implements Lazy, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public Function0 f50955a;

    /* renamed from: b, reason: collision with root package name */
    public Object f50956b;

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new f(getValue());
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        if (this.f50956b == r.f50914a) {
            Function0 function0 = this.f50955a;
            Intrinsics.checkNotNull(function0);
            this.f50956b = function0.invoke();
            this.f50955a = null;
        }
        return this.f50956b;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this.f50956b != r.f50914a;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
