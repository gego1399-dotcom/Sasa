package Vb;

import android.os.IBinder;
import android.os.Parcel;
import cc.AbstractC1600a;
import cc.j;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes3.dex */
public final class f extends AbstractC1600a {
    public f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 0);
    }

    public final Ub.c N0(Ub.c cVar, String str, int i10) {
        Parcel I02 = I0();
        j.b(I02, cVar);
        I02.writeString(str);
        I02.writeInt(i10);
        Parcel G02 = G0(2, I02);
        Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
        G02.recycle();
        return G03;
    }

    public final int O0(Ub.c cVar, String str, boolean z5) {
        Parcel I02 = I0();
        j.b(I02, cVar);
        I02.writeString(str);
        I02.writeInt(z5 ? 1 : 0);
        Parcel G02 = G0(3, I02);
        int readInt = G02.readInt();
        G02.recycle();
        return readInt;
    }

    public final Ub.c P0(Ub.c cVar, String str, int i10) {
        Parcel I02 = I0();
        j.b(I02, cVar);
        I02.writeString(str);
        I02.writeInt(i10);
        Parcel G02 = G0(4, I02);
        Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
        G02.recycle();
        return G03;
    }

    public final int Q0(Ub.c cVar, String str, boolean z5) {
        Parcel I02 = I0();
        j.b(I02, cVar);
        I02.writeString(str);
        I02.writeInt(z5 ? 1 : 0);
        Parcel G02 = G0(5, I02);
        int readInt = G02.readInt();
        G02.recycle();
        return readInt;
    }

    public final int R0() {
        Parcel G02 = G0(6, I0());
        int readInt = G02.readInt();
        G02.recycle();
        return readInt;
    }

    public final Ub.c S0(Ub.c cVar, String str, boolean z5, long j10) {
        Parcel I02 = I0();
        j.b(I02, cVar);
        I02.writeString(str);
        I02.writeInt(z5 ? 1 : 0);
        I02.writeLong(j10);
        Parcel G02 = G0(7, I02);
        Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
        G02.recycle();
        return G03;
    }

    public final Ub.c T0(Ub.c cVar, String str, int i10, Ub.c cVar2) {
        Parcel I02 = I0();
        j.b(I02, cVar);
        I02.writeString(str);
        I02.writeInt(i10);
        j.b(I02, cVar2);
        Parcel G02 = G0(8, I02);
        Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
        G02.recycle();
        return G03;
    }
}
