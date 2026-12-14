package Mk;

import Ak.AbstractC0105b;
import Uj.n0;
import Uj.r0;
import Uj.t0;
import ak.InterfaceC1191j;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class o extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10401c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10402d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f10403e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10404f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(s sVar, AbstractC0105b abstractC0105b, int i10, int i11) {
        super(0);
        this.f10401c = i11;
        this.f10402d = sVar;
        this.f10403e = abstractC0105b;
        this.f10404f = i10;
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10401c) {
            case 0:
                s sVar = (s) this.f10402d;
                B9.g gVar = sVar.f10419a;
                v a2 = sVar.a((InterfaceC1191j) gVar.f1730d);
                List G02 = a2 != null ? CollectionsKt.G0(((i) gVar.f1728b).f10376e.p(a2, (AbstractC0105b) this.f10403e, this.f10404f)) : null;
                return G02 == null ? CollectionsKt.emptyList() : G02;
            case 1:
                s sVar2 = (s) this.f10402d;
                B9.g gVar2 = sVar2.f10419a;
                v a10 = sVar2.a((InterfaceC1191j) gVar2.f1730d);
                List t9 = a10 != null ? ((i) gVar2.f1728b).f10376e.t(a10, (AbstractC0105b) this.f10403e, this.f10404f) : null;
                return t9 == null ? CollectionsKt.emptyList() : t9;
            default:
                n0 n0Var = (n0) this.f10402d;
                t0 t0Var = n0Var.f16356b;
                Type type = t0Var != null ? (Type) t0Var.invoke() : null;
                if (type instanceof Class) {
                    Class cls = (Class) type;
                    Class componentType = cls.isArray() ? cls.getComponentType() : Object.class;
                    Intrinsics.c(componentType, "{\n                      …                        }");
                    return componentType;
                }
                boolean z5 = type instanceof GenericArrayType;
                int i10 = this.f10404f;
                if (z5) {
                    if (i10 == 0) {
                        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                        Intrinsics.c(genericComponentType, "{\n                      …                        }");
                        return genericComponentType;
                    }
                    throw new r0("Array type has been queried for a non-0th argument: " + n0Var);
                }
                if (!(type instanceof ParameterizedType)) {
                    throw new r0("Non-generic type has been queried for arguments: " + n0Var);
                }
                Type type2 = (Type) ((List) this.f10403e.getValue()).get(i10);
                if (type2 instanceof WildcardType) {
                    WildcardType wildcardType = (WildcardType) type2;
                    Type[] lowerBounds = wildcardType.getLowerBounds();
                    Intrinsics.c(lowerBounds, "argument.lowerBounds");
                    Type type3 = (Type) ArraysKt.I(lowerBounds);
                    if (type3 == null) {
                        Type[] upperBounds = wildcardType.getUpperBounds();
                        Intrinsics.c(upperBounds, "argument.upperBounds");
                        type2 = (Type) ArraysKt.H(upperBounds);
                    } else {
                        type2 = type3;
                    }
                }
                Intrinsics.c(type2, "{\n                      …                        }");
                return type2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(n0 n0Var, int i10, Lazy lazy) {
        super(0);
        this.f10401c = 2;
        this.f10402d = n0Var;
        this.f10404f = i10;
        this.f10403e = lazy;
    }
}
