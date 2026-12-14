package I;

import java.util.List;
import q1.C4631c;

/* renamed from: I.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0470m implements Q0.M {

    /* renamed from: b, reason: collision with root package name */
    public static final C0470m f6841b = new C0470m(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C0470m f6842c = new C0470m(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6843a;

    public /* synthetic */ C0470m(int i10) {
        this.f6843a = i10;
    }

    @Override // Q0.M
    public final Q0.N f(Q0.O o3, List list, long j10) {
        switch (this.f6843a) {
            case 0:
                return o3.Q(C4631c.j(j10), C4631c.i(j10), kotlin.collections.t.f50853a, new F.Z(8));
            default:
                return o3.Q(C4631c.f(j10) ? C4631c.h(j10) : 0, C4631c.e(j10) ? C4631c.g(j10) : 0, kotlin.collections.t.f50853a, new F.Z(16));
        }
    }
}
