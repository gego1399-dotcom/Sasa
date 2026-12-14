package cd;

import androidx.room.ServiceConnectionC1409n;

/* loaded from: classes3.dex */
public final class g extends e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23698b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23699c;

    public /* synthetic */ g(int i10, Object obj) {
        this.f23698b = i10;
        this.f23699c = obj;
    }

    @Override // cd.e
    public final void a() {
        switch (this.f23698b) {
            case 0:
                h hVar = (h) this.f23699c;
                if (hVar.m != null) {
                    hVar.f23701b.w("Unbind from service.", new Object[0]);
                    hVar.f23700a.unbindService(hVar.f23711l);
                    hVar.f23706g = false;
                    hVar.m = null;
                    hVar.f23711l = null;
                }
                hVar.b();
                break;
            default:
                h hVar2 = (h) ((ServiceConnectionC1409n) this.f23699c).f22486b;
                hVar2.f23701b.w("unlinkToDeath", new Object[0]);
                hVar2.m.asBinder().unlinkToDeath(hVar2.f23709j, 0);
                hVar2.m = null;
                hVar2.f23706g = false;
                break;
        }
    }
}
