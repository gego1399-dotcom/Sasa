package z3;

import P4.y;
import java.util.ArrayList;
import z2.InterfaceC5374C;

/* loaded from: classes3.dex */
public final class b implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f58982a;

    public b(ArrayList arrayList) {
        this.f58982a = arrayList;
        boolean z5 = false;
        if (!arrayList.isEmpty()) {
            long j10 = ((C5400a) arrayList.get(0)).f58980b;
            int i10 = 1;
            while (true) {
                if (i10 >= arrayList.size()) {
                    break;
                }
                if (((C5400a) arrayList.get(i10)).f58979a < j10) {
                    z5 = true;
                    break;
                } else {
                    j10 = ((C5400a) arrayList.get(i10)).f58980b;
                    i10++;
                }
            }
        }
        y.k(!z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return this.f58982a.equals(((b) obj).f58982a);
    }

    public final int hashCode() {
        return this.f58982a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.f58982a;
    }
}
