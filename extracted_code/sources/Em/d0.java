package Em;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* loaded from: classes4.dex */
public final class d0 implements WildcardType {

    /* renamed from: a, reason: collision with root package name */
    public final Type f4444a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f4445b;

    public d0(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr.length != 1) {
            throw new IllegalArgumentException();
        }
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            e0.d(typeArr[0]);
            this.f4445b = null;
            this.f4444a = typeArr[0];
            return;
        }
        typeArr2[0].getClass();
        e0.d(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            throw new IllegalArgumentException();
        }
        this.f4445b = typeArr2[0];
        this.f4444a = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && e0.e(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.f4445b;
        return type != null ? new Type[]{type} : e0.f4446a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.f4444a};
    }

    public final int hashCode() {
        Type type = this.f4445b;
        return (type != null ? type.hashCode() + 31 : 1) ^ (this.f4444a.hashCode() + 31);
    }

    public final String toString() {
        Type type = this.f4445b;
        if (type != null) {
            return "? super " + e0.r(type);
        }
        Type type2 = this.f4444a;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + e0.r(type2);
    }
}
