package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b implements ParameterizedType, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Type f33194a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f33195b;

    /* renamed from: c, reason: collision with root package name */
    public final Type[] f33196c;

    public b(Type type, Type type2, Type... typeArr) {
        Objects.requireNonNull(type2);
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z5 = true;
            boolean z6 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
            if (type == null && !z6) {
                z5 = false;
            }
            d.b(z5);
        }
        this.f33194a = type == null ? null : d.a(type);
        this.f33195b = d.a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.f33196c = typeArr2;
        int length = typeArr2.length;
        for (int i10 = 0; i10 < length; i10++) {
            Objects.requireNonNull(this.f33196c[i10]);
            d.c(this.f33196c[i10]);
            Type[] typeArr3 = this.f33196c;
            typeArr3[i10] = d.a(typeArr3[i10]);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && d.d(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f33196c.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f33194a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f33195b;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.f33196c) ^ this.f33195b.hashCode();
        Type type = this.f33194a;
        return hashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.f33196c;
        int length = typeArr.length;
        Type type = this.f33195b;
        if (length == 0) {
            return d.i(type);
        }
        StringBuilder sb2 = new StringBuilder((length + 1) * 30);
        sb2.append(d.i(type));
        sb2.append("<");
        sb2.append(d.i(typeArr[0]));
        for (int i10 = 1; i10 < length; i10++) {
            sb2.append(", ");
            sb2.append(d.i(typeArr[i10]));
        }
        sb2.append(">");
        return sb2.toString();
    }
}
