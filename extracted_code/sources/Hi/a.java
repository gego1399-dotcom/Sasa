package Hi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final char f6647a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f6648b;

    public a(char c2, List exact, ArrayList arrayList) {
        Intrinsics.d(exact, "exact");
        this.f6647a = c2;
        this.f6648b = arrayList;
        a[] aVarArr = new a[256];
        for (int i10 = 0; i10 < 256; i10++) {
            Iterator it = this.f6648b.iterator();
            Object obj = null;
            boolean z5 = false;
            Object obj2 = null;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (((a) next).f6647a == i10) {
                        if (z5) {
                            break;
                        }
                        z5 = true;
                        obj2 = next;
                    }
                } else if (z5) {
                    obj = obj2;
                }
            }
            aVarArr[i10] = obj;
        }
    }
}
