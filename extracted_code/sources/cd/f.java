package cd;

import android.os.IBinder;
import android.os.RemoteException;
import ed.C3199b;
import ed.y;
import java.util.ArrayList;
import java.util.Iterator;
import tc.C4874j;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements IBinder.DeathRecipient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23696a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23697b;

    public /* synthetic */ f(int i10, Object obj) {
        this.f23696a = i10;
        this.f23697b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        switch (this.f23696a) {
            case 0:
                h hVar = (h) this.f23697b;
                String str = hVar.f23702c;
                D2.a aVar = hVar.f23701b;
                aVar.w("reportBinderDeath", new Object[0]);
                if (hVar.f23708i.get() != null) {
                    throw new ClassCastException();
                }
                aVar.w("%s : Binder has died.", str);
                ArrayList arrayList = hVar.f23703d;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    RemoteException remoteException = new RemoteException(String.valueOf(str).concat(" : Binder has died."));
                    C4874j c4874j = eVar.f23695a;
                    if (c4874j != null) {
                        c4874j.c(remoteException);
                    }
                }
                arrayList.clear();
                hVar.b();
                return;
            default:
                C3199b c3199b = (C3199b) this.f23697b;
                c3199b.f44025b.b("reportBinderDeath", new Object[0]);
                if (c3199b.f44033j.get() != null) {
                    throw new ClassCastException();
                }
                c3199b.f44025b.b("%s : Binder has died.", c3199b.f44026c);
                Iterator it2 = c3199b.f44027d.iterator();
                while (it2.hasNext()) {
                    ((y) it2.next()).a(new RemoteException(String.valueOf(c3199b.f44026c).concat(" : Binder has died.")));
                }
                c3199b.f44027d.clear();
                synchronized (c3199b.f44029f) {
                    c3199b.d();
                }
                return;
        }
    }
}
