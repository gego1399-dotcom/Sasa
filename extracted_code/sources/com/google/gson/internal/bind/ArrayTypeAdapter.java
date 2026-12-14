package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ArrayTypeAdapter<E> extends x {

    /* renamed from: c, reason: collision with root package name */
    public static final y f33197c = new y() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.y
        public final x create(i iVar, TypeToken typeToken) {
            Type type = typeToken.getType();
            boolean z5 = type instanceof GenericArrayType;
            if (!z5 && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z5 ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new ArrayTypeAdapter(iVar, iVar.e(TypeToken.get(genericComponentType)), com.google.gson.internal.d.g(genericComponentType));
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final Class f33198a;

    /* renamed from: b, reason: collision with root package name */
    public final x f33199b;

    public ArrayTypeAdapter(i iVar, x xVar, Class cls) {
        this.f33199b = new TypeAdapterRuntimeTypeWrapper(iVar, xVar, cls);
        this.f33198a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.x
    public final Object b(Qe.a aVar) {
        if (aVar.l() == 9) {
            aVar.i();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.N0();
        while (aVar.hasNext()) {
            arrayList.add(((TypeAdapterRuntimeTypeWrapper) this.f33199b).f33230b.b(aVar));
        }
        aVar.I0();
        int size = arrayList.size();
        Class cls = this.f33198a;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object newInstance = Array.newInstance((Class<?>) cls, size);
        for (int i10 = 0; i10 < size; i10++) {
            Array.set(newInstance, i10, arrayList.get(i10));
        }
        return newInstance;
    }

    @Override // com.google.gson.x
    public final void c(Qe.b bVar, Object obj) {
        if (obj == null) {
            bVar.e();
            return;
        }
        bVar.N0();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f33199b.c(bVar, Array.get(obj, i10));
        }
        bVar.I0();
    }
}
