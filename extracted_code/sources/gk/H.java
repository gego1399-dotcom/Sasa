package gk;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4671d;

/* loaded from: classes4.dex */
public final class H extends AbstractC3405E implements InterfaceC4671d {

    /* renamed from: a, reason: collision with root package name */
    public final WildcardType f45487a;

    /* renamed from: b, reason: collision with root package name */
    public final Collection f45488b = CollectionsKt.emptyList();

    public H(WildcardType wildcardType) {
        this.f45487a = wildcardType;
    }

    @Override // gk.AbstractC3405E
    public final Type b() {
        return this.f45487a;
    }

    public final AbstractC3405E c() {
        WildcardType wildcardType = this.f45487a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + wildcardType);
        }
        if (lowerBounds.length == 1) {
            Object X10 = ArraysKt.X(lowerBounds);
            Intrinsics.c(X10, "lowerBounds.single()");
            Type type = (Type) X10;
            boolean z5 = type instanceof Class;
            if (z5) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new C3403C(cls);
                }
            }
            return ((type instanceof GenericArrayType) || (z5 && ((Class) type).isArray())) ? new j(type) : type instanceof WildcardType ? new H((WildcardType) type) : new t(type);
        }
        if (upperBounds.length != 1) {
            return null;
        }
        Type ub2 = (Type) ArraysKt.X(upperBounds);
        if (Intrinsics.areEqual(ub2, Object.class)) {
            return null;
        }
        Intrinsics.c(ub2, "ub");
        boolean z6 = ub2 instanceof Class;
        if (z6) {
            Class cls2 = (Class) ub2;
            if (cls2.isPrimitive()) {
                return new C3403C(cls2);
            }
        }
        return ((ub2 instanceof GenericArrayType) || (z6 && ((Class) ub2).isArray())) ? new j(ub2) : ub2 instanceof WildcardType ? new H((WildcardType) ub2) : new t(ub2);
    }

    @Override // qk.InterfaceC4669b
    public final Collection getAnnotations() {
        return this.f45488b;
    }
}
