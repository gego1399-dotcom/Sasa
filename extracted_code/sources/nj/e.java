package nj;

import dc.RunnableC2926o0;
import mj.InterfaceC4326a;
import uj.C4979a;

/* loaded from: classes4.dex */
public final class e implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53124a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53125b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f53126c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f53127d;

    public /* synthetic */ e(int i10, Object obj, Object obj2, Object[] objArr) {
        this.f53124a = i10;
        this.f53126c = obj;
        this.f53127d = objArr;
        this.f53125b = obj2;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        switch (this.f53124a) {
            case 0:
                k kVar = (k) this.f53126c;
                InterfaceC4326a[] interfaceC4326aArr = (InterfaceC4326a[]) this.f53127d;
                kVar.b("upgrade", interfaceC4326aArr[0]);
                kVar.b("upgradeError", interfaceC4326aArr[0]);
                ((d) this.f53125b).run();
                break;
            case 1:
                if (!((d) this.f53127d).f53123b.f53148e) {
                    ((d) this.f53125b).run();
                    break;
                } else {
                    ((RunnableC2926o0) this.f53126c).run();
                    break;
                }
            default:
                n[] nVarArr = (n[]) this.f53125b;
                boolean[] zArr = (boolean[]) this.f53126c;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ((Runnable[]) this.f53127d)[0].run();
                    n nVar = nVarArr[0];
                    nVar.getClass();
                    C4979a.a(new l(nVar, 1));
                    nVarArr[0] = null;
                    break;
                }
                break;
        }
    }

    public e(d dVar, RunnableC2926o0 runnableC2926o0, d dVar2) {
        this.f53124a = 1;
        this.f53127d = dVar;
        this.f53126c = runnableC2926o0;
        this.f53125b = dVar2;
    }
}
