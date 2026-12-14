package dc;

import android.os.IBinder;
import android.os.Parcel;
import cc.AbstractC1600a;

/* loaded from: classes3.dex */
public final class V extends AbstractC1600a implements U {
    public V(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.internal.ITagManagerLoadContainerCallback", 3);
    }

    @Override // dc.U
    public final void V(String str, boolean z5) {
        Parcel E02 = E0();
        ClassLoader classLoader = i1.f42133a;
        E02.writeInt(z5 ? 1 : 0);
        E02.writeString(str);
        try {
            this.f23665b.transact(1, E02, null, 1);
        } finally {
            E02.recycle();
        }
    }
}
