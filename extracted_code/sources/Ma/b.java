package Ma;

import android.net.nsd.NsdManager;
import java.util.HashMap;
import java.util.HashSet;
import ya.o;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f10242a = new HashMap();

    public static final void a(String str) {
        HashMap hashMap = f10242a;
        NsdManager.RegistrationListener registrationListener = (NsdManager.RegistrationListener) hashMap.get(str);
        if (registrationListener != null) {
            Object systemService = o.a().getSystemService("servicediscovery");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");
            }
            try {
                ((NsdManager) systemService).unregisterService(registrationListener);
            } catch (IllegalArgumentException unused) {
                HashSet hashSet = o.f58431a;
            }
            hashMap.remove(str);
        }
    }
}
