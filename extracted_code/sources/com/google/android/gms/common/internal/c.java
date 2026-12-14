package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.PendingResultUtil;
import java.util.concurrent.TimeUnit;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class c implements PendingResult.StatusListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PendingResult f29088a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4874j f29089b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PendingResultUtil.ResultConverter f29090c;

    public c(PendingResult pendingResult, C4874j c4874j, PendingResultUtil.ResultConverter resultConverter) {
        this.f29088a = pendingResult;
        this.f29089b = c4874j;
        this.f29090c = resultConverter;
    }

    @Override // com.google.android.gms.common.api.PendingResult.StatusListener
    public final void onComplete(Status status) {
        boolean f6 = status.f();
        C4874j c4874j = this.f29089b;
        if (!f6) {
            c4874j.a(ApiExceptionUtil.fromStatus(status));
            return;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c4874j.b(this.f29090c.convert(this.f29088a.a()));
    }
}
