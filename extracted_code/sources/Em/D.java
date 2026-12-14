package Em;

import java.lang.reflect.Array;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class D extends e0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4329c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f4330d;

    public /* synthetic */ D(e0 e0Var, int i10) {
        this.f4329c = i10;
        this.f4330d = e0Var;
    }

    @Override // Em.e0
    public final void a(S s6, Object obj) {
        switch (this.f4329c) {
            case 0:
                Iterable iterable = (Iterable) obj;
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.f4330d.a(s6, it.next());
                    }
                    break;
                }
                break;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i10 = 0; i10 < length; i10++) {
                        this.f4330d.a(s6, Array.get(obj, i10));
                    }
                    break;
                }
                break;
        }
    }
}
