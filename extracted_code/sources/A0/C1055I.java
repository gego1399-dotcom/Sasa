package a0;

import P.C0661f;
import java.util.ArrayList;
import java.util.List;

/* renamed from: a0.I, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1055I implements Q0.M {

    /* renamed from: a, reason: collision with root package name */
    public static final C1055I f19440a = new C1055I();

    @Override // Q0.M
    public final Q0.N f(Q0.O o3, List list, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Q0.b0 L10 = ((Q0.L) list.get(i12)).L(j10);
            i10 = Math.max(i10, L10.f12597a);
            i11 = Math.max(i11, L10.f12598b);
            arrayList.add(L10);
        }
        return o3.Q(i10, i11, kotlin.collections.t.f50853a, new C0661f(1, arrayList));
    }
}
