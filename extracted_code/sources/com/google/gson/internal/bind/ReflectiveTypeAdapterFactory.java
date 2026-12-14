package com.google.gson.internal.bind;

import Rh.C;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.n;
import com.google.gson.m;
import com.google.gson.p;
import com.google.gson.r;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class ReflectiveTypeAdapterFactory implements y {

    /* renamed from: a, reason: collision with root package name */
    public final Eh.c f33219a;

    /* renamed from: b, reason: collision with root package name */
    public final h f33220b;

    /* renamed from: c, reason: collision with root package name */
    public final Excluder f33221c;

    /* renamed from: d, reason: collision with root package name */
    public final List f33222d;

    public static abstract class Adapter<T, A> extends x {

        /* renamed from: a, reason: collision with root package name */
        public final LinkedHashMap f33223a;

        public Adapter(LinkedHashMap linkedHashMap) {
            this.f33223a = linkedHashMap;
        }

        @Override // com.google.gson.x
        public final Object b(Qe.a aVar) {
            if (aVar.l() == 9) {
                aVar.i();
                return null;
            }
            Object d7 = d();
            try {
                aVar.D();
                while (aVar.hasNext()) {
                    e eVar = (e) this.f33223a.get(aVar.l0());
                    if (eVar != null && eVar.f33254e) {
                        f(d7, aVar, eVar);
                    }
                    aVar.N();
                }
                aVar.F();
                return e(d7);
            } catch (IllegalAccessException e10) {
                P4.y yVar = Pe.c.f12451a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
            } catch (IllegalStateException e11) {
                throw new r(e11);
            }
        }

        @Override // com.google.gson.x
        public final void c(Qe.b bVar, Object obj) {
            if (obj == null) {
                bVar.e();
                return;
            }
            bVar.D();
            try {
                Iterator it = this.f33223a.values().iterator();
                while (it.hasNext()) {
                    ((e) it.next()).a(bVar, obj);
                }
                bVar.F();
            } catch (IllegalAccessException e10) {
                P4.y yVar = Pe.c.f12451a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
            }
        }

        public abstract Object d();

        public abstract Object e(Object obj);

        public abstract void f(Object obj, Qe.a aVar, e eVar);
    }

    public static final class FieldReflectionAdapter<T> extends Adapter<T, T> {

        /* renamed from: b, reason: collision with root package name */
        public final n f33224b;

        public FieldReflectionAdapter(n nVar, LinkedHashMap linkedHashMap) {
            super(linkedHashMap);
            this.f33224b = nVar;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object d() {
            return this.f33224b.h();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object e(Object obj) {
            return obj;
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void f(Object obj, Qe.a aVar, e eVar) {
            Field field = eVar.f33251b;
            Object b7 = eVar.f33257h.b(aVar);
            if (b7 == null && eVar.f33260k) {
                return;
            }
            if (eVar.f33261l) {
                throw new m(C.p("Cannot set value of 'static final' ", Pe.c.d(field, false)));
            }
            field.set(obj, b7);
        }
    }

    /* loaded from: classes3.dex */
    public static final class RecordAdapter<T> extends Adapter<T, Object[]> {

        /* renamed from: e, reason: collision with root package name */
        public static final HashMap f33225e;

        /* renamed from: b, reason: collision with root package name */
        public final Constructor f33226b;

        /* renamed from: c, reason: collision with root package name */
        public final Object[] f33227c;

        /* renamed from: d, reason: collision with root package name */
        public final HashMap f33228d;

        static {
            HashMap hashMap = new HashMap();
            hashMap.put(Byte.TYPE, (byte) 0);
            hashMap.put(Short.TYPE, (short) 0);
            hashMap.put(Integer.TYPE, 0);
            hashMap.put(Long.TYPE, 0L);
            hashMap.put(Float.TYPE, Float.valueOf(BitmapDescriptorFactory.HUE_RED));
            hashMap.put(Double.TYPE, Double.valueOf(0.0d));
            hashMap.put(Character.TYPE, (char) 0);
            hashMap.put(Boolean.TYPE, Boolean.FALSE);
            f33225e = hashMap;
        }

        public RecordAdapter(Class cls, LinkedHashMap linkedHashMap) {
            super(linkedHashMap);
            this.f33228d = new HashMap();
            P4.y yVar = Pe.c.f12451a;
            Constructor Z10 = yVar.Z(cls);
            this.f33226b = Z10;
            Pe.c.e(Z10);
            String[] e02 = yVar.e0(cls);
            for (int i10 = 0; i10 < e02.length; i10++) {
                this.f33228d.put(e02[i10], Integer.valueOf(i10));
            }
            Class<?>[] parameterTypes = this.f33226b.getParameterTypes();
            this.f33227c = new Object[parameterTypes.length];
            for (int i11 = 0; i11 < parameterTypes.length; i11++) {
                this.f33227c[i11] = f33225e.get(parameterTypes[i11]);
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object d() {
            return (Object[]) this.f33227c.clone();
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final Object e(Object obj) {
            Object[] objArr = (Object[]) obj;
            Constructor constructor = this.f33226b;
            try {
                return constructor.newInstance(objArr);
            } catch (IllegalAccessException e10) {
                P4.y yVar = Pe.c.f12451a;
                throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
            } catch (IllegalArgumentException e11) {
                e = e11;
                throw new RuntimeException("Failed to invoke constructor '" + Pe.c.b(constructor) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e12) {
                e = e12;
                throw new RuntimeException("Failed to invoke constructor '" + Pe.c.b(constructor) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Failed to invoke constructor '" + Pe.c.b(constructor) + "' with args " + Arrays.toString(objArr), e13.getCause());
            }
        }

        @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter
        public final void f(Object obj, Qe.a aVar, e eVar) {
            Object[] objArr = (Object[]) obj;
            String str = eVar.f33252c;
            Integer num = (Integer) this.f33228d.get(str);
            if (num == null) {
                throw new IllegalStateException("Could not find the index in the constructor '" + Pe.c.b(this.f33226b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
            }
            int intValue = num.intValue();
            Object b7 = eVar.f33257h.b(aVar);
            if (b7 != null || !eVar.f33260k) {
                objArr[intValue] = b7;
            } else {
                StringBuilder v10 = C.v("null is not allowed as value for record component '", str, "' of primitive type; at path ");
                v10.append(aVar.d(false));
                throw new p(v10.toString());
            }
        }
    }

    public ReflectiveTypeAdapterFactory(Eh.c cVar, h hVar, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory, List list) {
        this.f33219a = cVar;
        this.f33220b = hVar;
        this.f33221c = excluder;
        this.f33222d = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.LinkedHashMap a(com.google.gson.i r27, com.google.gson.reflect.TypeToken r28, java.lang.Class r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.a(com.google.gson.i, com.google.gson.reflect.TypeToken, java.lang.Class, boolean):java.util.LinkedHashMap");
    }

    public final boolean b(Field field, boolean z5) {
        Class<?> type = field.getType();
        Excluder excluder = this.f33221c;
        excluder.getClass();
        if (Excluder.c(type)) {
            return false;
        }
        excluder.b(z5);
        if ((136 & field.getModifiers()) != 0 || field.isSynthetic()) {
            return false;
        }
        if (excluder.f33184a) {
            Ne.a aVar = (Ne.a) field.getAnnotation(Ne.a.class);
            if (aVar == null) {
                return false;
            }
            if (z5) {
                if (!aVar.serialize()) {
                    return false;
                }
            } else if (!aVar.deserialize()) {
                return false;
            }
        }
        if (Excluder.c(field.getType())) {
            return false;
        }
        List list = z5 ? excluder.f33185b : excluder.f33186c;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw C.h(it);
        }
        return true;
    }

    @Override // com.google.gson.y
    public final x create(i iVar, TypeToken typeToken) {
        Class rawType = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        com.google.gson.internal.d.e(this.f33222d);
        return Pe.c.f12451a.m0(rawType) ? new RecordAdapter(rawType, a(iVar, typeToken, rawType, true)) : new FieldReflectionAdapter(this.f33219a.c(typeToken), a(iVar, typeToken, rawType, false));
    }
}
