package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC1411p extends Binder implements InterfaceC1403h {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f22498b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f22499a;

    public BinderC1411p(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f22499a = multiInstanceInvalidationService;
        attachInterface(this, InterfaceC1403h.f22468j);
    }

    @Override // androidx.room.InterfaceC1403h
    public final void C0(InterfaceC1401f callback, int i10) {
        Intrinsics.d(callback, "callback");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f22499a;
        synchronized (multiInstanceInvalidationService.f22384c) {
            multiInstanceInvalidationService.f22384c.unregister(callback);
        }
    }

    @Override // androidx.room.InterfaceC1403h
    public final void S(int i10, String[] tables) {
        Intrinsics.d(tables, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f22499a;
        synchronized (multiInstanceInvalidationService.f22384c) {
            String str = (String) multiInstanceInvalidationService.f22383b.get(Integer.valueOf(i10));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
                return;
            }
            int beginBroadcast = multiInstanceInvalidationService.f22384c.beginBroadcast();
            for (int i11 = 0; i11 < beginBroadcast; i11++) {
                try {
                    Object broadcastCookie = multiInstanceInvalidationService.f22384c.getBroadcastCookie(i11);
                    Intrinsics.b(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                    Integer num = (Integer) broadcastCookie;
                    int intValue = num.intValue();
                    String str2 = (String) multiInstanceInvalidationService.f22383b.get(num);
                    if (i10 != intValue && Intrinsics.areEqual(str, str2)) {
                        try {
                            ((InterfaceC1401f) multiInstanceInvalidationService.f22384c.getBroadcastItem(i11)).j(tables);
                            Unit unit = Unit.INSTANCE;
                        } catch (RemoteException e10) {
                            Log.w("ROOM", "Error invoking a remote callback", e10);
                        }
                    }
                } catch (Throwable th2) {
                    multiInstanceInvalidationService.f22384c.finishBroadcast();
                    throw th2;
                }
            }
            multiInstanceInvalidationService.f22384c.finishBroadcast();
            Unit unit2 = Unit.INSTANCE;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // androidx.room.InterfaceC1403h
    public final int g0(InterfaceC1401f callback, String str) {
        Intrinsics.d(callback, "callback");
        int i10 = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f22499a;
        synchronized (multiInstanceInvalidationService.f22384c) {
            try {
                int i11 = multiInstanceInvalidationService.f22382a + 1;
                multiInstanceInvalidationService.f22382a = i11;
                if (multiInstanceInvalidationService.f22384c.register(callback, Integer.valueOf(i11))) {
                    multiInstanceInvalidationService.f22383b.put(Integer.valueOf(i11), str);
                    i10 = i11;
                } else {
                    multiInstanceInvalidationService.f22382a--;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        String str = InterfaceC1403h.f22468j;
        if (i10 >= 1 && i10 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i10 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        InterfaceC1401f interfaceC1401f = null;
        InterfaceC1401f interfaceC1401f2 = null;
        if (i10 == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(InterfaceC1401f.f22466i);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC1401f)) {
                    C1400e c1400e = new C1400e();
                    c1400e.f22465a = readStrongBinder;
                    interfaceC1401f = c1400e;
                } else {
                    interfaceC1401f = (InterfaceC1401f) queryLocalInterface;
                }
            }
            int g02 = g0(interfaceC1401f, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(g02);
            return true;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            S(parcel.readInt(), parcel.createStringArray());
            return true;
        }
        IBinder readStrongBinder2 = parcel.readStrongBinder();
        if (readStrongBinder2 != null) {
            IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface(InterfaceC1401f.f22466i);
            if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof InterfaceC1401f)) {
                C1400e c1400e2 = new C1400e();
                c1400e2.f22465a = readStrongBinder2;
                interfaceC1401f2 = c1400e2;
            } else {
                interfaceC1401f2 = (InterfaceC1401f) queryLocalInterface2;
            }
        }
        C0(interfaceC1401f2, parcel.readInt());
        parcel2.writeNoException();
        return true;
    }
}
