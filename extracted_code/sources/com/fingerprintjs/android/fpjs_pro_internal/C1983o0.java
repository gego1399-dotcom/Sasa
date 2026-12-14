package com.fingerprintjs.android.fpjs_pro_internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "p0", "", "a", "(Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.o0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1983o0 extends Lambda implements Function1<List<? extends Integer>, List<? extends String>> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28329d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28330e = 1;

    /* renamed from: f, reason: collision with root package name */
    public static int f28331f;

    /* renamed from: g, reason: collision with root package name */
    public static int f28332g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f28333c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1983o0(ArrayList arrayList) {
        super(1);
        this.f28333c = arrayList;
    }

    public static int D8871() {
        int i10 = f28331f;
        int i11 = i10 % 9507658;
        f28331f = i10 + 1;
        if (i11 != 0) {
            return f28332g;
        }
        int a2 = Rh.C.a(863794185);
        f28332g = a2;
        return a2;
    }

    public final List<String> a(List<Integer> list) {
        int intValue = list.get(0).intValue() + 1;
        int intValue2 = list.get(1).intValue();
        int identityHashCode = System.identityHashCode(this);
        int i10 = intValue2 * 561;
        int i11 = ((559 | i10) << 1) - (i10 ^ 559);
        int i12 = ~identityHashCode;
        int i13 = (i11 - (~(-(-((~((i12 ^ (-1)) | i12)) * (-560)))))) - 1;
        int i14 = ~intValue2;
        int i15 = ((~(identityHashCode | (i14 ^ (-1)) | i14)) * (-560)) + i13;
        int i16 = ~((intValue2 & i12) | (i12 ^ intValue2));
        int i17 = -(-(((i16 & i14) | (i14 ^ i16)) * 560));
        List<String> u02 = CollectionsKt.u0(this.f28333c, new Qj.g(intValue, (i15 ^ i17) + ((i17 & i15) << 1), 1));
        int i18 = f28330e;
        f28329d = ((i18 ^ 23) + ((i18 & 23) << 1)) % 128;
        return u02;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ List<? extends String> invoke(List<? extends Integer> list) {
        int i10 = f28329d;
        f28330e = ((i10 ^ 71) + ((i10 & 71) << 1)) % 128;
        List<String> a2 = a(list);
        int i11 = f28330e;
        int i12 = (i11 & 27) + (i11 | 27);
        f28329d = i12 % 128;
        if (i12 % 2 == 0) {
            return a2;
        }
        throw null;
    }
}
