package kh;

import Na.C0612h;
import Na.InterfaceC0610f;
import Sh.p;
import android.content.Intent;

/* loaded from: classes.dex */
public final class c implements p {

    /* renamed from: a, reason: collision with root package name */
    public final C0612h f50708a;

    /* renamed from: b, reason: collision with root package name */
    public io.flutter.plugin.common.a f50709b;

    public c(C0612h c0612h) {
        this.f50708a = c0612h;
    }

    @Override // Sh.p
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        InterfaceC0610f interfaceC0610f;
        InterfaceC0610f interfaceC0610f2 = (InterfaceC0610f) this.f50708a.f10664a.get(Integer.valueOf(i10));
        if (interfaceC0610f2 != null) {
            interfaceC0610f2.a(i11, intent);
            return true;
        }
        synchronized (C0612h.f10662b) {
            interfaceC0610f = (InterfaceC0610f) C0612h.f10663c.get(Integer.valueOf(i10));
        }
        if (interfaceC0610f == null) {
            return false;
        }
        interfaceC0610f.a(i11, intent);
        return true;
    }
}
