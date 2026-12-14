package Em;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.EnumSet;

/* renamed from: Em.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0306k implements InterfaceC0303h, com.google.gson.internal.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4450a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f4451b;

    public /* synthetic */ C0306k(int i10, Type type) {
        this.f4450a = i10;
        this.f4451b = type;
    }

    @Override // Em.InterfaceC0303h
    public Type c() {
        switch (this.f4450a) {
        }
        return this.f4451b;
    }

    @Override // Em.InterfaceC0303h
    public Object e(C c2) {
        switch (this.f4450a) {
            case 0:
                C0307l c0307l = new C0307l(c2);
                c2.R(new C0305j(c0307l, 0));
                return c0307l;
            default:
                C0307l c0307l2 = new C0307l(c2);
                c2.R(new C0305j(c0307l2, 1));
                return c0307l2;
        }
    }

    @Override // com.google.gson.internal.n
    public Object h() {
        switch (this.f4450a) {
            case 2:
                Type type = this.f4451b;
                if (!(type instanceof ParameterizedType)) {
                    throw new com.google.gson.m("Invalid EnumSet type: " + type.toString());
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new com.google.gson.m("Invalid EnumSet type: " + type.toString());
            default:
                Type type3 = this.f4451b;
                if (!(type3 instanceof ParameterizedType)) {
                    throw new com.google.gson.m("Invalid EnumMap type: " + type3.toString());
                }
                Type type4 = ((ParameterizedType) type3).getActualTypeArguments()[0];
                if (type4 instanceof Class) {
                    return new EnumMap((Class) type4);
                }
                throw new com.google.gson.m("Invalid EnumMap type: " + type3.toString());
        }
    }
}
