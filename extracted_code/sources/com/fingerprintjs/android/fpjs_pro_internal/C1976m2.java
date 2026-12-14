package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.T2;
import com.fingerprintjs.android.fpjs_pro_internal.component2;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001JC\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t0\u00030\b2\u001c\u0010\u0007\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/LastKnownLocationsInfoSignal;", "", "Lcom/cloned/github/michaelbull/result/Result;", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/location/LastKnownLocationInfo;", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/location/LastKnownLocationsInfoError;", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/location/LastKnownLocationsInfoResult;", "result", "Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "", "", RemoteMessageConst.FROM, "(Lcom/cloned/github/michaelbull/result/Result;)Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "name", "Ljava/lang/String;", "fpjs-pro_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.m2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1976m2 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1976m2 f28288a = new C1976m2();

    /* renamed from: b, reason: collision with root package name */
    public static final String f28289b = P28427.C1835q.f27668e.vD14832N6715();

    /* JADX WARN: Multi-variable type inference failed */
    public static gF31878 a(N14263A23323 n14263a23323) {
        component2.b bVar;
        int collectionSizeOrDefault;
        boolean z5 = n14263a23323 instanceof component8;
        String str = f28289b;
        if (!z5) {
            if (!(n14263a23323 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
            T2 t22 = (T2) ((setTopP6481) n14263a23323).vD14832N6715;
            if (Intrinsics.areEqual(t22, T2.b.f27797a)) {
                bVar = component2.b.C0001b.f28002f;
            } else if (Intrinsics.areEqual(t22, T2.a.f27796a)) {
                bVar = component2.b.c.f28005f;
            } else if (Intrinsics.areEqual(t22, T2.c.f27798a)) {
                bVar = component2.b.d.f28008f;
            } else {
                if (!Intrinsics.areEqual(t22, T2.d.f27799a)) {
                    throw new NoWhenBranchMatchedException();
                }
                bVar = component2.b.a.f27999f;
            }
            return new U1(str, null, bVar);
        }
        List<Q1> list = (List) ((component8) n14263a23323).component9;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (Q1 q12 : list) {
            Pair pair = new Pair(P28427.C1818n6.f27651e.vD14832N6715(), (List) Q1.a(new Object[]{q12}, copy$D8871.component5(), copy$D8871.component5(), copy$D8871.component5(), copy$D8871.component5(), -271803073, 271803073));
            String vD14832N6715 = P28427.N0.f27439e.vD14832N6715();
            q12.getClass();
            int i10 = (Q1.f27756f + 103) % 128;
            Q1.f27755e = i10;
            boolean z6 = q12.f27758b;
            int i11 = (i10 ^ 67) + ((i10 & 67) << 1);
            Q1.f27756f = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 19 / 0;
            }
            Pair pair2 = new Pair(vD14832N6715, Boolean.valueOf(z6));
            String vD14832N67152 = P28427.Z1.f27535e.vD14832N6715();
            int i13 = Q1.f27755e;
            int i14 = ((i13 & 33) + (i13 | 33)) % 128;
            Q1.f27756f = i14;
            String str2 = q12.f27759c;
            int i15 = (i14 & 103) + (i14 | 103);
            Q1.f27755e = i15 % 128;
            if (i15 % 2 != 0) {
                throw null;
            }
            arrayList.add(kotlin.collections.y.q(pair, pair2, new Pair(vD14832N67152, str2), new Pair(P28427.C1881v5.f27714e.vD14832N6715(), Long.valueOf(((Long) Q1.a(new Object[]{q12}, copy$D8871.component5(), copy$D8871.component5(), copy$D8871.component5(), copy$D8871.component5(), -1670617357, 1670617358)).longValue()))));
        }
        return new V1(arrayList, str);
    }
}
