package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.AbstractC1998s0;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00062\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/LocationPermissionsSignal;", "", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/location/LocationPermission;", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/location/LocationPermissionsCheckResult;", "locationPermissionsCheckResult", "Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "", RemoteMessageConst.FROM, "(Ljava/util/List;)Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "", "name", "Ljava/lang/String;", "fpjs-pro_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class P2 {

    /* renamed from: a, reason: collision with root package name */
    public static final P2 f27326a = new P2();

    /* renamed from: b, reason: collision with root package name */
    public static final String f27327b = P28427.C1802l6.f27635e.vD14832N6715();

    /* renamed from: c, reason: collision with root package name */
    public static int f27328c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27329d = 1;

    static {
        if (((1 & 29) + (1 | 29)) % 2 != 0) {
            throw null;
        }
    }

    public static V1 a(List list) {
        int collectionSizeOrDefault;
        int i10;
        List<AbstractC1998s0> list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        int i11 = f27329d;
        f27328c = ((i11 ^ 7) + ((i11 & 7) << 1)) % 128;
        for (AbstractC1998s0 abstractC1998s0 : list2) {
            if (Intrinsics.areEqual(abstractC1998s0, AbstractC1998s0.a.f28415a)) {
                int i12 = f27329d;
                f27328c = ((i12 ^ 75) + ((i12 & 75) << 1)) % 128;
                i10 = 0;
            } else {
                if (!Intrinsics.areEqual(abstractC1998s0, AbstractC1998s0.b.f28416a)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i13 = (f27328c + 47) % 128;
                f27329d = i13;
                f27328c = (i13 + 59) % 128;
                i10 = 1;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        V1 v12 = new V1(arrayList, f27327b);
        int i14 = f27328c;
        int i15 = ((i14 | 103) << 1) - (i14 ^ 103);
        f27329d = i15 % 128;
        if (i15 % 2 != 0) {
            return v12;
        }
        throw null;
    }
}
