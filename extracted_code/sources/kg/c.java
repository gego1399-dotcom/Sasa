package Kg;

import Ig.S;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* loaded from: classes4.dex */
public final class c implements GenericArrayType {

    /* renamed from: a, reason: collision with root package name */
    public final Type f9230a;

    public c(Type type) {
        this.f9230a = f.a(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && S.b(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f9230a;
    }

    public final int hashCode() {
        return this.f9230a.hashCode();
    }

    public final String toString() {
        return f.l(this.f9230a) + "[]";
    }
}
