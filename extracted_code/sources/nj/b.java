package nj;

import mj.InterfaceC4326a;

/* loaded from: classes4.dex */
public final class b implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53113a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f53114b;

    public /* synthetic */ b(i iVar, int i10) {
        this.f53113a = i10;
        this.f53114b = iVar;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        switch (this.f53113a) {
            case 0:
                this.f53114b.call("transport closed");
                break;
            default:
                this.f53114b.call("socket closed");
                break;
        }
    }
}
