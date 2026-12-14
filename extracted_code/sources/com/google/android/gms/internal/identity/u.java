package com.google.android.gms.internal.identity;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.AbstractBinderC2029a;
import com.google.android.gms.common.api.internal.TaskUtil;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class u extends AbstractBinderC2029a {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29530b;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C4874j f29531q;

    public u(Boolean bool, C4874j c4874j) {
        this.f29530b = bool;
        this.f29531q = c4874j;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2030b
    public final void onResult(Status status) {
        TaskUtil.setResultOrApiException(status, this.f29530b, this.f29531q);
    }
}
