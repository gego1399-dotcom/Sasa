package mi;

import I2.C0501t;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class G0 extends AbstractC4288g0 {
    @Override // mi.AbstractC4288g0
    public final void a(View view, List list) {
        if (list.isEmpty()) {
            C4315u0 c4315u0 = new C4315u0(4);
            WeakHashMap weakHashMap = R1.W.f13115a;
            R1.N.c(view, c4315u0);
            return;
        }
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            switch (((g1) it.next()).ordinal()) {
                case 0:
                    i10 |= 519;
                    break;
                case 1:
                    i10 |= 128;
                    break;
                case 2:
                    i10 |= 4;
                    break;
                case 3:
                    i10 |= 8;
                    break;
                case 4:
                    i10 |= 32;
                    break;
                case 5:
                    i10 |= 2;
                    break;
                case 6:
                    i10 |= 1;
                    break;
                case 7:
                    i10 |= 16;
                    break;
                case 8:
                    i10 |= 64;
                    break;
            }
        }
        C0501t c0501t = new C0501t(i10, 2);
        WeakHashMap weakHashMap2 = R1.W.f13115a;
        R1.N.c(view, c0501t);
    }
}
