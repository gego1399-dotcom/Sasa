package o2;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import io.sentry.android.core.D0;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: o2.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class BinderC4487l extends Binder implements Xl.a {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f53368a;

    /* renamed from: b, reason: collision with root package name */
    public final Ch.d f53369b;

    public BinderC4487l(Executor executor, Ch.d dVar) {
        attachInterface(this, Xl.a.f18503c);
        this.f53368a = executor;
        this.f53369b = dVar;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        long clearCallingIdentity;
        String str = Xl.a.f18503c;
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
        Executor executor = this.f53368a;
        if (i10 == 1) {
            parcel.readInt();
            int readInt = parcel.readInt();
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            String readString3 = parcel.readString();
            clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                try {
                    executor.execute(new RunnableC4486k(this, readInt, readString, readString2, readInt2, readInt3, readString3));
                } catch (Throwable th2) {
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                    throw th2;
                }
            } catch (RejectedExecutionException e10) {
                Log.e("IsolateUsableState", "Console message dropped", e10);
            }
            parcel2.writeNoException();
        } else {
            if (i10 != 2) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            parcel.readInt();
            clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                try {
                    Ch.d dVar = this.f53369b;
                    Objects.requireNonNull(dVar);
                    executor.execute(new D0(9, dVar));
                } catch (RejectedExecutionException e11) {
                    Log.e("IsolateUsableState", "Console clear dropped", e11);
                }
                Binder.restoreCallingIdentity(clearCallingIdentity);
                parcel2.writeNoException();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
        return true;
    }
}
