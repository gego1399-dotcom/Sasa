package nc;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.Q2;
import com.google.android.gms.internal.measurement.R2;
import com.google.android.gms.measurement.internal.zzoh;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: nc.a1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC4367a1 extends Q2 implements InterfaceC4357E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f52568a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC4367a1(C4394j1 c4394j1, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
        this.f52568a = atomicReference;
    }

    @Override // com.google.android.gms.internal.measurement.Q2
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 2) {
            return false;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(zzoh.CREATOR);
        R2.d(parcel);
        Q(createTypedArrayList);
        return true;
    }

    @Override // nc.InterfaceC4357E
    public final void Q(List list) {
        AtomicReference atomicReference = this.f52568a;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }
}
