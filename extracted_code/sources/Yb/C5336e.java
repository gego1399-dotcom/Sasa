package yb;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.auth.AbstractC2078q;
import com.google.android.gms.internal.auth.C;
import com.google.android.gms.internal.auth.InterfaceC2047a0;
import com.google.android.gms.internal.auth.S;
import java.io.IOException;

/* renamed from: yb.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5336e implements InterfaceC5337f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f58483a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f58484b;

    public /* synthetic */ C5336e(Object obj, Object obj2) {
        this.f58483a = obj;
        this.f58484b = obj2;
    }

    @Override // yb.InterfaceC5337f
    public Object a(IBinder iBinder) {
        IInterface c2;
        int i10 = S.f29382b;
        if (iBinder == null) {
            c2 = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.auth.IAuthManagerService");
            c2 = queryLocalInterface instanceof InterfaceC2047a0 ? (InterfaceC2047a0) queryLocalInterface : new C(iBinder, "com.google.android.auth.IAuthManagerService", 2);
        }
        String str = (String) this.f58483a;
        Bundle bundle = (Bundle) this.f58484b;
        C c4 = (C) c2;
        Parcel H02 = c4.H0();
        H02.writeString(str);
        AbstractC2078q.c(H02, bundle);
        Parcel I02 = c4.I0(2, H02);
        Bundle bundle2 = (Bundle) AbstractC2078q.a(I02, Bundle.CREATOR);
        I02.recycle();
        if (bundle2 == null) {
            AbstractC5333b.f58479c.w("Service call returned null.", new Object[0]);
            throw new IOException("Service unavailable.");
        }
        String string = bundle2.getString("Error");
        if (bundle2.getBoolean("booleanResult")) {
            return null;
        }
        throw new C5332a(string);
    }
}
