package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;

/* loaded from: classes3.dex */
public final class D extends H {

    /* renamed from: b, reason: collision with root package name */
    public final BaseImplementation.ApiMethodImpl f28784b;

    public D(int i10, BaseImplementation.ApiMethodImpl apiMethodImpl) {
        super(i10);
        this.f28784b = (BaseImplementation.ApiMethodImpl) Preconditions.checkNotNull(apiMethodImpl, "Null methods are not runnable.");
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final void a(Status status) {
        try {
            this.f28784b.setFailedResult(status);
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final void b(Exception exc) {
        String simpleName = exc.getClass().getSimpleName();
        String localizedMessage = exc.getLocalizedMessage();
        try {
            this.f28784b.setFailedResult(new Status(10, Rh.C.u(new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length()), simpleName, ": ", localizedMessage), null, null));
        } catch (IllegalStateException e10) {
            Log.w("ApiCallRunner", "Exception reporting failure", e10);
        }
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final void c(C2032d c2032d, boolean z5) {
        Boolean valueOf = Boolean.valueOf(z5);
        Map map = c2032d.f28878a;
        BaseImplementation.ApiMethodImpl apiMethodImpl = this.f28784b;
        map.put(apiMethodImpl, valueOf);
        apiMethodImpl.addStatusListener(new O(c2032d, apiMethodImpl));
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final void d(C2040l c2040l) {
        try {
            this.f28784b.run(c2040l.f28890b);
        } catch (RuntimeException e10) {
            b(e10);
        }
    }
}
