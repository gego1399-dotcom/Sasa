package r9;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import b.C1423c;
import kotlin.jvm.internal.Intrinsics;
import rk.C4745q;
import v.BinderC5010b;

/* renamed from: r9.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4709g extends v.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54541a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f54542b;

    public /* synthetic */ C4709g(int i10, Object obj) {
        this.f54541a = i10;
        this.f54542b = obj;
    }

    private final void a(ComponentName componentName) {
    }

    @Override // v.l
    public final void onCustomTabsServiceConnected(ComponentName name, v.h hVar) {
        switch (this.f54541a) {
            case 0:
                Intrinsics.d(name, "name");
                C4711i c4711i = (C4711i) this.f54542b;
                hVar.g();
                c4711i.f54545b = hVar.f(c4711i.f54550g);
                BinderC5010b binderC5010b = new BinderC5010b(c4711i.f54551h);
                C4745q c4745q = null;
                try {
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", null);
                    if (((C1423c) hVar.f56526a).G0(binderC5010b, bundle)) {
                        c4745q = new C4745q(binderC5010b, hVar.f56527b, 3);
                    }
                } catch (RemoteException unused) {
                }
                c4711i.f54546c = c4745q;
                break;
            default:
                hVar.g();
                ((Context) this.f54542b).unbindService(this);
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f54541a) {
            case 0:
                C4711i c4711i = (C4711i) this.f54542b;
                c4711i.f54545b = null;
                c4711i.f54546c = null;
                c4711i.f54547d = null;
                c4711i.f54548e = false;
                c4711i.f54549f = null;
                break;
        }
    }
}
