package nc;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.Q2;
import com.google.android.gms.internal.measurement.R2;
import com.google.android.gms.measurement.internal.zzoq;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: nc.b1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC4370b1 extends Q2 implements InterfaceC4359G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f52575a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4394j1 f52576b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC4370b1(C4394j1 c4394j1, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.f52575a = atomicReference;
        this.f52576b = c4394j1;
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 2) {
            return false;
        }
        zzoq zzoqVar = (zzoq) R2.a(parcel, zzoq.CREATOR);
        R2.d(parcel);
        t0(zzoqVar);
        return true;
    }

    @Override // nc.InterfaceC4359G
    public final void t0(zzoq zzoqVar) {
        AtomicReference atomicReference = this.f52575a;
        synchronized (atomicReference) {
            S s6 = ((C4390i0) this.f52576b.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52434o.c(Integer.valueOf(zzoqVar.f30837a.size()), "[sgtm] Got upload batches from service. count");
            atomicReference.set(zzoqVar);
            atomicReference.notifyAll();
        }
    }
}
