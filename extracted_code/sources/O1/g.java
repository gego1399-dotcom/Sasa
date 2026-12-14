package O1;

import java.util.ArrayList;
import y.U;

/* loaded from: classes3.dex */
public final class g implements Q1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11027a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11028b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f11027a = i10;
        this.f11028b = obj;
    }

    @Override // Q1.a
    public final void accept(Object obj) {
        switch (this.f11027a) {
            case 0:
                h hVar = (h) obj;
                if (hVar == null) {
                    hVar = new h(-3);
                }
                ((io.sentry.internal.debugmeta.b) this.f11028b).I(hVar);
                return;
            default:
                h hVar2 = (h) obj;
                synchronized (i.f11033c) {
                    try {
                        U u = i.f11034d;
                        ArrayList arrayList = (ArrayList) u.get((String) this.f11028b);
                        if (arrayList == null) {
                            return;
                        }
                        u.remove((String) this.f11028b);
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            ((Q1.a) arrayList.get(i10)).accept(hVar2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
