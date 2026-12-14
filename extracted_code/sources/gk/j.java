package gk;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4671d;

/* loaded from: classes4.dex */
public final class j extends AbstractC3405E implements InterfaceC4671d {

    /* renamed from: a, reason: collision with root package name */
    public final Type f45503a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC3405E f45504b;

    /* renamed from: c, reason: collision with root package name */
    public final Collection f45505c;

    /* JADX WARN: Multi-variable type inference failed */
    public j(Type type) {
        AbstractC3405E c3403c;
        AbstractC3405E abstractC3405E;
        this.f45503a = type;
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    Intrinsics.c(componentType, "getComponentType()");
                    c3403c = componentType.isPrimitive() ? new C3403C(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new j(componentType) : componentType instanceof WildcardType ? new H((WildcardType) componentType) : new t(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + type.getClass() + "): " + type);
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        Intrinsics.c(genericComponentType, "genericComponentType");
        boolean z5 = genericComponentType instanceof Class;
        if (z5) {
            Class cls2 = (Class) genericComponentType;
            if (cls2.isPrimitive()) {
                abstractC3405E = new C3403C(cls2);
                this.f45504b = abstractC3405E;
                this.f45505c = CollectionsKt.emptyList();
            }
        }
        c3403c = ((genericComponentType instanceof GenericArrayType) || (z5 && ((Class) genericComponentType).isArray())) ? new j(genericComponentType) : genericComponentType instanceof WildcardType ? new H((WildcardType) genericComponentType) : new t(genericComponentType);
        abstractC3405E = c3403c;
        this.f45504b = abstractC3405E;
        this.f45505c = CollectionsKt.emptyList();
    }

    @Override // gk.AbstractC3405E
    public final Type b() {
        return this.f45503a;
    }

    @Override // qk.InterfaceC4669b
    public final Collection getAnnotations() {
        return this.f45505c;
    }
}
