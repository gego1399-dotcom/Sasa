package dc;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: dc.n0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC2924n0 extends c1 implements sc.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2918k0 f42186a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC2924n0(C2918k0 c2918k0) {
        super("com.google.android.gms.tagmanager.IMeasurementEventListener");
        this.f42186a = c2918k0;
    }

    @Override // dc.c1
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        onEvent(parcel.readString(), parcel.readString(), (Bundle) i1.a(parcel, Bundle.CREATOR), parcel.readLong());
        parcel2.writeNoException();
        return true;
    }

    @Override // sc.j
    public final void onEvent(String str, String str2, Bundle bundle, long j10) {
        if (str.endsWith("+gtm")) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 4);
        sb2.append(str);
        sb2.append("+gtm");
        this.f42186a.f42148d.execute(new RunnableC2922m0(this, str2, bundle, sb2.toString(), j10, str, 1));
    }
}
