package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.fingerprintjs.android.fpjs_pro_internal.B1;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.component2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class C10192 {

    /* renamed from: a, reason: collision with root package name */
    public static int f27005a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f27006b = 1;

    /* renamed from: c, reason: collision with root package name */
    public static int f27007c;

    /* renamed from: d, reason: collision with root package name */
    public static int f27008d;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/B1;", "p0", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro_internal/B1;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<B1, Object> {

        /* renamed from: c, reason: collision with root package name */
        public static final a f27009c = new a(1);

        /* renamed from: d, reason: collision with root package name */
        public static int f27010d = 0;

        /* renamed from: e, reason: collision with root package name */
        public static int f27011e = 1;

        public a() {
            super(1);
        }

        public final Object a(B1 b12) {
            int collectionSizeOrDefault;
            int collectionSizeOrDefault2;
            int collectionSizeOrDefault3;
            int pivotYN16904 = C1969l0.setPivotYN16904();
            int pivotYN169042 = C1969l0.setPivotYN16904();
            List list = (List) B1.a(new Object[]{b12}, C1969l0.setPivotYN16904(), pivotYN16904, -537911860, 537911860, C1969l0.setPivotYN16904(), pivotYN169042);
            int pivotYN169043 = C1969l0.setPivotYN16904();
            int pivotYN169044 = C1969l0.setPivotYN16904();
            int size = ((List) B1.a(new Object[]{b12}, C1969l0.setPivotYN16904(), pivotYN169043, 1257476661, -1257476659, C1969l0.setPivotYN16904(), pivotYN169044)).size();
            int pivotYN169045 = C1969l0.setPivotYN16904();
            int pivotYN169046 = C1969l0.setPivotYN16904();
            ArrayList M8 = CollectionsKt.M((List) B1.a(new Object[]{b12}, C1969l0.setPivotYN16904(), pivotYN169045, 1257476661, -1257476659, C1969l0.setPivotYN16904(), pivotYN169046));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = M8.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Pair pair = (Pair) next;
                Object obj = linkedHashMap.get(pair);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(pair, obj);
                    int i10 = f27010d;
                    f27011e = ((i10 & 3) + (i10 | 3)) % 128;
                }
                ((List) obj).add(next);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int i11 = f27010d;
            f27011e = ((i11 & 69) + (i11 | 69)) % 128;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int i12 = f27010d;
                f27011e = ((i12 ^ 75) + ((i12 & 75) << 1)) % 128;
                if (((List) entry.getValue()).size() == size) {
                    int i13 = f27011e;
                    int i14 = ((i13 | 77) << 1) - (i13 ^ 77);
                    f27010d = i14 % 128;
                    if (i14 % 2 != 0) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                        throw null;
                    }
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                    int i15 = f27011e;
                    f27010d = (((i15 | 33) << 1) - (i15 ^ 33)) % 128;
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap2.size());
            Iterator it2 = linkedHashMap2.entrySet().iterator();
            while (it2.hasNext()) {
                int i16 = f27011e;
                f27010d = ((i16 & 93) + (i16 | 93)) % 128;
                arrayList.add((Pair) ((Map.Entry) it2.next()).getKey());
            }
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
            Iterator it3 = arrayList.iterator();
            int i17 = f27010d;
            f27011e = ((i17 ^ 33) + ((i17 & 33) << 1)) % 128;
            while (it3.hasNext()) {
                arrayList2.add((String) ((Pair) it3.next()).getFirst());
            }
            Set K02 = CollectionsKt.K0(arrayList2);
            int pivotYN169047 = C1969l0.setPivotYN16904();
            int pivotYN169048 = C1969l0.setPivotYN16904();
            List<List> list2 = (List) B1.a(new Object[]{b12}, C1969l0.setPivotYN16904(), pivotYN169047, 1257476661, -1257476659, C1969l0.setPivotYN16904(), pivotYN169048);
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
            for (List list3 : list2) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list3) {
                    f27011e = (f27010d + 63) % 128;
                    if (!K02.contains(((Pair) obj2).getFirst())) {
                        int i18 = f27011e;
                        int i19 = (i18 ^ 109) + ((i18 & 109) << 1);
                        int i20 = i19 % 128;
                        f27010d = i20;
                        if (i19 % 2 != 0) {
                            continue;
                        } else {
                            int i21 = (i20 & 115) + (i20 | 115);
                            f27011e = i21 % 128;
                            if (i21 % 2 == 0) {
                                arrayList4.add(obj2);
                                throw null;
                            }
                            arrayList4.add(obj2);
                        }
                    }
                }
                arrayList3.add(arrayList4);
                f27010d = (f27011e + 75) % 128;
            }
            Pair pair2 = new Pair(P28427.C1818n6.f27651e.vD14832N6715(), kotlin.collections.y.x(list));
            Pair pair3 = new Pair(P28427.C1710a2.f27543e.vD14832N6715(), kotlin.collections.y.x(arrayList));
            String vD14832N6715 = P28427.A5.f27340e.vD14832N6715();
            collectionSizeOrDefault3 = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10);
            ArrayList arrayList5 = new ArrayList(collectionSizeOrDefault3);
            Iterator it4 = arrayList3.iterator();
            int i22 = f27011e;
            int i23 = i22 & 75;
            int i24 = i22 | 75;
            while (true) {
                f27010d = (i23 + i24) % 128;
                if (!it4.hasNext()) {
                    return kotlin.collections.y.q(pair2, pair3, new Pair(vD14832N6715, arrayList5));
                }
                int i25 = f27010d;
                f27011e = ((i25 ^ 47) + ((i25 & 47) << 1)) % 128;
                arrayList5.add(kotlin.collections.y.x((List) it4.next()));
                int i26 = f27011e;
                i23 = i26 & 91;
                i24 = i26 | 91;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Object invoke(B1 b12) {
            int i10 = f27011e + 19;
            f27010d = i10 % 128;
            int i11 = i10 % 2;
            Object a2 = a(b12);
            if (i11 != 0) {
                int i12 = 7 / 0;
            }
            return a2;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, Boolean> {

        /* renamed from: c, reason: collision with root package name */
        public static final b f27012c = new b(1);

        /* renamed from: d, reason: collision with root package name */
        public static int f27013d = 0;

        /* renamed from: e, reason: collision with root package name */
        public static int f27014e = 1;

        public b() {
            super(1);
        }

        public final Boolean a(String str) {
            int i10 = f27013d;
            f27014e = ((i10 & 49) + (i10 | 49)) % 128;
            boolean z5 = true;
            if (str.length() == 0) {
                int i11 = f27013d;
                int i12 = ((i11 ^ 27) + ((i11 & 27) << 1)) % 128;
                f27014e = i12;
                f27013d = (((i12 | 63) << 1) - (i12 ^ 63)) % 128;
            } else {
                int i13 = f27013d;
                f27014e = (((i13 | 41) << 1) - (i13 ^ 41)) % 128;
                z5 = false;
            }
            return Boolean.valueOf(z5);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(String str) {
            int i10 = f27014e;
            int i11 = (i10 ^ 21) + ((i10 & 21) << 1);
            f27013d = i11 % 128;
            String str2 = str;
            if (i11 % 2 == 0) {
                return a(str2);
            }
            a(str2);
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, Boolean> {

        /* renamed from: c, reason: collision with root package name */
        public static final c f27015c = new c(1);

        /* renamed from: d, reason: collision with root package name */
        public static int f27016d = 0;

        /* renamed from: e, reason: collision with root package name */
        public static int f27017e = 1;

        public c() {
            super(1);
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x0022, code lost:
        
            if ((r4 % 2) != 0) goto L8;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean a(java.lang.String r4) {
            /*
                r3 = this;
                int r0 = com.fingerprintjs.android.fpjs_pro_internal.C10192.c.f27017e
                r1 = r0 | 73
                r2 = 1
                int r1 = r1 << r2
                r0 = r0 ^ 73
                int r1 = r1 - r0
                int r0 = r1 % 128
                com.fingerprintjs.android.fpjs_pro_internal.C10192.c.f27016d = r0
                int r1 = r1 % 2
                if (r1 != 0) goto L34
                int r4 = r4.length()
                r0 = 0
                if (r4 != 0) goto L26
                int r4 = com.fingerprintjs.android.fpjs_pro_internal.C10192.c.f27017e
                int r4 = r4 + 25
                int r1 = r4 % 128
                com.fingerprintjs.android.fpjs_pro_internal.C10192.c.f27016d = r1
                int r4 = r4 % 2
                if (r4 == 0) goto L2f
            L24:
                r2 = r0
                goto L2f
            L26:
                int r4 = com.fingerprintjs.android.fpjs_pro_internal.C10192.c.f27017e
                int r4 = r4 + 107
                int r4 = r4 % 128
                com.fingerprintjs.android.fpjs_pro_internal.C10192.c.f27016d = r4
                goto L24
            L2f:
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r2)
                return r4
            L34:
                r4.length()
                r4 = 0
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C10192.c.a(java.lang.String):java.lang.Boolean");
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(String str) {
            f27016d = (f27017e + 31) % 128;
            Boolean a2 = a(str);
            int i10 = f27016d;
            int i11 = (i10 ^ 121) + ((i10 & 121) << 1);
            f27017e = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 54 / 0;
            }
            return a2;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, Boolean> {

        /* renamed from: c, reason: collision with root package name */
        public static final d f27018c = new d(1);

        static {
            if (((11 << 1) - 11) % 2 == 0) {
                int i10 = 90 / 0;
            }
        }

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(String str) {
            return Boolean.valueOf(str.length() == 0);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "a", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<String, Boolean> {

        /* renamed from: c, reason: collision with root package name */
        public static final e f27019c = new e(1);

        /* renamed from: d, reason: collision with root package name */
        public static int f27020d = 0;

        /* renamed from: e, reason: collision with root package name */
        public static int f27021e = 1;

        static {
            if (AbstractC1704b.d(1, -6, 1, 2) != 0) {
                throw null;
            }
        }

        public e() {
            super(1);
        }

        public final Boolean a(String str) {
            f27021e = (f27020d + 75) % 128;
            boolean z5 = false;
            if (str.length() == 0) {
                int i10 = f27021e;
                int i11 = (i10 ^ 91) + ((i10 & 91) << 1);
                f27020d = i11 % 128;
                if (i11 % 2 == 0) {
                    z5 = true;
                }
            }
            Boolean valueOf = Boolean.valueOf(z5);
            int i12 = f27021e + 83;
            f27020d = i12 % 128;
            if (i12 % 2 == 0) {
                return valueOf;
            }
            throw null;
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(String str) {
            f27020d = (f27021e + 9) % 128;
            Boolean a2 = a(str);
            f27021e = (f27020d + 101) % 128;
            return a2;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/x2;", "p0", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro_internal/x2;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<C2020x2, Object> {

        /* renamed from: c, reason: collision with root package name */
        public static final f f27022c = new f(1);

        static {
            if (AbstractC1704b.d(0, -72, 1, 2) == 0) {
                throw null;
            }
        }

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C2020x2 c2020x2) {
            String vD14832N6715 = P28427.C1742e2.f27575e.vD14832N6715();
            c2020x2.getClass();
            int i10 = (C2020x2.f28529c + 15) % 128;
            String str = c2020x2.f28532a;
            int i11 = i10 + 27;
            C2020x2.f28529c = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 20 / 0;
            }
            Pair pair = new Pair(vD14832N6715, str);
            String vD14832N67152 = P28427.I5.f27404e.vD14832N6715();
            String str2 = c2020x2.f28533b;
            int i13 = C2020x2.f28529c;
            if ((((i13 | 31) << 1) - (i13 ^ 31)) % 2 == 0) {
                int i14 = 7 / 0;
            }
            return kotlin.collections.y.q(pair, new Pair(vD14832N67152, str2));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/q3;", "p0", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro_internal/q3;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<q3, Object> {

        /* renamed from: c, reason: collision with root package name */
        public static final g f27023c = new g(1);

        /* renamed from: d, reason: collision with root package name */
        public static int f27024d = 0;

        /* renamed from: e, reason: collision with root package name */
        public static int f27025e = 1;

        public g() {
            super(1);
        }

        public final Object a(q3 q3Var) {
            f27025e = (f27024d + 13) % 128;
            Map q5 = kotlin.collections.y.q(new Pair(P28427.N1.f27440e.vD14832N6715(), q3.a(new Object[]{q3Var}, 1766305295, A3.b(), A3.b(), -1766305293, A3.b(), A3.b())), new Pair(P28427.C1881v5.f27714e.vD14832N6715(), q3.a(new Object[]{q3Var}, 690216439, A3.b(), A3.b(), -690216439, A3.b(), A3.b())), new Pair(P28427.V1.f27504e.vD14832N6715(), q3.a(new Object[]{q3Var}, -210241994, A3.b(), A3.b(), 210241995, A3.b(), A3.b())));
            int i10 = f27025e + 79;
            f27024d = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 85 / 0;
            }
            return q5;
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Object invoke(q3 q3Var) {
            f27025e = (f27024d + 51) % 128;
            Object a2 = a(q3Var);
            f27024d = (f27025e + 79) % 128;
            return a2;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/c;", "p0", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro_internal/c;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<C1923c, Object> {

        /* renamed from: c, reason: collision with root package name */
        public static final h f27026c = new h(1);

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C1923c c1923c) {
            String vD14832N6715 = P28427.I5.f27404e.vD14832N6715();
            c1923c.getClass();
            int i10 = C1923c.f27967c;
            int i11 = (((i10 | 45) << 1) - (i10 ^ 45)) % 128;
            C1923c.f27968d = i11;
            String str = c1923c.f27970b;
            C1923c.f27967c = (((i11 | 125) << 1) - (i11 ^ 125)) % 128;
            Pair pair = new Pair(vD14832N6715, str);
            String vD14832N67152 = P28427.N1.f27440e.vD14832N6715();
            int i12 = C1923c.f27967c;
            int i13 = ((i12 & 75) + (i12 | 75)) % 128;
            C1923c.f27968d = i13;
            String str2 = c1923c.f27969a;
            C1923c.f27967c = ((i13 ^ 61) + ((i13 & 61) << 1)) % 128;
            return kotlin.collections.y.q(pair, new Pair(vD14832N67152, str2));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/B1;", "p0", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro_internal/B1;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<B1, Boolean> {

        /* renamed from: c, reason: collision with root package name */
        public static final i f27027c = new i(1);

        static {
            if ((1 + 53) % 2 != 0) {
                int i10 = 13 / 0;
            }
        }

        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(B1 b12) {
            B1.Companion companion = B1.INSTANCE;
            return Boolean.valueOf(Intrinsics.areEqual(b12, B1.Companion.a()));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "a", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<Long, Boolean> {

        /* renamed from: c, reason: collision with root package name */
        public static final j f27028c = new j(1);

        /* renamed from: d, reason: collision with root package name */
        public static int f27029d;

        public j() {
            super(1);
        }

        public final Boolean a(long j10) {
            boolean z5;
            int i10 = f27029d;
            int i11 = ((i10 & 107) + (i10 | 107)) % 128;
            if (j10 == 0) {
                f27029d = (i11 + 77) % 128;
                z5 = true;
            } else {
                z5 = false;
            }
            return Boolean.valueOf(z5);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Boolean invoke(Long l10) {
            int i10 = f27029d;
            Long l11 = l10;
            if (((i10 & 43) + (i10 | 43)) % 2 != 0) {
                return a(l11.longValue());
            }
            int i11 = 33 / 0;
            return a(l11.longValue());
        }
    }

    public static /* synthetic */ Object D8871(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int collectionSizeOrDefault;
        int i16 = ~i10;
        int i17 = ~(i16 | i13);
        int i18 = ((-1716058528) * i17) + ((-923239215) * i10) + ((-1349843359) * i13) + 1460535296;
        int i19 = ~i13;
        int i20 = ~((~i15) | i19);
        int i21 = ~(i19 | i10);
        int i22 = i20 | i21;
        int i23 = (~(i15 | i16)) | i21 | i17;
        int i24 = 366215168 * i14;
        int i25 = 1604583424 * i11;
        int i26 = (216268800 * i12) + i25 + i24 + ((-1289454384) * i23) + (i22 * (-1289454384)) + i18;
        int j10 = Re.j.j(i12, 1787681333, ((-168536539) * i11) + i13 + i10 + i14);
        int i27 = i17 * (-864);
        int i28 = i22 * 432;
        int i29 = i23 * 432;
        int i30 = i14 * (-925913209);
        int i31 = i11 * 1252505731;
        int i32 = i12 * 30625011;
        switch (Re.j.k(j10, -2030960640, i32 + i31 + i30 + i29 + i28 + i27 + (i10 * (-925912777)) + (i13 * (-925914073)) + 175428941, 899809280, (1778253824 * j10) + i26)) {
            case 1:
                C2013w c2013w = (C2013w) objArr[0];
                int i33 = f27006b;
                f27005a = (((i33 | 67) << 1) - (i33 ^ 67)) % 128;
                Object[] objArr2 = {c2013w, P28427.C1847r3.f27680e.vD14832N6715(), C1953i.f28210c};
                int component5 = copy$D8871.component5();
                gF31878 gf31878 = (gF31878) D8871(objArr2, -256719664, copy$D8871.component5(), copy$D8871.component5(), 256719671, copy$D8871.component5(), component5);
                int i34 = f27005a;
                int i35 = (i34 & 21) + (i34 | 21);
                f27006b = i35 % 128;
                if (i35 % 2 != 0) {
                    return gf31878;
                }
                throw null;
            case 2:
                C2001t c2001t = (C2001t) objArr[0];
                int i36 = f27006b;
                int i37 = (i36 ^ 1) + ((i36 & 1) << 1);
                f27005a = i37 % 128;
                int i38 = i37 % 2;
                String vD14832N6715 = P28427.C1869u1.f27702e.vD14832N6715();
                if (i38 == 0) {
                    Object[] objArr3 = {c2001t, vD14832N6715, C1943g.f28081c};
                    int component52 = copy$D8871.component5();
                    return (gF31878) D8871(objArr3, -256719664, copy$D8871.component5(), copy$D8871.component5(), 256719671, copy$D8871.component5(), component52);
                }
                Object[] objArr4 = {c2001t, vD14832N6715, C1943g.f28081c};
                int component53 = copy$D8871.component5();
                throw null;
            case 3:
                C1986p c1986p = (C1986p) objArr[0];
                int i39 = f27006b;
                f27005a = (((i39 | 39) << 1) - (i39 ^ 39)) % 128;
                Object[] objArr5 = {c1986p, P28427.C1795l.f27628e.vD14832N6715(), C1928d.f28014c};
                int component54 = copy$D8871.component5();
                gF31878 gf318782 = (gF31878) D8871(objArr5, -256719664, copy$D8871.component5(), copy$D8871.component5(), 256719671, copy$D8871.component5(), component54);
                int i40 = f27005a + 79;
                f27006b = i40 % 128;
                if (i40 % 2 != 0) {
                    return gf318782;
                }
                throw null;
            case 4:
                F3 f32 = (F3) objArr[0];
                String str = (String) objArr[1];
                Function1 function1 = (Function1) objArr[2];
                int i41 = f27006b;
                int i42 = ((i41 | 11) << 1) - (i41 ^ 11);
                f27005a = i42 % 128;
                if (i42 % 2 == 0) {
                    Object[] objArr6 = {f32, str, C1948h.f28182c, function1};
                    int component55 = copy$D8871.component5();
                    return (gF31878) D8871(objArr6, -435058294, copy$D8871.component5(), copy$D8871.component5(), 435058294, copy$D8871.component5(), component55);
                }
                Object[] objArr7 = {f32, str, C1948h.f28182c, function1};
                int component56 = copy$D8871.component5();
                throw null;
            case 5:
                aa aaVar = (aa) objArr[0];
                int i43 = f27006b + 113;
                f27005a = i43 % 128;
                if (i43 % 2 == 0) {
                    Object[] objArr8 = {aaVar, P28427.C1775i3.f27608e.vD14832N6715(), C1958j.f28224c};
                    int component57 = copy$D8871.component5();
                    return (gF31878) D8871(objArr8, -256719664, copy$D8871.component5(), copy$D8871.component5(), 256719671, copy$D8871.component5(), component57);
                }
                Object[] objArr9 = {aaVar, P28427.C1775i3.f27608e.vD14832N6715(), C1958j.f28224c};
                int component58 = copy$D8871.component5();
                throw null;
            case 6:
                F3 f33 = (F3) objArr[0];
                String str2 = (String) objArr[1];
                Function1 function12 = (Function1) objArr[2];
                Function1 function13 = (Function1) objArr[3];
                int i44 = f27005a + 87;
                f27006b = i44 % 128;
                if (i44 % 2 == 0) {
                    throw null;
                }
                if (f33 == null || ((Boolean) function12.invoke(f33.a())).booleanValue()) {
                    U1 u12 = new U1(str2, null, component2.b.a.f27999f);
                    int i45 = f27006b + 13;
                    f27005a = i45 % 128;
                    if (i45 % 2 != 0) {
                        int i46 = 81 / 0;
                    }
                    return u12;
                }
                V1 v12 = new V1(function13.invoke(f33.a()), str2);
                int i47 = f27006b + 81;
                f27005a = i47 % 128;
                if (i47 % 2 != 0) {
                    int i48 = 37 / 0;
                }
                return v12;
            case 7:
                F3 f34 = (F3) objArr[0];
                String str3 = (String) objArr[1];
                Function1 function14 = (Function1) objArr[2];
                f27005a = (f27006b + 71) % 128;
                Object[] objArr10 = {f34, str3, function14, C1938f.f28050c};
                int component59 = copy$D8871.component5();
                gF31878 gf318783 = (gF31878) D8871(objArr10, 838869078, copy$D8871.component5(), copy$D8871.component5(), -838869072, copy$D8871.component5(), component59);
                f27005a = (f27006b + 85) % 128;
                return gf318783;
            default:
                F3 f35 = (F3) objArr[0];
                String str4 = (String) objArr[1];
                Function1 function15 = (Function1) objArr[2];
                Function1 function16 = (Function1) objArr[3];
                int i49 = f27005a;
                int i50 = ((i49 | 107) << 1) - (i49 ^ 107);
                int i51 = i50 % 128;
                f27006b = i51;
                if (i50 % 2 == 0) {
                    throw null;
                }
                if (f35 != null) {
                    int i52 = (i51 & 65) + (i51 | 65);
                    f27005a = i52 % 128;
                    if (i52 % 2 != 0) {
                        ((Boolean) function15.invoke(f35.a())).getClass();
                        throw null;
                    }
                    if (!((Boolean) function15.invoke(f35.a())).booleanValue()) {
                        Iterable iterable = (Iterable) f35.a();
                        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
                        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                        Iterator it = iterable.iterator();
                        f27006b = (f27005a + 95) % 128;
                        while (it.hasNext()) {
                            arrayList.add(function16.invoke(it.next()));
                            int i53 = f27005a;
                            f27006b = ((i53 & 41) + (i53 | 41)) % 128;
                        }
                        V1 v13 = new V1(arrayList, str4);
                        int i54 = f27005a;
                        int i55 = (i54 ^ 1) + ((i54 & 1) << 1);
                        f27006b = i55 % 128;
                        if (i55 % 2 == 0) {
                            int i56 = 41 / 0;
                        }
                        return v13;
                    }
                }
                U1 u13 = new U1(str4, null, component2.b.a.f27999f);
                f27005a = (f27006b + 39) % 128;
                return u13;
        }
    }

    public static int a() {
        int i10 = f27007c;
        int i11 = i10 % 5432523;
        f27007c = i10 + 1;
        if (i11 != 0) {
            return f27008d;
        }
        int b7 = AbstractC1704b.b();
        f27008d = b7;
        return b7;
    }

    public static final gF31878<Object> component5(C1997s c1997s) {
        int i10 = f27005a;
        int i11 = ((i10 | 59) << 1) - (i10 ^ 59);
        f27006b = i11 % 128;
        if (i11 % 2 == 0) {
            Object[] objArr = {c1997s, P28427.C1813n1.f27646e.vD14832N6715(), c.f27015c};
            int component5 = copy$D8871.component5();
            throw null;
        }
        Object[] objArr2 = {c1997s, P28427.C1813n1.f27646e.vD14832N6715(), c.f27015c};
        int component52 = copy$D8871.component5();
        gF31878<Object> gf31878 = (gF31878) D8871(objArr2, -256719664, copy$D8871.component5(), copy$D8871.component5(), 256719671, copy$D8871.component5(), component52);
        int i12 = f27005a;
        int i13 = (i12 ^ 77) + ((i12 & 77) << 1);
        f27006b = i13 % 128;
        if (i13 % 2 != 0) {
            return gf31878;
        }
        throw null;
    }

    public static final gF31878<List<Object>> component9(r rVar) {
        int i10 = f27005a;
        f27006b = (((i10 | 81) << 1) - (i10 ^ 81)) % 128;
        Object[] objArr = {rVar, P28427.C1893x1.f27726e.vD14832N6715(), g.f27023c};
        int component5 = copy$D8871.component5();
        gF31878<List<Object>> gf31878 = (gF31878) D8871(objArr, 472988318, copy$D8871.component5(), copy$D8871.component5(), -472988314, copy$D8871.component5(), component5);
        int i11 = f27006b;
        int i12 = ((i11 | 49) << 1) - (i11 ^ 49);
        f27005a = i12 % 128;
        if (i12 % 2 == 0) {
            return gf31878;
        }
        throw null;
    }

    public static final gF31878<Object> setPivotYN16904(C1982o c1982o) {
        int i10 = f27006b;
        int i11 = ((i10 | 101) << 1) - (i10 ^ 101);
        f27005a = i11 % 128;
        int i12 = i11 % 2;
        String vD14832N6715 = P28427.C1908z1.f27742e.vD14832N6715();
        if (i12 == 0) {
            Object[] objArr = {c1982o, vD14832N6715, b.f27012c};
            int component5 = copy$D8871.component5();
            return (gF31878) D8871(objArr, -256719664, copy$D8871.component5(), copy$D8871.component5(), 256719671, copy$D8871.component5(), component5);
        }
        Object[] objArr2 = {c1982o, vD14832N6715, b.f27012c};
        int component52 = copy$D8871.component5();
        throw null;
    }

    public static final gF31878<Object> vD14832N6715(C1990q c1990q) {
        int i10 = f27005a;
        f27006b = (((i10 | 79) << 1) - (i10 ^ 79)) % 128;
        Object[] objArr = {c1990q, P28427.C1790k2.f27623e.vD14832N6715(), e.f27019c};
        int component5 = copy$D8871.component5();
        gF31878<Object> gf31878 = (gF31878) D8871(objArr, -256719664, copy$D8871.component5(), copy$D8871.component5(), 256719671, copy$D8871.component5(), component5);
        f27005a = (f27006b + 123) % 128;
        return gf31878;
    }

    public static final gF31878<Object> vD14832N6715(C2005u c2005u) {
        f27006b = (f27005a + 103) % 128;
        Object[] objArr = {c2005u, P28427.N6.f27445e.vD14832N6715(), d.f27018c};
        int component5 = copy$D8871.component5();
        gF31878<Object> gf31878 = (gF31878) D8871(objArr, -256719664, copy$D8871.component5(), copy$D8871.component5(), 256719671, copy$D8871.component5(), component5);
        int i10 = f27006b;
        int i11 = (i10 ^ 33) + ((i10 & 33) << 1);
        f27005a = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 31 / 0;
        }
        return gf31878;
    }

    public static final gF31878<List<Object>> vD14832N6715(C2009v c2009v) {
        int i10 = f27006b;
        f27005a = (((i10 | 89) << 1) - (i10 ^ 89)) % 128;
        Object[] objArr = {c2009v, P28427.C.f27350e.vD14832N6715(), h.f27026c};
        int component5 = copy$D8871.component5();
        gF31878<List<Object>> gf31878 = (gF31878) D8871(objArr, 472988318, copy$D8871.component5(), copy$D8871.component5(), -472988314, copy$D8871.component5(), component5);
        int i11 = f27005a;
        int i12 = (i11 ^ 113) + ((i11 & 113) << 1);
        f27006b = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 3 / 0;
        }
        return gf31878;
    }

    public static final gF31878<Object> vD14832N6715(C2025z c2025z) {
        int i10 = f27005a;
        f27006b = ((i10 & 89) + (i10 | 89)) % 128;
        Object[] objArr = {c2025z, P28427.C1805m1.f27638e.vD14832N6715(), i.f27027c, a.f27009c};
        int component5 = copy$D8871.component5();
        gF31878<Object> gf31878 = (gF31878) D8871(objArr, 838869078, copy$D8871.component5(), copy$D8871.component5(), -838869072, copy$D8871.component5(), component5);
        int i11 = f27005a + 121;
        f27006b = i11 % 128;
        if (i11 % 2 != 0) {
            return gf31878;
        }
        throw null;
    }

    public static final gF31878<Object> D8871(ac acVar) {
        f27006b = (f27005a + 77) % 128;
        Object[] objArr = {acVar, P28427.D6.f27365e.vD14832N6715(), j.f27028c};
        int component5 = copy$D8871.component5();
        gF31878<Object> gf31878 = (gF31878) D8871(objArr, -256719664, copy$D8871.component5(), copy$D8871.component5(), 256719671, copy$D8871.component5(), component5);
        int i10 = f27006b;
        f27005a = (((i10 | 15) << 1) - (i10 ^ 15)) % 128;
        return gf31878;
    }

    public static final gF31878<List<Object>> D8871(C2021y c2021y) {
        int i10 = f27005a + 11;
        f27006b = i10 % 128;
        if (i10 % 2 != 0) {
            Object[] objArr = {c2021y, P28427.B6.f27349e.vD14832N6715(), f.f27022c};
            int component5 = copy$D8871.component5();
            return (gF31878) D8871(objArr, 472988318, copy$D8871.component5(), copy$D8871.component5(), -472988314, copy$D8871.component5(), component5);
        }
        Object[] objArr2 = {c2021y, P28427.B6.f27349e.vD14832N6715(), f.f27022c};
        int component52 = copy$D8871.component5();
        throw null;
    }
}
