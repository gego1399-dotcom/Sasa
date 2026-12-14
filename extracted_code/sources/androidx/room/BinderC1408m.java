package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC1408m extends Binder implements InterfaceC1401f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1410o f22484a;

    public BinderC1408m(C1410o c1410o) {
        this.f22484a = c1410o;
        attachInterface(this, InterfaceC1401f.f22466i);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // androidx.room.InterfaceC1401f
    public final void j(String[] tables) {
        Intrinsics.d(tables, "tables");
        C1410o c1410o = this.f22484a;
        dl.J.x((dl.G) c1410o.f22491e, null, null, new A.F(tables, c1410o, (Continuation) null, 19), 3);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String str = InterfaceC1401f.f22466i;
        if (i10 >= 1 && i10 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i10 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        j(parcel.createStringArray());
        return true;
    }
}
