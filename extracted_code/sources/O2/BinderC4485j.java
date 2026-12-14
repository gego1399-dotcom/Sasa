package o2;

import S0.C0;
import android.content.res.AssetFileDescriptor;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import i3.RunnableC3658B;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: o2.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC4485j extends Binder implements Xl.g {

    /* renamed from: a, reason: collision with root package name */
    public final v1.i f53361a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0 f53362b;

    public BinderC4485j(C0 c0, v1.i iVar) {
        this.f53362b = c0;
        attachInterface(this, Xl.g.f18508g);
        this.f53361a = iVar;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        o oVar = (o) this.f53362b.f14637b;
        String str = Xl.g.f18508g;
        if (i10 >= 1 && i10 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i10 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i10 == 16777215) {
            parcel2.writeNoException();
            parcel2.writeInt(1);
            return true;
        }
        if (i10 == 3) {
            AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) parcel.readTypedObject(AssetFileDescriptor.CREATOR);
            Objects.requireNonNull(assetFileDescriptor);
            try {
                try {
                    oVar.f53373c.f53388h.execute(new RunnableC3658B(28, this, assetFileDescriptor));
                } catch (RejectedExecutionException unused) {
                    assetFileDescriptor.close();
                }
            } catch (IOException unused2) {
            }
            parcel2.writeNoException();
        } else {
            if (i10 != 4) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            int readInt = parcel.readInt();
            AssetFileDescriptor assetFileDescriptor2 = (AssetFileDescriptor) parcel.readTypedObject(AssetFileDescriptor.CREATOR);
            Objects.requireNonNull(assetFileDescriptor2);
            try {
                try {
                    oVar.f53373c.f53388h.execute(new e.l(this, assetFileDescriptor2, readInt, 4));
                } catch (RejectedExecutionException unused3) {
                    assetFileDescriptor2.close();
                }
            } catch (IOException unused4) {
            }
            parcel2.writeNoException();
        }
        return true;
    }
}
