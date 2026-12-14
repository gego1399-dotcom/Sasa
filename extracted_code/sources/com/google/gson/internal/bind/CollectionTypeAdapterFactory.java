package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.internal.n;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class CollectionTypeAdapterFactory implements y {

    /* renamed from: a, reason: collision with root package name */
    public final Eh.c f33200a;

    public static final class Adapter<E> extends x {

        /* renamed from: a, reason: collision with root package name */
        public final x f33201a;

        /* renamed from: b, reason: collision with root package name */
        public final n f33202b;

        public Adapter(i iVar, Type type, x xVar, n nVar) {
            this.f33201a = new TypeAdapterRuntimeTypeWrapper(iVar, xVar, type);
            this.f33202b = nVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.x
        public final Object b(Qe.a aVar) {
            if (aVar.l() == 9) {
                aVar.i();
                return null;
            }
            Collection collection = (Collection) this.f33202b.h();
            aVar.N0();
            while (aVar.hasNext()) {
                collection.add(((TypeAdapterRuntimeTypeWrapper) this.f33201a).f33230b.b(aVar));
            }
            aVar.I0();
            return collection;
        }

        @Override // com.google.gson.x
        public final void c(Qe.b bVar, Object obj) {
            Collection collection = (Collection) obj;
            if (collection == null) {
                bVar.e();
                return;
            }
            bVar.N0();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f33201a.c(bVar, it.next());
            }
            bVar.I0();
        }
    }

    public CollectionTypeAdapterFactory(Eh.c cVar) {
        this.f33200a = cVar;
    }

    @Override // com.google.gson.y
    public final x create(i iVar, TypeToken typeToken) {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        com.google.gson.internal.d.b(Collection.class.isAssignableFrom(rawType));
        Type h6 = com.google.gson.internal.d.h(type, rawType, com.google.gson.internal.d.f(type, rawType, Collection.class), new HashMap());
        Class cls = h6 instanceof ParameterizedType ? ((ParameterizedType) h6).getActualTypeArguments()[0] : Object.class;
        return new Adapter(iVar, cls, iVar.e(TypeToken.get(cls)), this.f33200a.c(typeToken));
    }
}
