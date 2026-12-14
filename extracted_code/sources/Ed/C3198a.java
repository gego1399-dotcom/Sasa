package ed;

import androidx.room.ServiceConnectionC1409n;

/* renamed from: ed.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3198a extends y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f44021b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44022c;

    public /* synthetic */ C3198a(int i10, Object obj) {
        this.f44021b = i10;
        this.f44022c = obj;
    }

    @Override // ed.y
    public final void b() {
        switch (this.f44021b) {
            case 0:
                C3199b c3199b = (C3199b) ((ServiceConnectionC1409n) this.f44022c).f22486b;
                c3199b.f44025b.b("unlinkToDeath", new Object[0]);
                c3199b.n.asBinder().unlinkToDeath(c3199b.f44034k, 0);
                c3199b.n = null;
                c3199b.f44030g = false;
                return;
            default:
                synchronized (((C3199b) this.f44022c).f44029f) {
                    try {
                        if (((C3199b) this.f44022c).f44035l.get() > 0 && ((C3199b) this.f44022c).f44035l.decrementAndGet() > 0) {
                            ((C3199b) this.f44022c).f44025b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        C3199b c3199b2 = (C3199b) this.f44022c;
                        if (c3199b2.n != null) {
                            c3199b2.f44025b.b("Unbind from service.", new Object[0]);
                            C3199b c3199b3 = (C3199b) this.f44022c;
                            c3199b3.f44024a.unbindService(c3199b3.m);
                            C3199b c3199b4 = (C3199b) this.f44022c;
                            c3199b4.f44030g = false;
                            c3199b4.n = null;
                            c3199b4.m = null;
                        }
                        ((C3199b) this.f44022c).d();
                        return;
                    } finally {
                    }
                }
        }
    }
}
