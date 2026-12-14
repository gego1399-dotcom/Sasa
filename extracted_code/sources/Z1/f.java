package z1;

import java.util.Iterator;

/* loaded from: classes3.dex */
public class f extends e {
    public int m;

    public f(l lVar) {
        super(lVar);
        if (lVar instanceof i) {
            this.f58689e = 2;
        } else {
            this.f58689e = 3;
        }
    }

    @Override // z1.e
    public final void d(int i10) {
        if (this.f58694j) {
            return;
        }
        this.f58694j = true;
        this.f58691g = i10;
        Iterator it = this.f58695k.iterator();
        while (it.hasNext()) {
            InterfaceC5371d interfaceC5371d = (InterfaceC5371d) it.next();
            interfaceC5371d.a(interfaceC5371d);
        }
    }
}
