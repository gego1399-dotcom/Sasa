package T2;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class t implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15636a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15637b;

    public /* synthetic */ t(int i10, Object obj) {
        this.f15636a = i10;
        this.f15637b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f15636a) {
            case 0:
                w wVar = (w) this.f15637b;
                return wVar.b(obj2) - wVar.b(obj);
            default:
                for (Function1 function1 : (Function1[]) this.f15637b) {
                    int D10 = P4.y.D((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
                    if (D10 != 0) {
                        return D10;
                    }
                }
                return 0;
        }
    }
}
