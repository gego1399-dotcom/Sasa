package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.component2;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001JG\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\n2&\u0010\t\u001a\"\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u0002j\u0002`\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/RequestedPermissionsSignal;", "", "Lcom/cloned/github/michaelbull/result/Result;", "", "", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/requested_permisssions/RequestedPermissions;", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/requested_permisssions/RequestedPermissionsResult;", "result", "Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", RemoteMessageConst.FROM, "(Lcom/cloned/github/michaelbull/result/Result;)Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "name", "Ljava/lang/String;", "fpjs-pro_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1924c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1924c0 f27971a = new C1924c0();

    /* renamed from: b, reason: collision with root package name */
    public static final String f27972b = P28427.C1731d.f27564e.vD14832N6715();

    /* renamed from: c, reason: collision with root package name */
    public static int f27973c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27974d = 1;

    /* JADX WARN: Multi-variable type inference failed */
    public static gF31878 a(N14263A23323 n14263a23323) {
        int i10 = f27973c;
        f27974d = ((i10 & 13) + (i10 | 13)) % 128;
        boolean z5 = n14263a23323 instanceof component8;
        String str = f27972b;
        if (z5) {
            return new V1((Map) ((component8) n14263a23323).component9, str);
        }
        if (!(n14263a23323 instanceof setTopP6481)) {
            throw new NoWhenBranchMatchedException();
        }
        U1 u12 = new U1(str, null, component2.b.a.f27999f);
        int i11 = f27974d;
        int i12 = (i11 & 23) + (i11 | 23);
        f27973c = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 2 / 0;
        }
        return u12;
    }
}
