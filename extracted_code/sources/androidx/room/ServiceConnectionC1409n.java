package androidx.room;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import bd.C1516b;
import ed.C3198a;
import ed.C3199b;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ServiceConnectionC1409n implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22485a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22486b;

    public /* synthetic */ ServiceConnectionC1409n(int i10, Object obj) {
        this.f22485a = i10;
        this.f22486b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [androidx.room.h] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder service) {
        C1402g c1402g;
        int i10 = this.f22485a;
        Object obj = this.f22486b;
        switch (i10) {
            case 0:
                Intrinsics.d(name, "name");
                Intrinsics.d(service, "service");
                C1410o c1410o = (C1410o) obj;
                int i11 = BinderC1411p.f22498b;
                IInterface queryLocalInterface = service.queryLocalInterface(InterfaceC1403h.f22468j);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC1403h)) {
                    C1402g c1402g2 = new C1402g();
                    c1402g2.f22467a = service;
                    c1402g = c1402g2;
                } else {
                    c1402g = (InterfaceC1403h) queryLocalInterface;
                }
                c1410o.f22493g = c1402g;
                try {
                    c1410o.f22488b = c1402g.g0((BinderC1408m) c1410o.f22496j, (String) c1410o.f22489c);
                    break;
                } catch (RemoteException e10) {
                    Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
                    return;
                }
                break;
            case 1:
                cd.h hVar = (cd.h) obj;
                hVar.f23701b.w("ServiceConnectionImpl.onServiceConnected(%s)", name);
                hVar.a().post(new C1516b(this, service));
                break;
            default:
                C3199b c3199b = (C3199b) obj;
                c3199b.f44025b.b("ServiceConnectionImpl.onServiceConnected(%s)", name);
                c3199b.a().post(new Zc.m(this, service));
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        switch (this.f22485a) {
            case 0:
                Intrinsics.d(name, "name");
                ((C1410o) this.f22486b).f22493g = null;
                break;
            case 1:
                cd.h hVar = (cd.h) this.f22486b;
                hVar.f23701b.w("ServiceConnectionImpl.onServiceDisconnected(%s)", name);
                hVar.a().post(new cd.g(1, this));
                break;
            default:
                C3199b c3199b = (C3199b) this.f22486b;
                c3199b.f44025b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", name);
                c3199b.a().post(new C3198a(0, this));
                break;
        }
    }
}
