package Rj;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class F implements ParameterizedType, Type {

    /* renamed from: a, reason: collision with root package name */
    public final Class f14568a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f14569b;

    /* renamed from: c, reason: collision with root package name */
    public final Type[] f14570c;

    public F(Class cls, Type type, ArrayList arrayList) {
        this.f14568a = cls;
        this.f14569b = type;
        this.f14570c = (Type[]) arrayList.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return Intrinsics.areEqual(this.f14568a, parameterizedType.getRawType()) && Intrinsics.areEqual(this.f14569b, parameterizedType.getOwnerType()) && Arrays.equals(this.f14570c, parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.f14570c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f14569b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f14568a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        StringBuilder sb2 = new StringBuilder();
        Class cls = this.f14568a;
        Type type = this.f14569b;
        if (type != null) {
            sb2.append(J.f(type));
            sb2.append("$");
            sb2.append(cls.getSimpleName());
        } else {
            sb2.append(J.f(cls));
        }
        Type[] typeArr = this.f14570c;
        if (typeArr.length != 0) {
            E e10 = E.f14567a;
            ArraysKt___ArraysKt.l(typeArr, sb2, ", ", "<", ">", "...", E.f14567a);
        }
        return sb2.toString();
    }

    public final int hashCode() {
        int hashCode = this.f14568a.hashCode();
        Type type = this.f14569b;
        return (hashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(this.f14570c);
    }

    public final String toString() {
        return getTypeName();
    }
}
