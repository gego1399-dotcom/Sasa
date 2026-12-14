package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.SystemClock;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.component2;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001JC\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t0\u00030\b2\u001c\u0010\u0007\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/NetworkInterfacesSignal;", "", "Lcom/cloned/github/michaelbull/result/Result;", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/network_interface/NetworkInterfacesInfoProvider$NetworkInterfaceInfo;", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/network_interface/NetworkInterfacesInfo;", "networkInterfacesInfo", "Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "", "", RemoteMessageConst.FROM, "(Lcom/cloned/github/michaelbull/result/Result;)Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "name", "Ljava/lang/String;", "fpjs-pro_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.f0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1939f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1939f0 f28052a = new C1939f0();

    /* renamed from: b, reason: collision with root package name */
    public static final String f28053b = P28427.H6.f27397e.vD14832N6715();

    /* renamed from: c, reason: collision with root package name */
    public static int f28054c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28055d = 1;

    /* JADX WARN: Multi-variable type inference failed */
    public static gF31878 a(N14263A23323 n14263a23323) {
        int collectionSizeOrDefault;
        int elapsedRealtime;
        int i10 = f28054c + 21;
        f28055d = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        boolean z5 = n14263a23323 instanceof component8;
        String str = f28053b;
        if (!z5) {
            if (!(n14263a23323 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
            return new U1(str, null, component2.b.a.f27999f);
        }
        List<w3> list = (List) ((component8) n14263a23323).component9;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (w3 w3Var : list) {
            int i11 = f28055d;
            f28054c = ((i11 ^ 119) + ((i11 & 119) << 1)) % 128;
            String vD14832N6715 = P28427.N1.f27440e.vD14832N6715();
            w3Var.getClass();
            w3.f28513d = (w3.f28512c + 45) % 128;
            String str2 = w3Var.f28514a;
            int i12 = C1984o1.f28334b;
            int i13 = i12 % 9534684;
            C1984o1.f28334b = i12 + 1;
            if (i13 != 0) {
                elapsedRealtime = C1984o1.f28335c;
            } else {
                elapsedRealtime = (int) SystemClock.elapsedRealtime();
                C1984o1.f28335c = elapsedRealtime;
            }
            int i14 = ~elapsedRealtime;
            int i15 = ~((i14 & (-757443)) | ((-757443) ^ i14));
            int i16 = ~(elapsedRealtime | (-100867));
            int i17 = (((i16 & (-2094772191)) | ((-2094772191) ^ i16)) * 446) + ((((i15 & 656576) | (656576 ^ i15)) * 446) - 463516247);
            int i18 = ((i17 | 292832896) << 1) - (i17 ^ 292832896);
            int identityHashCode = System.identityHashCode(w3Var);
            int i19 = ~(((-684594014) ^ identityHashCode) | ((-684594014) & identityHashCode));
            int i20 = ((i19 & (-48842005)) | ((-48842005) ^ i19)) * 262;
            int i21 = (169029049 & i20) + (i20 | 169029049);
            int i22 = (i21 ^ 492559326) + ((492559326 & i21) << 1);
            int i23 = ~identityHashCode;
            int i24 = ~((i23 & (-684594014)) | ((-684594014) ^ i23));
            int i25 = (i24 & (-720328542)) | (i24 ^ (-720328542));
            int i26 = -(-(((i25 & 671486537) | (i25 ^ 671486537)) * 262));
            if (i18 > (i22 ^ i26) + ((i26 & i22) << 1)) {
                int i27 = 31 / 0;
            }
            Pair pair = new Pair(vD14832N6715, str2);
            String vD14832N67152 = P28427.A5.f27340e.vD14832N6715();
            int i28 = w3.f28513d;
            int i29 = i28 + 11;
            w3.f28512c = i29 % 128;
            if (i29 % 2 != 0) {
                throw null;
            }
            boolean z6 = w3Var.f28515b;
            w3.f28512c = ((i28 & 83) + (i28 | 83)) % 128;
            arrayList.add(kotlin.collections.y.q(pair, new Pair(vD14832N67152, Boolean.valueOf(z6))));
            int i30 = f28055d;
            f28054c = ((i30 & 77) + (i30 | 77)) % 128;
        }
        V1 v12 = new V1(arrayList, str);
        f28055d = (f28054c + 43) % 128;
        return v12;
    }
}
