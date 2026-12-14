package nc;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzr;
import java.util.Objects;

/* renamed from: nc.g1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC4385g1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zzr f52640a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f52641b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zzbf f52642c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f52643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4394j1 f52644e;

    public RunnableC4385g1(C4394j1 c4394j1, zzr zzrVar, boolean z5, zzbf zzbfVar, Bundle bundle) {
        this.f52640a = zzrVar;
        this.f52641b = z5;
        this.f52642c = zzbfVar;
        this.f52643d = bundle;
        Objects.requireNonNull(c4394j1);
        this.f52644e = c4394j1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4394j1 c4394j1 = this.f52644e;
        InterfaceC4355C interfaceC4355C = c4394j1.f52698e;
        C4390i0 c4390i0 = (C4390i0) c4394j1.f50144b;
        if (interfaceC4355C == null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.b("Failed to send default event parameters to service");
            return;
        }
        boolean M8 = c4390i0.f52671e.M(null, AbstractC4427z.f52937W0);
        zzr zzrVar = this.f52640a;
        if (M8) {
            Preconditions.checkNotNull(zzrVar);
            c4394j1.T(interfaceC4355C, this.f52641b ? null : this.f52642c, zzrVar);
            return;
        }
        try {
            Preconditions.checkNotNull(zzrVar);
            interfaceC4355C.o0(this.f52643d, zzrVar);
            c4394j1.O();
        } catch (RemoteException e10) {
            S s10 = ((C4390i0) c4394j1.f50144b).f52673g;
            C4390i0.m(s10);
            s10.f52428g.c(e10, "Failed to send default event parameters to service");
        }
    }
}
