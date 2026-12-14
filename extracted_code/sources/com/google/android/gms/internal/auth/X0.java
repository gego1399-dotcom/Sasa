package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractBinderC2029a;
import com.google.android.gms.common.api.internal.TaskUtil;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class X0 extends AbstractBinderC2029a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29394b;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C4874j f29395q;

    public /* synthetic */ X0(int i10, C4874j c4874j) {
        this.f29394b = i10;
        this.f29395q = c4874j;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2030b
    public final void onResult(Status status) {
        int i10 = this.f29394b;
        C4874j c4874j = this.f29395q;
        switch (i10) {
            case 0:
                Api api = C2046a.m;
                if (!TaskUtil.trySetResultOrApiException(status, null, c4874j)) {
                    C2046a.n.w("The task is already complete.", new Object[0]);
                    break;
                }
                break;
            default:
                TaskUtil.setResultOrApiException(status, c4874j);
                break;
        }
    }
}
