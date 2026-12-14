package com.fingerprintjs.android.fpjs_pro_internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00032\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/z;", "Lcom/fingerprintjs/android/fpjs_pro_internal/F3;", "Lcom/fingerprintjs/android/fpjs_pro_internal/B1;", "b", "a"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2025z extends F3<B1> {

    /* renamed from: c, reason: collision with root package name */
    public static final Set f28553c = kotlin.collections.o.i("processor");

    /* renamed from: d, reason: collision with root package name */
    public static final Set f28554d = ArraysKt.o0(new String[]{"bogomips", "cpu mhz"});

    /* renamed from: e, reason: collision with root package name */
    public static int f28555e;

    /* renamed from: a, reason: collision with root package name */
    public final B1 f28556a;

    public C2025z(B1 b12) {
        super(null);
        int collectionSizeOrDefault;
        int pivotYN16904 = C1969l0.setPivotYN16904();
        int pivotYN169042 = C1969l0.setPivotYN16904();
        List list = (List) B1.a(new Object[]{b12}, C1969l0.setPivotYN16904(), pivotYN16904, -537911860, 537911860, C1969l0.setPivotYN16904(), pivotYN169042);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!f28553c.contains(((String) ((Pair) obj).getFirst()).toLowerCase(Locale.ROOT))) {
                arrayList.add(obj);
            }
        }
        int pivotYN169043 = C1969l0.setPivotYN16904();
        int pivotYN169044 = C1969l0.setPivotYN16904();
        List<List> list2 = (List) B1.a(new Object[]{b12}, C1969l0.setPivotYN16904(), pivotYN169043, 1257476661, -1257476659, C1969l0.setPivotYN16904(), pivotYN169044);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        for (List list3 : list2) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list3) {
                if (!f28554d.contains(((String) ((Pair) obj2).getFirst()).toLowerCase(Locale.ROOT))) {
                    arrayList3.add(obj2);
                }
            }
            arrayList2.add(arrayList3);
        }
        B1 b13 = new B1(arrayList, arrayList2);
        B1.f26981f = (B1.f26980e + 117) % 128;
        this.f28556a = b13;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.F3
    public final Object a() {
        int i10 = f28555e;
        f28555e = ((((i10 & 109) + (i10 | 109)) % 128) + 99) % 128;
        return this.f28556a;
    }
}
