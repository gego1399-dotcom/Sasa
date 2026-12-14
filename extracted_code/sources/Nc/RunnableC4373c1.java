package nc;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzpl;
import com.google.android.gms.measurement.internal.zzr;

/* renamed from: nc.c1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC4373c1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52592a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zzr f52593b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f52594c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4394j1 f52595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractSafeParcelable f52596e;

    public /* synthetic */ RunnableC4373c1(C4394j1 c4394j1, zzr zzrVar, boolean z5, AbstractSafeParcelable abstractSafeParcelable, int i10) {
        this.f52592a = i10;
        this.f52593b = zzrVar;
        this.f52594c = z5;
        this.f52596e = abstractSafeParcelable;
        this.f52595d = c4394j1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52592a) {
            case 0:
                C4394j1 c4394j1 = this.f52595d;
                InterfaceC4355C interfaceC4355C = c4394j1.f52698e;
                if (interfaceC4355C != null) {
                    zzr zzrVar = this.f52593b;
                    Preconditions.checkNotNull(zzrVar);
                    c4394j1.T(interfaceC4355C, this.f52594c ? null : (zzpl) this.f52596e, zzrVar);
                    c4394j1.O();
                    break;
                } else {
                    S s6 = ((C4390i0) c4394j1.f50144b).f52673g;
                    C4390i0.m(s6);
                    s6.f52428g.b("Discarding data. Failed to set user property");
                    break;
                }
            default:
                C4394j1 c4394j12 = this.f52595d;
                InterfaceC4355C interfaceC4355C2 = c4394j12.f52698e;
                if (interfaceC4355C2 != null) {
                    zzr zzrVar2 = this.f52593b;
                    Preconditions.checkNotNull(zzrVar2);
                    c4394j12.T(interfaceC4355C2, this.f52594c ? null : (zzbh) this.f52596e, zzrVar2);
                    c4394j12.O();
                    break;
                } else {
                    S s10 = ((C4390i0) c4394j12.f50144b).f52673g;
                    C4390i0.m(s10);
                    s10.f52428g.b("Discarding data. Failed to send event to service");
                    break;
                }
        }
    }
}
