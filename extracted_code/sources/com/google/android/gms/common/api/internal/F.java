package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import tc.C4874j;

/* loaded from: classes.dex */
public final class F extends v {

    /* renamed from: b, reason: collision with root package name */
    public final TaskApiCall f28787b;

    /* renamed from: c, reason: collision with root package name */
    public final C4874j f28788c;

    /* renamed from: d, reason: collision with root package name */
    public final StatusExceptionMapper f28789d;

    public F(int i10, TaskApiCall taskApiCall, C4874j c4874j, StatusExceptionMapper statusExceptionMapper) {
        super(i10);
        this.f28788c = c4874j;
        this.f28787b = taskApiCall;
        this.f28789d = statusExceptionMapper;
        if (i10 == 2 && taskApiCall.shouldAutoResolveMissingFeatures()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final void a(Status status) {
        this.f28788c.c(this.f28789d.getException(status));
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final void b(Exception exc) {
        this.f28788c.c(exc);
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final void c(C2032d c2032d, boolean z5) {
        Boolean valueOf = Boolean.valueOf(z5);
        Map map = c2032d.f28879b;
        C4874j c4874j = this.f28788c;
        map.put(c4874j, valueOf);
        c4874j.f55147a.c(new Rh.J(c2032d, c4874j));
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final void d(C2040l c2040l) {
        C4874j c4874j = this.f28788c;
        try {
            this.f28787b.doExecute(c2040l.f28890b, c4874j);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            a(H.e(e11));
        } catch (RuntimeException e12) {
            c4874j.c(e12);
        }
    }

    @Override // com.google.android.gms.common.api.internal.v
    public final Feature[] f(C2040l c2040l) {
        return this.f28787b.f28868a;
    }

    @Override // com.google.android.gms.common.api.internal.v
    public final boolean g(C2040l c2040l) {
        return this.f28787b.shouldAutoResolveMissingFeatures();
    }

    @Override // com.google.android.gms.common.api.internal.v
    public final int h(C2040l c2040l) {
        return this.f28787b.f28870c;
    }
}
