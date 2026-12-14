package dc;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import cc.AbstractC1600a;

/* loaded from: classes.dex */
public final class Y extends AbstractC1600a implements W {
    public Y(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.internal.ITagManagerService", 3);
    }

    @Override // dc.W
    public final void X() {
        J0(3, E0());
    }

    @Override // dc.W
    public final void f0(String str, String str2, String str3, U u) {
        Parcel E02 = E0();
        E02.writeString(str);
        E02.writeString(str2);
        E02.writeString(null);
        i1.b(E02, u);
        J0(2, E02);
    }

    @Override // dc.W
    public final void o() {
        J0(102, E0());
    }

    @Override // dc.W
    public final void z0(String str, Bundle bundle, String str2, long j10, boolean z5) {
        Parcel E02 = E0();
        E02.writeString(str);
        i1.c(E02, bundle);
        E02.writeString(str2);
        E02.writeLong(j10);
        E02.writeInt(z5 ? 1 : 0);
        J0(101, E02);
    }
}
