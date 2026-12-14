package Ma;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a implements NsdManager.RegistrationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f10240a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10241b;

    public a(String str, String str2) {
        this.f10240a = str;
        this.f10241b = str2;
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onRegistrationFailed(NsdServiceInfo serviceInfo, int i10) {
        Intrinsics.d(serviceInfo, "serviceInfo");
        HashMap hashMap = b.f10242a;
        b.a(this.f10241b);
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceRegistered(NsdServiceInfo NsdServiceInfo) {
        Intrinsics.d(NsdServiceInfo, "NsdServiceInfo");
        if (Intrinsics.areEqual(this.f10240a, NsdServiceInfo.getServiceName())) {
            return;
        }
        HashMap hashMap = b.f10242a;
        b.a(this.f10241b);
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onServiceUnregistered(NsdServiceInfo serviceInfo) {
        Intrinsics.d(serviceInfo, "serviceInfo");
    }

    @Override // android.net.nsd.NsdManager.RegistrationListener
    public final void onUnregistrationFailed(NsdServiceInfo serviceInfo, int i10) {
        Intrinsics.d(serviceInfo, "serviceInfo");
    }
}
