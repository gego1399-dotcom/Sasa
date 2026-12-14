package nc;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzr;
import java.util.Objects;

/* renamed from: nc.d1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC4376d1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52600a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zzr f52601b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4394j1 f52602c;

    public /* synthetic */ RunnableC4376d1(C4394j1 c4394j1, zzr zzrVar, int i10) {
        this.f52600a = i10;
        this.f52601b = zzrVar;
        this.f52602c = c4394j1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52600a) {
            case 0:
                C4394j1 c4394j1 = this.f52602c;
                InterfaceC4355C interfaceC4355C = c4394j1.f52698e;
                C4390i0 c4390i0 = (C4390i0) c4394j1.f50144b;
                if (interfaceC4355C != null) {
                    try {
                        zzr zzrVar = this.f52601b;
                        Preconditions.checkNotNull(zzrVar);
                        interfaceC4355C.c0(zzrVar);
                    } catch (RemoteException e10) {
                        S s6 = c4390i0.f52673g;
                        C4390i0.m(s6);
                        s6.f52428g.c(e10, "Failed to reset data on the service: remote exception");
                    }
                    c4394j1.O();
                    break;
                } else {
                    S s10 = c4390i0.f52673g;
                    C4390i0.m(s10);
                    s10.f52428g.b("Failed to reset data on the service: not connected to service");
                    break;
                }
            case 1:
                C4394j1 c4394j12 = this.f52602c;
                InterfaceC4355C interfaceC4355C2 = c4394j12.f52698e;
                C4390i0 c4390i02 = (C4390i0) c4394j12.f50144b;
                if (interfaceC4355C2 == null) {
                    S s11 = c4390i02.f52673g;
                    C4390i0.m(s11);
                    s11.f52431j.b("Failed to send app backgrounded");
                    break;
                } else {
                    try {
                        zzr zzrVar2 = this.f52601b;
                        Preconditions.checkNotNull(zzrVar2);
                        interfaceC4355C2.v0(zzrVar2);
                        c4394j12.O();
                        break;
                    } catch (RemoteException e11) {
                        S s12 = c4390i02.f52673g;
                        C4390i0.m(s12);
                        s12.f52428g.c(e11, "Failed to send app backgrounded to the service");
                        return;
                    }
                }
            case 2:
                C4394j1 c4394j13 = this.f52602c;
                InterfaceC4355C interfaceC4355C3 = c4394j13.f52698e;
                C4390i0 c4390i03 = (C4390i0) c4394j13.f50144b;
                if (interfaceC4355C3 == null) {
                    S s13 = c4390i03.f52673g;
                    C4390i0.m(s13);
                    s13.f52428g.b("Failed to send measurementEnabled to service");
                    break;
                } else {
                    try {
                        zzr zzrVar3 = this.f52601b;
                        Preconditions.checkNotNull(zzrVar3);
                        interfaceC4355C3.u(zzrVar3);
                        c4394j13.O();
                        break;
                    } catch (RemoteException e12) {
                        S s14 = c4390i03.f52673g;
                        C4390i0.m(s14);
                        s14.f52428g.c(e12, "Failed to send measurementEnabled to the service");
                        return;
                    }
                }
            default:
                C4394j1 c4394j14 = this.f52602c;
                InterfaceC4355C interfaceC4355C4 = c4394j14.f52698e;
                C4390i0 c4390i04 = (C4390i0) c4394j14.f50144b;
                if (interfaceC4355C4 == null) {
                    S s15 = c4390i04.f52673g;
                    C4390i0.m(s15);
                    s15.f52428g.b("Failed to send consent settings to service");
                    break;
                } else {
                    try {
                        zzr zzrVar4 = this.f52601b;
                        Preconditions.checkNotNull(zzrVar4);
                        interfaceC4355C4.D0(zzrVar4);
                        c4394j14.O();
                        break;
                    } catch (RemoteException e13) {
                        S s16 = c4390i04.f52673g;
                        C4390i0.m(s16);
                        s16.f52428g.c(e13, "Failed to send consent settings to the service");
                    }
                }
        }
    }

    public RunnableC4376d1(C4394j1 c4394j1, zzr zzrVar) {
        this.f52600a = 3;
        this.f52601b = zzrVar;
        Objects.requireNonNull(c4394j1);
        this.f52602c = c4394j1;
    }
}
