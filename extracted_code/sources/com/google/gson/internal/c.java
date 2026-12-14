package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* loaded from: classes.dex */
public final class c implements WildcardType, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Type f33288a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f33289b;

    public c(Type[] typeArr, Type[] typeArr2) {
        d.b(typeArr2.length <= 1);
        d.b(typeArr.length == 1);
        if (typeArr2.length != 1) {
            Objects.requireNonNull(typeArr[0]);
            d.c(typeArr[0]);
            this.f33289b = null;
            this.f33288a = d.a(typeArr[0]);
            return;
        }
        Objects.requireNonNull(typeArr2[0]);
        d.c(typeArr2[0]);
        d.b(typeArr[0] == Object.class);
        this.f33289b = d.a(typeArr2[0]);
        this.f33288a = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && d.d(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f33289b;
        return type != null ? new Type[]{type} : d.f33290a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f33288a};
    }

    public final int hashCode() {
        Type type = this.f33289b;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.f33288a.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f33289b;
        if (type != null) {
            return "? super " + d.i(type);
        }
        Type type2 = this.f33288a;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + d.i(type2);
    }
}
