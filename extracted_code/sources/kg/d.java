package Kg;

import Ig.S;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Set;

/* loaded from: classes4.dex */
public final class d implements ParameterizedType {

    /* renamed from: a, reason: collision with root package name */
    public final Type f9231a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f9232b;

    /* renamed from: c, reason: collision with root package name */
    public final Type[] f9233c;

    public d(Type type, Type type2, Type... typeArr) {
        if (type2 instanceof Class) {
            Class<?> enclosingClass = ((Class) type2).getEnclosingClass();
            if (type != null) {
                if (enclosingClass == null || S.d(type) != enclosingClass) {
                    throw new IllegalArgumentException("unexpected owner type for " + type2 + ": " + type);
                }
            } else if (enclosingClass != null) {
                throw new IllegalArgumentException("unexpected owner type for " + type2 + ": null");
            }
        }
        this.f9231a = type == null ? null : f.a(type);
        this.f9232b = f.a(type2);
        this.f9233c = (Type[]) typeArr.clone();
        int i10 = 0;
        while (true) {
            Type[] typeArr2 = this.f9233c;
            if (i10 >= typeArr2.length) {
                return;
            }
            typeArr2[i10].getClass();
            f.b(this.f9233c[i10]);
            Type[] typeArr3 = this.f9233c;
            typeArr3[i10] = f.a(typeArr3[i10]);
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && S.b(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f9233c.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f9231a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f9232b;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.f9233c) ^ this.f9232b.hashCode();
        Set set = f.f9236a;
        Type type = this.f9231a;
        return hashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.f9233c;
        StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
        sb2.append(f.l(this.f9232b));
        if (typeArr.length == 0) {
            return sb2.toString();
        }
        sb2.append("<");
        sb2.append(f.l(typeArr[0]));
        for (int i10 = 1; i10 < typeArr.length; i10++) {
            sb2.append(", ");
            sb2.append(f.l(typeArr[i10]));
        }
        sb2.append(">");
        return sb2.toString();
    }
}
