package com.google.gson.internal.bind;

import A.B;
import Rh.C;
import com.google.gson.i;
import com.google.gson.internal.n;
import com.google.gson.r;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes.dex */
public final class MapTypeAdapterFactory implements y {

    /* renamed from: a, reason: collision with root package name */
    public final Eh.c f33208a;

    public final class Adapter<K, V> extends x {

        /* renamed from: a, reason: collision with root package name */
        public final x f33209a;

        /* renamed from: b, reason: collision with root package name */
        public final x f33210b;

        /* renamed from: c, reason: collision with root package name */
        public final n f33211c;

        public Adapter(MapTypeAdapterFactory mapTypeAdapterFactory, i iVar, Type type, x xVar, Type type2, x xVar2, n nVar) {
            this.f33209a = new TypeAdapterRuntimeTypeWrapper(iVar, xVar, type);
            this.f33210b = new TypeAdapterRuntimeTypeWrapper(iVar, xVar2, type2);
            this.f33211c = nVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.x
        public final Object b(Qe.a aVar) {
            int l10 = aVar.l();
            if (l10 == 9) {
                aVar.i();
                return null;
            }
            Map map = (Map) this.f33211c.h();
            x xVar = this.f33210b;
            x xVar2 = this.f33209a;
            if (l10 == 1) {
                aVar.N0();
                while (aVar.hasNext()) {
                    aVar.N0();
                    Object b7 = ((TypeAdapterRuntimeTypeWrapper) xVar2).f33230b.b(aVar);
                    if (map.put(b7, ((TypeAdapterRuntimeTypeWrapper) xVar).f33230b.b(aVar)) != null) {
                        throw new r(C.m(b7, "duplicate key: "));
                    }
                    aVar.I0();
                }
                aVar.I0();
                return map;
            }
            aVar.D();
            while (aVar.hasNext()) {
                x5.f.f57416c.getClass();
                int i10 = aVar.f12881h;
                if (i10 == 0) {
                    i10 = aVar.b();
                }
                if (i10 == 13) {
                    aVar.f12881h = 9;
                } else if (i10 == 12) {
                    aVar.f12881h = 8;
                } else {
                    if (i10 != 14) {
                        throw new IllegalStateException("Expected a name but was " + B.E(aVar.l()) + aVar.f());
                    }
                    aVar.f12881h = 10;
                }
                Object b8 = ((TypeAdapterRuntimeTypeWrapper) xVar2).f33230b.b(aVar);
                if (map.put(b8, ((TypeAdapterRuntimeTypeWrapper) xVar).f33230b.b(aVar)) != null) {
                    throw new r(C.m(b8, "duplicate key: "));
                }
            }
            aVar.F();
            return map;
        }

        @Override // com.google.gson.x
        public final void c(Qe.b bVar, Object obj) {
            Map map = (Map) obj;
            if (map == null) {
                bVar.e();
                return;
            }
            bVar.D();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                bVar.c(String.valueOf(entry.getKey()));
                this.f33210b.c(bVar, entry.getValue());
            }
            bVar.F();
        }
    }

    public MapTypeAdapterFactory(Eh.c cVar) {
        this.f33208a = cVar;
    }

    @Override // com.google.gson.y
    public final x create(i iVar, TypeToken typeToken) {
        Type[] actualTypeArguments;
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        if (!Map.class.isAssignableFrom(rawType)) {
            return null;
        }
        if (type == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            if (type instanceof WildcardType) {
                type = ((WildcardType) type).getUpperBounds()[0];
            }
            com.google.gson.internal.d.b(Map.class.isAssignableFrom(rawType));
            Type h6 = com.google.gson.internal.d.h(type, rawType, com.google.gson.internal.d.f(type, rawType, Map.class), new HashMap());
            actualTypeArguments = h6 instanceof ParameterizedType ? ((ParameterizedType) h6).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        Type[] typeArr = actualTypeArguments;
        return new Adapter(this, iVar, typeArr[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? g.f33267c : iVar.e(TypeToken.get(type2)), typeArr[1], iVar.e(TypeToken.get(actualTypeArguments[1])), this.f33208a.c(typeToken));
    }
}
