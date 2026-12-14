package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import tc.C4874j;

/* loaded from: classes3.dex */
public abstract class C extends v {

    /* renamed from: b, reason: collision with root package name */
    public final C4874j f28783b;

    public C(int i10, C4874j c4874j) {
        super(i10);
        this.f28783b = c4874j;
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final void a(Status status) {
        this.f28783b.c(new Fb.c(status));
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final void b(Exception exc) {
        this.f28783b.c(exc);
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final void d(C2040l c2040l) {
        try {
            i(c2040l);
        } catch (DeadObjectException e10) {
            a(H.e(e10));
            throw e10;
        } catch (RemoteException e11) {
            a(H.e(e11));
        } catch (RuntimeException e12) {
            this.f28783b.c(e12);
        }
    }

    public abstract void i(C2040l c2040l);
}
