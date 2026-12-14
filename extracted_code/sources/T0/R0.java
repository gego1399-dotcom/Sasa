package T0;

import a1.C1111k;
import a1.C1117q;
import java.util.List;
import y.AbstractC5271n;
import y.C5243A;

/* loaded from: classes3.dex */
public final class R0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1111k f15311a;

    /* renamed from: b, reason: collision with root package name */
    public final C5243A f15312b;

    public R0(C1117q c1117q, AbstractC5271n abstractC5271n) {
        this.f15311a = c1117q.f19669d;
        this.f15312b = new C5243A(C1117q.j(4, c1117q).size());
        List j10 = C1117q.j(4, c1117q);
        int size = j10.size();
        for (int i10 = 0; i10 < size; i10++) {
            C1117q c1117q2 = (C1117q) j10.get(i10);
            if (abstractC5271n.a(c1117q2.f19672g)) {
                this.f15312b.a(c1117q2.f19672g);
            }
        }
    }
}
