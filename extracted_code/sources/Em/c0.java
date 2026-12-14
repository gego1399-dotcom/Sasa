package Em;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class c0 implements ParameterizedType {

    /* renamed from: a, reason: collision with root package name */
    public final Type f4440a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f4441b;

    /* renamed from: c, reason: collision with root package name */
    public final Type[] f4442c;

    public c0(Type type, Type type2, Type... typeArr) {
        if (type2 instanceof Class) {
            if ((type == null) != (((Class) type2).getEnclosingClass() == null)) {
                throw new IllegalArgumentException();
            }
        }
        for (Type type3 : typeArr) {
            Objects.requireNonNull(type3, "typeArgument == null");
            e0.d(type3);
        }
        this.f4440a = type;
        this.f4441b = type2;
        this.f4442c = (Type[]) typeArr.clone();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ParameterizedType) && e0.e(this, (ParameterizedType) obj);
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.f4442c.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.f4440a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.f4441b;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.f4442c) ^ this.f4441b.hashCode();
        Type type = this.f4440a;
        return hashCode ^ (type != null ? type.hashCode() : 0);
    }

    public final String toString() {
        Type[] typeArr = this.f4442c;
        int length = typeArr.length;
        Type type = this.f4441b;
        if (length == 0) {
            return e0.r(type);
        }
        StringBuilder sb2 = new StringBuilder((typeArr.length + 1) * 30);
        sb2.append(e0.r(type));
        sb2.append("<");
        sb2.append(e0.r(typeArr[0]));
        for (int i10 = 1; i10 < typeArr.length; i10++) {
            sb2.append(", ");
            sb2.append(e0.r(typeArr[i10]));
        }
        sb2.append(">");
        return sb2.toString();
    }
}
