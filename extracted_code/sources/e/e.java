package E;

import Kj.n;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p0.C4557b;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final SnapshotStateList f3608a = new SnapshotStateList();

    public static void b(e eVar, Function2 function2, C4557b c4557b, Function0 function0, int i10) {
        if ((i10 & 8) != 0) {
            c4557b = null;
        }
        eVar.f3608a.add(new C4557b(true, 424163756, new d(function2, c4557b, function0)));
    }

    public final void a(c cVar, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1320309496);
        int i11 = (c3507s.f(cVar) ? 4 : 2) | i10 | (c3507s.f(this) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            SnapshotStateList snapshotStateList = this.f3608a;
            int size = snapshotStateList.size();
            for (int i12 = 0; i12 < size; i12++) {
                ((n) snapshotStateList.get(i12)).invoke(cVar, c3507s, Integer.valueOf(i11 & 14));
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Aj.b(this, cVar, i10, 2);
        }
    }
}
