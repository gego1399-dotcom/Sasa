package sc;

import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.ObjectWrapper;
import dc.c1;
import dc.i1;

/* loaded from: classes.dex */
public abstract class r extends c1 implements q {
    public static q asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.tagmanager.ITagManagerApi");
        return queryLocalInterface instanceof q ? (q) queryLocalInterface : new s(iBinder, "com.google.android.gms.tagmanager.ITagManagerApi", 3);
    }

    @Override // dc.c1
    public final boolean E0(int i10, Parcel parcel, Parcel parcel2) {
        n pVar;
        n pVar2;
        h hVar = null;
        if (i10 == 1) {
            Ub.c G02 = ObjectWrapper.G0(parcel.readStrongBinder());
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                pVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.tagmanager.IMeasurementProxy");
                pVar = queryLocalInterface instanceof n ? (n) queryLocalInterface : new p(readStrongBinder);
            }
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.tagmanager.ICustomEvaluatorProxy");
                hVar = queryLocalInterface2 instanceof h ? (h) queryLocalInterface2 : new i(readStrongBinder2);
            }
            initialize(G02, pVar, hVar);
        } else if (i10 == 2) {
            preview((Intent) i1.a(parcel, Intent.CREATOR), ObjectWrapper.G0(parcel.readStrongBinder()));
        } else {
            if (i10 != 3) {
                return false;
            }
            Intent intent = (Intent) i1.a(parcel, Intent.CREATOR);
            Ub.c G03 = ObjectWrapper.G0(parcel.readStrongBinder());
            Ub.c G04 = ObjectWrapper.G0(parcel.readStrongBinder());
            IBinder readStrongBinder3 = parcel.readStrongBinder();
            if (readStrongBinder3 == null) {
                pVar2 = null;
            } else {
                IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.tagmanager.IMeasurementProxy");
                pVar2 = queryLocalInterface3 instanceof n ? (n) queryLocalInterface3 : new p(readStrongBinder3);
            }
            IBinder readStrongBinder4 = parcel.readStrongBinder();
            if (readStrongBinder4 != null) {
                IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.tagmanager.ICustomEvaluatorProxy");
                hVar = queryLocalInterface4 instanceof h ? (h) queryLocalInterface4 : new i(readStrongBinder4);
            }
            previewIntent(intent, G03, G04, pVar2, hVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
