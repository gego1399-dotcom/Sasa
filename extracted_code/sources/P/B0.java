package P;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import q1.AbstractC4632d;
import q1.C4631c;
import u1.C4896b;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class B0 implements Q0.M {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11601a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11602b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11603c;

    public /* synthetic */ B0(int i10, Object obj, Object obj2) {
        this.f11601a = i10;
        this.f11602b = obj;
        this.f11603c = obj2;
    }

    @Override // Q0.M
    public final Q0.N f(Q0.O o3, List list, long j10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Pair pair;
        switch (this.f11601a) {
            case 0:
                ArrayList arrayList3 = new ArrayList(list.size());
                List list2 = list;
                int size = list2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = list.get(i10);
                    if (!(((Q0.L) obj).j() instanceof C0)) {
                        arrayList3.add(obj);
                    }
                }
                List list3 = (List) ((Function0) this.f11603c).invoke();
                if (list3 != null) {
                    ArrayList arrayList4 = new ArrayList(list3.size());
                    int size2 = list3.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        C5365c c5365c = (C5365c) list3.get(i11);
                        if (c5365c != null) {
                            float f6 = c5365c.f58661b;
                            float f10 = c5365c.f58660a;
                            arrayList2 = arrayList4;
                            pair = new Pair(((Q0.L) arrayList3.get(i11)).L(AbstractC4632d.b((int) Math.floor(c5365c.f58662c - f10), (int) Math.floor(c5365c.f58663d - f6), 5)), new q1.n((Math.round(f6) & 4294967295L) | (Math.round(f10) << 32)));
                        } else {
                            arrayList2 = arrayList4;
                            pair = null;
                        }
                        ArrayList arrayList5 = arrayList2;
                        if (pair != null) {
                            arrayList5.add(pair);
                        }
                        i11++;
                        arrayList4 = arrayList5;
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = null;
                }
                ArrayList arrayList6 = new ArrayList(list.size());
                int size3 = list2.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    Object obj2 = list.get(i12);
                    if (((Q0.L) obj2).j() instanceof C0) {
                        arrayList6.add(obj2);
                    }
                }
                return o3.Q(C4631c.h(j10), C4631c.g(j10), kotlin.collections.t.f50853a, new B.M(26, arrayList, W.n(arrayList6, (Function0) this.f11602b)));
            default:
                ((u1.r) this.f11602b).setParentLayoutDirection((q1.t) this.f11603c);
                return o3.Q(0, 0, kotlin.collections.t.f50853a, C4896b.f55306f);
        }
    }
}
