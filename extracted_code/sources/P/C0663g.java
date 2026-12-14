package P;

import java.util.ArrayList;
import java.util.List;
import q1.C4631c;

/* renamed from: P.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0663g implements Q0.M {

    /* renamed from: b, reason: collision with root package name */
    public static final C0663g f11818b = new C0663g(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C0663g f11819c = new C0663g(1);

    /* renamed from: d, reason: collision with root package name */
    public static final Mi.c f11820d = new Mi.c(6);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11821a;

    public /* synthetic */ C0663g(int i10) {
        this.f11821a = i10;
    }

    @Override // Q0.M
    public final Q0.N f(Q0.O o3, List list, long j10) {
        switch (this.f11821a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(((Q0.L) list.get(i10)).L(j10));
                }
                return o3.Q(C4631c.h(j10), C4631c.g(j10), kotlin.collections.t.f50853a, new C0661f(0, arrayList));
            default:
                return o3.Q(C4631c.h(j10), C4631c.g(j10), kotlin.collections.t.f50853a, f11820d);
        }
    }
}
