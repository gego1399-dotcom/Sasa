package Rj;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Rj.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0845a implements GenericArrayType, Type {

    /* renamed from: a, reason: collision with root package name */
    public final Type f14579a;

    public C0845a(Type elementType) {
        Intrinsics.d(elementType, "elementType");
        this.f14579a = elementType;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            return Intrinsics.areEqual(this.f14579a, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f14579a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return J.f(this.f14579a) + "[]";
    }

    public final int hashCode() {
        return this.f14579a.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}
