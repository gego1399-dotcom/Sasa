package v;

import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import b.C1423c;
import b.InterfaceC1425e;
import java.util.List;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final Object f56545a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1425e f56546b;

    /* renamed from: c, reason: collision with root package name */
    public final g f56547c;

    /* renamed from: d, reason: collision with root package name */
    public final ComponentName f56548d;

    public o(InterfaceC1425e interfaceC1425e, g gVar, ComponentName componentName) {
        this.f56546b = interfaceC1425e;
        this.f56547c = gVar;
        this.f56548d = componentName;
    }

    public final Bundle a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        return bundle2;
    }

    public final boolean b(Bundle bundle) {
        Bundle a2 = a(bundle);
        try {
            return ((C1423c) this.f56546b).E0(this.f56547c, a2);
        } catch (SecurityException e10) {
            throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e10);
        }
    }

    public final boolean c(Uri uri, Bundle bundle, List list) {
        Bundle a2 = a(bundle);
        try {
            return ((C1423c) this.f56546b).F0(this.f56547c, uri, a2, list);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
