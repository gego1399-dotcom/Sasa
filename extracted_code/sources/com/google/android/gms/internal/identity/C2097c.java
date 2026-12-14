package com.google.android.gms.internal.identity;

import Fb.c;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.common.internal.Preconditions;
import tc.C4874j;

/* renamed from: com.google.android.gms.internal.location.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2097c implements BaseImplementation.ResultHolder {

    /* renamed from: a, reason: collision with root package name */
    public final C4874j f29512a;

    public C2097c(C4874j c4874j) {
        Preconditions.checkNotNull(c4874j);
        this.f29512a = c4874j;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    public final void setFailedResult(Status status) {
        if (status == null) {
            return;
        }
        this.f29512a.a(new c(status));
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    public final /* synthetic */ void setResult(Object obj) {
        TaskUtil.setResultOrApiException((Status) obj, (Object) null, this.f29512a);
    }
}
