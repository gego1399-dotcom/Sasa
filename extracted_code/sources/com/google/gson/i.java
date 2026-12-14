package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final ThreadLocal f33175a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f33176b;

    /* renamed from: c, reason: collision with root package name */
    public final Eh.c f33177c;

    /* renamed from: d, reason: collision with root package name */
    public final JsonAdapterAnnotationTypeAdapterFactory f33178d;

    /* renamed from: e, reason: collision with root package name */
    public final List f33179e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f33180f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f33181g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f33182h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i() {
        /*
            r13 = this;
            com.google.gson.internal.Excluder r1 = com.google.gson.internal.Excluder.f33183d
            java.util.Map r3 = java.util.Collections.EMPTY_MAP
            java.util.List r9 = java.util.Collections.EMPTY_LIST
            com.google.gson.s r10 = com.google.gson.w.f33345a
            com.google.gson.t r11 = com.google.gson.w.f33346b
            com.google.gson.a r2 = com.google.gson.h.f33173a
            r4 = 0
            r5 = 1
            r6 = 0
            r7 = 1
            r8 = 1
            r12 = r9
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.i.<init>():void");
    }

    public static void a(double d7) {
        if (Double.isNaN(d7) || Double.isInfinite(d7)) {
            throw new IllegalArgumentException(d7 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r5, com.google.gson.reflect.TypeToken r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            java.io.StringReader r1 = new java.io.StringReader
            r1.<init>(r5)
            Qe.a r5 = new Qe.a
            r5.<init>(r1)
            java.lang.String r1 = "AssertionError (GSON 2.10.1): "
            r2 = 1
            r5.f12875b = r2
            r3 = 0
            r5.l()     // Catch: java.lang.Throwable -> L22 java.lang.AssertionError -> L24 java.io.IOException -> L26 java.lang.IllegalStateException -> L28 java.io.EOFException -> L4f
            com.google.gson.x r6 = r4.e(r6)     // Catch: java.lang.Throwable -> L22 java.lang.AssertionError -> L24 java.io.IOException -> L26 java.lang.IllegalStateException -> L28 java.io.EOFException -> L2a
            java.lang.Object r0 = r6.b(r5)     // Catch: java.lang.Throwable -> L22 java.lang.AssertionError -> L24 java.io.IOException -> L26 java.lang.IllegalStateException -> L28 java.io.EOFException -> L2a
        L1f:
            r5.f12875b = r3
            goto L53
        L22:
            r6 = move-exception
            goto L7d
        L24:
            r6 = move-exception
            goto L2d
        L26:
            r6 = move-exception
            goto L43
        L28:
            r6 = move-exception
            goto L49
        L2a:
            r6 = move-exception
            r2 = r3
            goto L50
        L2d:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L22
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L22
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L22
            java.lang.String r1 = r6.getMessage()     // Catch: java.lang.Throwable -> L22
            r2.append(r1)     // Catch: java.lang.Throwable -> L22
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L22
            r0.<init>(r1, r6)     // Catch: java.lang.Throwable -> L22
            throw r0     // Catch: java.lang.Throwable -> L22
        L43:
            com.google.gson.r r0 = new com.google.gson.r     // Catch: java.lang.Throwable -> L22
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L22
            throw r0     // Catch: java.lang.Throwable -> L22
        L49:
            com.google.gson.r r0 = new com.google.gson.r     // Catch: java.lang.Throwable -> L22
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L22
            throw r0     // Catch: java.lang.Throwable -> L22
        L4f:
            r6 = move-exception
        L50:
            if (r2 == 0) goto L77
            goto L1f
        L53:
            if (r0 == 0) goto L76
            int r5 = r5.l()     // Catch: java.io.IOException -> L66 Qe.c -> L68
            r6 = 10
            if (r5 != r6) goto L5e
            goto L76
        L5e:
            com.google.gson.r r5 = new com.google.gson.r     // Catch: java.io.IOException -> L66 Qe.c -> L68
            java.lang.String r6 = "JSON document was not fully consumed."
            r5.<init>(r6)     // Catch: java.io.IOException -> L66 Qe.c -> L68
            throw r5     // Catch: java.io.IOException -> L66 Qe.c -> L68
        L66:
            r5 = move-exception
            goto L6a
        L68:
            r5 = move-exception
            goto L70
        L6a:
            com.google.gson.m r6 = new com.google.gson.m
            r6.<init>(r5)
            throw r6
        L70:
            com.google.gson.r r6 = new com.google.gson.r
            r6.<init>(r5)
            throw r6
        L76:
            return r0
        L77:
            com.google.gson.r r0 = new com.google.gson.r     // Catch: java.lang.Throwable -> L22
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L22
            throw r0     // Catch: java.lang.Throwable -> L22
        L7d:
            r5.f12875b = r3
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.i.b(java.lang.String, com.google.gson.reflect.TypeToken):java.lang.Object");
    }

    public final Object c(String str, Class cls) {
        Object b7 = b(str, TypeToken.get(cls));
        if (cls == Integer.TYPE) {
            cls = Integer.class;
        } else if (cls == Float.TYPE) {
            cls = Float.class;
        } else if (cls == Byte.TYPE) {
            cls = Byte.class;
        } else if (cls == Double.TYPE) {
            cls = Double.class;
        } else if (cls == Long.TYPE) {
            cls = Long.class;
        } else if (cls == Character.TYPE) {
            cls = Character.class;
        } else if (cls == Boolean.TYPE) {
            cls = Boolean.class;
        } else if (cls == Short.TYPE) {
            cls = Short.class;
        } else if (cls == Void.TYPE) {
            cls = Void.class;
        }
        return cls.cast(b7);
    }

    public final Object d(String str, Type type) {
        return b(str, TypeToken.get(type));
    }

    public final x e(TypeToken typeToken) {
        boolean z5;
        Objects.requireNonNull(typeToken, "type must not be null");
        ConcurrentHashMap concurrentHashMap = this.f33176b;
        x xVar = (x) concurrentHashMap.get(typeToken);
        if (xVar != null) {
            return xVar;
        }
        ThreadLocal threadLocal = this.f33175a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z5 = true;
        } else {
            x xVar2 = (x) map.get(typeToken);
            if (xVar2 != null) {
                return xVar2;
            }
            z5 = false;
        }
        try {
            Gson$FutureTypeAdapter gson$FutureTypeAdapter = new Gson$FutureTypeAdapter();
            map.put(typeToken, gson$FutureTypeAdapter);
            Iterator it = this.f33179e.iterator();
            x xVar3 = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                xVar3 = ((y) it.next()).create(this, typeToken);
                if (xVar3 != null) {
                    if (gson$FutureTypeAdapter.f33171a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    gson$FutureTypeAdapter.f33171a = xVar3;
                    map.put(typeToken, xVar3);
                }
            }
            if (z5) {
                threadLocal.remove();
            }
            if (xVar3 != null) {
                if (z5) {
                    concurrentHashMap.putAll(map);
                }
                return xVar3;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + typeToken);
        } catch (Throwable th2) {
            if (z5) {
                threadLocal.remove();
            }
            throw th2;
        }
    }

    public final x f(y yVar, TypeToken typeToken) {
        List<y> list = this.f33179e;
        if (!list.contains(yVar)) {
            yVar = this.f33178d;
        }
        boolean z5 = false;
        for (y yVar2 : list) {
            if (z5) {
                x create = yVar2.create(this, typeToken);
                if (create != null) {
                    return create;
                }
            } else if (yVar2 == yVar) {
                z5 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + typeToken);
    }

    public final Qe.b g(Writer writer) {
        Qe.b bVar = new Qe.b(writer);
        if (this.f33182h) {
            bVar.f12893d = "  ";
            bVar.f12894e = ": ";
        }
        bVar.f12896g = this.f33181g;
        bVar.f12895f = false;
        bVar.f12898i = this.f33180f;
        return bVar;
    }

    public final String h(Object obj) {
        if (obj != null) {
            return i(obj, obj.getClass());
        }
        StringWriter stringWriter = new StringWriter();
        try {
            j(g(stringWriter));
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new m(e10);
        }
    }

    public final String i(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        try {
            k(obj, type, g(stringWriter));
            return stringWriter.toString();
        } catch (IOException e10) {
            throw new m(e10);
        }
    }

    public final void j(Qe.b bVar) {
        n nVar = n.f33342a;
        boolean z5 = bVar.f12895f;
        bVar.f12895f = true;
        boolean z6 = bVar.f12896g;
        bVar.f12896g = this.f33181g;
        boolean z10 = bVar.f12898i;
        bVar.f12898i = this.f33180f;
        try {
            try {
                com.google.gson.internal.bind.g.f33287z.c(bVar, nVar);
                bVar.f12895f = z5;
                bVar.f12896g = z6;
                bVar.f12898i = z10;
            } catch (IOException e10) {
                throw new m(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
            }
        } catch (Throwable th2) {
            bVar.f12895f = z5;
            bVar.f12896g = z6;
            bVar.f12898i = z10;
            throw th2;
        }
    }

    public final void k(Object obj, Type type, Qe.b bVar) {
        x e10 = e(TypeToken.get(type));
        boolean z5 = bVar.f12895f;
        bVar.f12895f = true;
        boolean z6 = bVar.f12896g;
        bVar.f12896g = this.f33181g;
        boolean z10 = bVar.f12898i;
        bVar.f12898i = this.f33180f;
        try {
            try {
                try {
                    e10.c(bVar, obj);
                } catch (IOException e11) {
                    throw new m(e11);
                }
            } catch (AssertionError e12) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e12.getMessage(), e12);
            }
        } finally {
            bVar.f12895f = z5;
            bVar.f12896g = z6;
            bVar.f12898i = z10;
        }
    }

    public final String toString() {
        return "{serializeNulls:" + this.f33180f + ",factories:" + this.f33179e + ",instanceCreators:" + this.f33177c + "}";
    }

    public i(Excluder excluder, a aVar, Map map, boolean z5, boolean z6, boolean z10, boolean z11, int i10, List list, s sVar, t tVar, List list2) {
        final x xVar;
        y d7;
        this.f33175a = new ThreadLocal();
        this.f33176b = new ConcurrentHashMap();
        Eh.c cVar = new Eh.c(map, z11, list2);
        this.f33177c = cVar;
        this.f33180f = z5;
        this.f33181g = z6;
        this.f33182h = z10;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.gson.internal.bind.g.f33263A);
        arrayList.add(ObjectTypeAdapter.d(sVar));
        arrayList.add(excluder);
        arrayList.addAll(list);
        arrayList.add(com.google.gson.internal.bind.g.f33278p);
        arrayList.add(com.google.gson.internal.bind.g.f33271g);
        arrayList.add(com.google.gson.internal.bind.g.f33268d);
        arrayList.add(com.google.gson.internal.bind.g.f33269e);
        arrayList.add(com.google.gson.internal.bind.g.f33270f);
        if (i10 == 1) {
            xVar = com.google.gson.internal.bind.g.f33275k;
        } else {
            xVar = new x() { // from class: com.google.gson.Gson$3
                @Override // com.google.gson.x
                public final Object b(Qe.a aVar2) {
                    if (aVar2.l() != 9) {
                        return Long.valueOf(aVar2.nextLong());
                    }
                    aVar2.i();
                    return null;
                }

                @Override // com.google.gson.x
                public final void c(Qe.b bVar, Object obj) {
                    Number number = (Number) obj;
                    if (number == null) {
                        bVar.e();
                    } else {
                        bVar.l(number.toString());
                    }
                }
            };
        }
        arrayList.add(com.google.gson.internal.bind.g.b(Long.TYPE, Long.class, xVar));
        arrayList.add(com.google.gson.internal.bind.g.b(Double.TYPE, Double.class, new Gson$1()));
        arrayList.add(com.google.gson.internal.bind.g.b(Float.TYPE, Float.class, new Gson$2()));
        if (tVar == w.f33346b) {
            d7 = NumberTypeAdapter.f33212b;
        } else {
            d7 = NumberTypeAdapter.d(tVar);
        }
        arrayList.add(d7);
        arrayList.add(com.google.gson.internal.bind.g.f33272h);
        arrayList.add(com.google.gson.internal.bind.g.f33273i);
        arrayList.add(com.google.gson.internal.bind.g.a(AtomicLong.class, new TypeAdapter$1(new x() { // from class: com.google.gson.Gson$4
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar2) {
                return new AtomicLong(((Number) x.this.b(aVar2)).longValue());
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                x.this.c(bVar, Long.valueOf(((AtomicLong) obj).get()));
            }
        })));
        arrayList.add(com.google.gson.internal.bind.g.a(AtomicLongArray.class, new TypeAdapter$1(new x() { // from class: com.google.gson.Gson$5
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar2) {
                ArrayList arrayList2 = new ArrayList();
                aVar2.N0();
                while (aVar2.hasNext()) {
                    arrayList2.add(Long.valueOf(((Number) x.this.b(aVar2)).longValue()));
                }
                aVar2.I0();
                int size = arrayList2.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i11 = 0; i11 < size; i11++) {
                    atomicLongArray.set(i11, ((Long) arrayList2.get(i11)).longValue());
                }
                return atomicLongArray;
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                bVar.N0();
                int length = atomicLongArray.length();
                for (int i11 = 0; i11 < length; i11++) {
                    x.this.c(bVar, Long.valueOf(atomicLongArray.get(i11)));
                }
                bVar.I0();
            }
        })));
        arrayList.add(com.google.gson.internal.bind.g.f33274j);
        arrayList.add(com.google.gson.internal.bind.g.f33276l);
        arrayList.add(com.google.gson.internal.bind.g.f33279q);
        arrayList.add(com.google.gson.internal.bind.g.f33280r);
        arrayList.add(com.google.gson.internal.bind.g.a(BigDecimal.class, com.google.gson.internal.bind.g.m));
        arrayList.add(com.google.gson.internal.bind.g.a(BigInteger.class, com.google.gson.internal.bind.g.n));
        arrayList.add(com.google.gson.internal.bind.g.a(com.google.gson.internal.f.class, com.google.gson.internal.bind.g.f33277o));
        arrayList.add(com.google.gson.internal.bind.g.f33281s);
        arrayList.add(com.google.gson.internal.bind.g.f33282t);
        arrayList.add(com.google.gson.internal.bind.g.f33283v);
        arrayList.add(com.google.gson.internal.bind.g.f33284w);
        arrayList.add(com.google.gson.internal.bind.g.f33286y);
        arrayList.add(com.google.gson.internal.bind.g.u);
        arrayList.add(com.google.gson.internal.bind.g.f33266b);
        arrayList.add(DateTypeAdapter.f33203b);
        arrayList.add(com.google.gson.internal.bind.g.f33285x);
        if (com.google.gson.internal.sql.b.f33321a) {
            arrayList.add(com.google.gson.internal.sql.b.f33325e);
            arrayList.add(com.google.gson.internal.sql.b.f33324d);
            arrayList.add(com.google.gson.internal.sql.b.f33326f);
        }
        arrayList.add(ArrayTypeAdapter.f33197c);
        arrayList.add(com.google.gson.internal.bind.g.f33265a);
        arrayList.add(new CollectionTypeAdapterFactory(cVar));
        arrayList.add(new MapTypeAdapterFactory(cVar));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(cVar);
        this.f33178d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(com.google.gson.internal.bind.g.f33264B);
        arrayList.add(new ReflectiveTypeAdapterFactory(cVar, aVar, excluder, jsonAdapterAnnotationTypeAdapterFactory, list2));
        this.f33179e = Collections.unmodifiableList(arrayList);
    }
}
