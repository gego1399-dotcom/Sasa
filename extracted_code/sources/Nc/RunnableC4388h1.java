package nc;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzr;

/* renamed from: nc.h1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC4388h1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52655a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4394j1 f52656b;

    public /* synthetic */ RunnableC4388h1(C4394j1 c4394j1, int i10) {
        this.f52655a = i10;
        this.f52656b = c4394j1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52655a) {
            case 0:
                this.f52656b.H();
                break;
            case 1:
                C4394j1 c4394j1 = this.f52656b;
                C4390i0 c4390i0 = (C4390i0) c4394j1.f50144b;
                InterfaceC4355C interfaceC4355C = c4394j1.f52698e;
                if (interfaceC4355C == null) {
                    S s6 = c4390i0.f52673g;
                    C4390i0.m(s6);
                    s6.f52428g.b("Failed to send Dma consent settings to service");
                    break;
                } else {
                    try {
                        zzr R5 = c4394j1.R(false);
                        Preconditions.checkNotNull(R5);
                        interfaceC4355C.y(R5);
                        c4394j1.O();
                        break;
                    } catch (RemoteException e10) {
                        S s10 = c4390i0.f52673g;
                        C4390i0.m(s10);
                        s10.f52428g.c(e10, "Failed to send Dma consent settings to the service");
                        return;
                    }
                }
            default:
                C4394j1 c4394j12 = this.f52656b;
                C4390i0 c4390i02 = (C4390i0) c4394j12.f50144b;
                InterfaceC4355C interfaceC4355C2 = c4394j12.f52698e;
                if (interfaceC4355C2 == null) {
                    S s11 = c4390i02.f52673g;
                    C4390i0.m(s11);
                    s11.f52428g.b("Failed to send storage consent settings to service");
                    break;
                } else {
                    try {
                        zzr R10 = c4394j12.R(false);
                        Preconditions.checkNotNull(R10);
                        interfaceC4355C2.q(R10);
                        c4394j12.O();
                        break;
                    } catch (RemoteException e11) {
                        S s12 = c4390i02.f52673g;
                        C4390i0.m(s12);
                        s12.f52428g.c(e11, "Failed to send storage consent settings to the service");
                    }
                }
        }
    }
}
