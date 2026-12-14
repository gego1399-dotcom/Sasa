package gk;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4671d;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class t extends AbstractC3405E implements InterfaceC4671d {

    /* renamed from: a, reason: collision with root package name */
    public final Type f45515a;

    /* renamed from: b, reason: collision with root package name */
    public final v f45516b;

    public t(Type reflectType) {
        v rVar;
        Intrinsics.d(reflectType, "reflectType");
        this.f45515a = reflectType;
        if (reflectType instanceof Class) {
            rVar = new r((Class) reflectType);
        } else if (reflectType instanceof TypeVariable) {
            rVar = new F((TypeVariable) reflectType);
        } else {
            if (!(reflectType instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + reflectType.getClass() + "): " + reflectType);
            }
            Type rawType = ((ParameterizedType) reflectType).getRawType();
            Intrinsics.b(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            rVar = new r((Class) rawType);
        }
        this.f45516b = rVar;
    }

    @Override // gk.AbstractC3405E, qk.InterfaceC4669b
    public final C3411f a(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        return null;
    }

    @Override // gk.AbstractC3405E
    public final Type b() {
        return this.f45515a;
    }

    public final ArrayList c() {
        int collectionSizeOrDefault;
        InterfaceC4671d jVar;
        List<Type> c2 = AbstractC3410e.c(this.f45515a);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(c2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (Type type : c2) {
            Intrinsics.d(type, "type");
            boolean z5 = type instanceof Class;
            if (z5) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    jVar = new C3403C(cls);
                    arrayList.add(jVar);
                }
            }
            jVar = ((type instanceof GenericArrayType) || (z5 && ((Class) type).isArray())) ? new j(type) : type instanceof WildcardType ? new H((WildcardType) type) : new t(type);
            arrayList.add(jVar);
        }
        return arrayList;
    }

    public final boolean d() {
        Type type = this.f45515a;
        if (type instanceof Class) {
            TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
            Intrinsics.c(typeParameters, "getTypeParameters()");
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // qk.InterfaceC4669b
    public final Collection getAnnotations() {
        return CollectionsKt.emptyList();
    }
}
