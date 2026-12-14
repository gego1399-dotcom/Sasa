package com.google.android.recaptcha.internal;

import android.app.Application;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.android.recaptcha.internal.s3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2538s3 extends B2 {

    /* renamed from: b, reason: collision with root package name */
    public final Application f32630b;

    /* renamed from: c, reason: collision with root package name */
    public final C2446i0 f32631c;

    /* renamed from: d, reason: collision with root package name */
    public Dc.c f32632d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f32633e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public List f32634f;

    /* renamed from: g, reason: collision with root package name */
    public dl.N f32635g;

    /* renamed from: h, reason: collision with root package name */
    public C2554u1 f32636h;

    /* renamed from: i, reason: collision with root package name */
    public final D0.a f32637i;

    /* renamed from: j, reason: collision with root package name */
    public final Qf.c f32638j;

    /* renamed from: k, reason: collision with root package name */
    public final C2574w3 f32639k;

    /* renamed from: l, reason: collision with root package name */
    public final E3 f32640l;

    public C2538s3(Application application, E3 e32, P p10, C2574w3 c2574w3, C2446i0 c2446i0, Qf.c cVar) {
        this.f32630b = application;
        this.f32640l = e32;
        this.f32639k = c2574w3;
        this.f32631c = c2446i0;
        this.f32638j = cVar;
        il.d dVar = e32.f31632b;
        C2446i0 c2446i02 = new C2446i0();
        D0.a aVar = new D0.a();
        aVar.f3051b = application;
        aVar.f3052c = dVar;
        aVar.f3053d = c2446i02;
        application.registerActivityLifecycleCallbacks(new C2546t2(c2446i02));
        this.f32637i = aVar;
    }

    public static final I1 f(String str, X1 x12) {
        G1 w6 = I1.w();
        w6.g(str);
        C1 w10 = D1.w();
        w10.b();
        ((D1) w10.f31925b).x(x12);
        w6.b();
        ((I1) w6.f31925b).C((D1) w10.e());
        return (I1) w6.e();
    }

    public static final void g(C2538s3 c2538s3, B1 b12) {
        try {
            Dc.c cVar = (Dc.c) c2538s3.f32631c.f32377a;
            c2538s3.f32632d = cVar;
            byte[] L10 = b12.w().L();
            ((C2502o2) cVar.f3498c).f32563c.f304b = C2471k7.e(L10);
            Dc.c cVar2 = c2538s3.f32632d;
            if (cVar2 == null) {
                cVar2 = null;
            }
            cVar2.j();
        } catch (Exception e10) {
            throw new C2592y3(C2583x3.f32727B0, C2583x3.f32770g0, e10.getMessage(), e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059 A[Catch: Exception -> 0x002e, TRY_LEAVE, TryCatch #0 {Exception -> 0x002e, blocks: (B:10:0x002a, B:11:0x004c, B:13:0x0059, B:26:0x003b), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(com.google.android.recaptcha.internal.C2538s3 r7, Cj.c r8) {
        /*
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32772h0
            com.google.android.recaptcha.internal.x3 r1 = com.google.android.recaptcha.internal.C2583x3.f32727B0
            boolean r2 = r8 instanceof com.google.android.recaptcha.internal.C2485m3
            if (r2 == 0) goto L17
            r2 = r8
            com.google.android.recaptcha.internal.m3 r2 = (com.google.android.recaptcha.internal.C2485m3) r2
            int r3 = r2.f32506l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f32506l = r3
            goto L1c
        L17:
            com.google.android.recaptcha.internal.m3 r2 = new com.google.android.recaptcha.internal.m3
            r2.<init>(r7, r8)
        L1c:
            java.lang.Object r8 = r2.f32504j
            java.lang.Object r3 = Bj.h.getCOROUTINE_SUSPENDED()
            int r4 = r2.f32506l
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L38
            if (r4 != r6) goto L30
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Exception -> L2e
            goto L4c
        L2e:
            r7 = move-exception
            goto L6f
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            kotlin.ResultKt.a(r8)
            java.util.Optional r8 = java.util.Optional.empty()     // Catch: java.lang.Exception -> L2e
            dl.N r7 = r7.k(r5, r8)     // Catch: java.lang.Exception -> L2e
            r2.f32506l = r6     // Catch: java.lang.Exception -> L2e
            java.lang.Object r8 = r7.g(r2)     // Catch: java.lang.Exception -> L2e
            if (r8 != r3) goto L4c
            return r3
        L4c:
            kotlin.Result r8 = (kotlin.Result) r8     // Catch: java.lang.Exception -> L2e
            java.lang.Object r7 = r8.getValue()     // Catch: java.lang.Exception -> L2e
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Exception -> L2e
            boolean r8 = r7 instanceof java.util.List     // Catch: java.lang.Exception -> L2e
            if (r8 == 0) goto L5c
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Exception -> L2e
            goto L5d
        L5c:
            r7 = r5
        L5d:
            if (r7 == 0) goto L67
            int r8 = r7.size()
            r2 = 2
            if (r8 < r2) goto L67
            return r7
        L67:
            com.google.android.recaptcha.internal.y3 r7 = new com.google.android.recaptcha.internal.y3
            r8 = 12
            r7.<init>(r1, r0, r5, r8)
            throw r7
        L6f:
            com.google.android.recaptcha.internal.y3 r8 = new com.google.android.recaptcha.internal.y3
            java.lang.String r2 = r7.getMessage()
            r8.<init>(r1, r0, r2, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2538s3.h(com.google.android.recaptcha.internal.s3, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(C2538s3 c2538s3, C2566v4 c2566v4) {
        Boolean bool;
        int collectionSizeOrDefault;
        Object obj;
        HashMap hashMap = c2538s3.f32633e;
        Application application = c2538s3.f32630b;
        hashMap.put(120, application);
        hashMap.put(416, "18.9.1");
        hashMap.put(518, c2566v4.f32698d);
        hashMap.put(620, C2446i0.l());
        hashMap.put(722, c2566v4.f32697c);
        Qf.c cVar = c2538s3.f32638j;
        hashMap.put(824, Integer.valueOf(cVar.d() - 2));
        hashMap.put(926, application.getPackageName());
        char c2 = 0;
        hashMap.put(1028, Boolean.valueOf(cVar.d() == 3));
        hashMap.put(1130, Boolean.valueOf(cVar.b()));
        hashMap.put(1232, cVar.c());
        hashMap.put(2044, C2458j3.class.getMethod("zzb", new Object[0].getClass()));
        D0.a aVar = c2538s3.f32637i;
        C2458j3 c2458j3 = new C2458j3(aVar, 1);
        C2458j3 c2458j32 = new C2458j3(aVar, 2);
        C2458j3 c2458j33 = new C2458j3(aVar, 0);
        for (C2458j3 c2458j34 : CollectionsKt.listOf(c2458j3, c2458j32, c2458j33)) {
            Object[] objArr = {new C2467k3()};
            c2458j34.getClass();
            if (!(objArr[c2] instanceof C2467k3)) {
                Object[] copyOf = Arrays.copyOf(objArr, 1);
                switch (c2458j34.f32433a) {
                    case 0:
                        Object obj2 = copyOf[0];
                        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        List Y10 = ArraysKt.Y(copyOf, androidx.room.I.U1(1, copyOf.length));
                        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(Y10, 10);
                        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                        for (Object obj3 : Y10) {
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            arrayList.add((String) obj3);
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        B.W0 w02 = (B.W0) c2458j34.f32434b.f3054e;
                        Cursor rawQuery = w02 != null ? ((Zd.e) w02.f1085c).getReadableDatabase().rawQuery(str, strArr) : null;
                        if (rawQuery == null) {
                            bool = null;
                            break;
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            while (rawQuery.moveToNext()) {
                                ArrayList arrayList3 = new ArrayList();
                                int columnCount = rawQuery.getColumnCount();
                                for (int i10 = 0; i10 < columnCount; i10++) {
                                    int type = rawQuery.getType(i10);
                                    if (type != 0) {
                                        if (type == 1) {
                                            obj = Integer.valueOf(rawQuery.getInt(i10));
                                        } else if (type == 2) {
                                            obj = Float.valueOf(rawQuery.getFloat(i10));
                                        } else if (type == 3) {
                                            obj = rawQuery.getString(i10);
                                        } else if (type == 4) {
                                            obj = rawQuery.getBlob(i10);
                                        }
                                        arrayList3.add(obj);
                                    }
                                    obj = null;
                                    arrayList3.add(obj);
                                }
                                arrayList2.add(arrayList3);
                            }
                            rawQuery.close();
                            bool = arrayList2;
                            break;
                        }
                    case 1:
                        Object obj4 = copyOf[0];
                        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Int");
                        int intValue = ((Integer) obj4).intValue();
                        Object obj5 = copyOf[1];
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Int");
                        long intValue2 = ((Integer) obj5).intValue();
                        D0.a aVar2 = c2458j34.f32434b;
                        if (!aVar2.f3050a) {
                            if (((B.W0) aVar2.f3054e) == null) {
                                aVar2.f3054e = new B.W0(((Application) aVar2.f3051b).getApplicationContext(), intValue, intValue2);
                            }
                            aVar2.f3050a = true;
                            ((C2446i0) aVar2.f3053d).f32377a = new C2573w2(aVar2);
                        }
                        bool = null;
                        break;
                    default:
                        D0.a aVar3 = c2458j34.f32434b;
                        bool = null;
                        if (aVar3.f3050a) {
                            ((C2446i0) aVar3.f3053d).f32377a = null;
                            aVar3.f3050a = false;
                            B.W0 w03 = (B.W0) aVar3.f3054e;
                            if (w03 != null) {
                                ((Zd.e) w03.f1085c).getWritableDatabase().delete("tbl64158", null, null);
                                break;
                            }
                        }
                        break;
                }
            } else {
                bool = Boolean.TRUE;
            }
            if (!(bool instanceof Boolean) || !bool.booleanValue()) {
                throw new C2592y3(C2583x3.f32727B0, C2583x3.f32805z0, (String) null, 12);
            }
            c2 = 0;
        }
        hashMap.put(3335, c2458j3);
        hashMap.put(3576, c2458j32);
        hashMap.put(3809, c2458j33);
    }

    public static final void j(C2538s3 c2538s3, C2584x4 c2584x4) {
        ArrayList arrayList;
        Object obj;
        Object obj2;
        int collectionSizeOrDefault;
        Object obj3 = c2538s3.f32633e.get(314);
        List list = obj3 instanceof List ? (List) obj3 : null;
        if (list != null) {
            List list2 = list;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(S1.z((byte[]) it.next()));
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj4 : arrayList) {
                Long valueOf = Long.valueOf(((S1) obj4).w());
                Object obj5 = linkedHashMap.get(valueOf);
                if (obj5 == null) {
                    obj5 = new ArrayList();
                    linkedHashMap.put(valueOf, obj5);
                }
                ((List) obj5).add(obj4);
            }
            for (List list3 : linkedHashMap.values()) {
                Iterator it2 = list3.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = it2.next();
                        if (((S1) obj).A() == 3) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                S1 s12 = (S1) obj;
                Iterator it3 = list3.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        obj2 = it3.next();
                        if (((S1) obj2).A() == 4) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                S1 s13 = (S1) obj2;
                if (s12 != null && s13 != null) {
                    int B10 = s12.B() - 2;
                    int i10 = B10 != 1 ? B10 != 2 ? 2 : 46 : 47;
                    C2375a1 A9 = C2384b1.A();
                    long y6 = s13.y() - s12.y();
                    A9.b();
                    ((C2384b1) A9.f31925b).M(i10);
                    String str = C2477l4.f32486d;
                    A9.b();
                    ((C2384b1) A9.f31925b).C(str);
                    String str2 = c2584x4.f32810d;
                    C2566v4 c2566v4 = c2584x4.f32809c;
                    A9.b();
                    ((C2384b1) A9.f31925b).E(str2);
                    String str3 = c2566v4.f32698d;
                    A9.b();
                    ((C2384b1) A9.f31925b).D(str3);
                    int i11 = c2566v4.f32699e;
                    A9.b();
                    ((C2384b1) A9.f31925b).N(i11);
                    int x10 = s12.x();
                    A9.b();
                    ((C2384b1) A9.f31925b).K(x10);
                    int C9 = s13.C() - 2;
                    int i12 = C9 != 1 ? C9 != 2 ? 2 : 4 : 3;
                    A9.b();
                    ((C2384b1) A9.f31925b).x(i12);
                    long y10 = s12.y();
                    B0 b7 = M0.b((int) (y10 % 1000000000), y10 / 1000000000);
                    A9.b();
                    ((C2384b1) A9.f31925b).I(b7);
                    L b8 = L0.b((int) (y6 % 1000000000), y6 / 1000000000);
                    A9.b();
                    ((C2384b1) A9.f31925b).F(b8);
                    c2584x4.b(A9, null);
                }
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.B2
    public final C2557u4 a(C2554u1 c2554u1) {
        return new C2557u4(new C2503o3(this, c2554u1, null));
    }

    @Override // com.google.android.recaptcha.internal.B2
    public final C2557u4 b(String str, C2501o1 c2501o1) {
        return new C2557u4(new C2494n3(this, str, null));
    }

    @Override // com.google.android.recaptcha.internal.B2
    public final Object c(String str) {
        W1 z5 = X1.z();
        z5.b();
        ((X1) z5.f31925b).A(str);
        return f(str, (X1) z5.e());
    }

    @Override // com.google.android.recaptcha.internal.B2
    public final int d() {
        return 43;
    }

    @Override // com.google.android.recaptcha.internal.B2
    public final int e() {
        return 44;
    }

    public final dl.N k(Long l10, Optional optional) {
        return dl.J.e(this.f32640l.f31634d, null, new C2512p3(l10, this, optional, null), 3);
    }
}
