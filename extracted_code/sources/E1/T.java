package E1;

import android.app.Notification;
import android.os.Parcel;
import c.C1545a;

/* loaded from: classes3.dex */
public final class T implements X {

    /* renamed from: a, reason: collision with root package name */
    public final String f3654a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3655b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3656c;

    /* renamed from: d, reason: collision with root package name */
    public final Notification f3657d;

    public T(String str, int i10, String str2, Notification notification) {
        this.f3654a = str;
        this.f3655b = i10;
        this.f3656c = str2;
        this.f3657d = notification;
    }

    public final void a(c.c cVar) {
        String str = this.f3654a;
        int i10 = this.f3655b;
        String str2 = this.f3656c;
        Notification notification = this.f3657d;
        C1545a c1545a = (C1545a) cVar;
        c1545a.getClass();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(c.c.f23251o);
            obtain.writeString(str);
            obtain.writeInt(i10);
            obtain.writeString(str2);
            obtain.writeTypedObject(notification, 0);
            c1545a.f23249a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NotifyTask[packageName:");
        sb2.append(this.f3654a);
        sb2.append(", id:");
        sb2.append(this.f3655b);
        sb2.append(", tag:");
        return A.B.q(sb2, this.f3656c, "]");
    }
}
