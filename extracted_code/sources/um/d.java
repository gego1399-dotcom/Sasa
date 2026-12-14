package um;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public org.mp4parser.support.d f56483a = org.mp4parser.support.d.f53704j;

    /* renamed from: b, reason: collision with root package name */
    public LinkedList f56484b = new LinkedList();

    public final void a(h hVar) {
        h hVar2;
        long j10 = hVar.o1().f56502i;
        Iterator it = this.f56484b.iterator();
        while (true) {
            if (it.hasNext()) {
                hVar2 = (h) it.next();
                if (hVar2.o1().f56502i == j10) {
                    break;
                }
            } else {
                hVar2 = null;
                break;
            }
        }
        if (hVar2 != null) {
            i o12 = hVar.o1();
            long j11 = 0;
            for (h hVar3 : this.f56484b) {
                if (j11 < hVar3.o1().f56502i) {
                    j11 = hVar3.o1().f56502i;
                }
            }
            o12.f56502i = j11 + 1;
        }
        this.f56484b.add(hVar);
    }

    public final String toString() {
        String str = "Movie{ ";
        for (h hVar : this.f56484b) {
            StringBuilder o3 = j0.f.o(str, "track_");
            o3.append(hVar.o1().f56502i);
            o3.append(" (");
            o3.append(hVar.getHandler());
            o3.append(") ");
            str = o3.toString();
        }
        return str + '}';
    }
}
