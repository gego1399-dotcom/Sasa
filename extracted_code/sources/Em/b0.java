package Em;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* loaded from: classes4.dex */
public final class b0 implements GenericArrayType {

    /* renamed from: a, reason: collision with root package name */
    public final Type f4436a;

    public b0(Type type) {
        this.f4436a = type;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && e0.e(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f4436a;
    }

    public final int hashCode() {
        return this.f4436a.hashCode();
    }

    public final String toString() {
        return e0.r(this.f4436a) + "[]";
    }
}
