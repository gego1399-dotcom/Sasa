package A;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import y.C5252J;

/* renamed from: A.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0044m extends Lambda implements Kj.n {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnapshotStateList f156c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0055y f158e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C4557b f159f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0044m(SnapshotStateList snapshotStateList, Object obj, C0055y c0055y, C4557b c4557b) {
        super(3);
        this.f156c = snapshotStateList;
        this.f157d = obj;
        this.f158e = c0055y;
        this.f159f = c4557b;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        M m = (M) obj;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= (intValue & 8) == 0 ? ((C3507s) interfaceC3500o).f(m) : ((C3507s) interfaceC3500o).h(m) ? 4 : 2;
        }
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 19) != 18)) {
            SnapshotStateList snapshotStateList = this.f156c;
            boolean f6 = c3507s.f(snapshotStateList);
            Object obj4 = this.f157d;
            boolean h6 = f6 | c3507s.h(obj4);
            C0055y c0055y = this.f158e;
            boolean h10 = h6 | c3507s.h(c0055y);
            Object K5 = c3507s.K();
            h0.W w6 = C3498n.f45850a;
            if (h10 || K5 == w6) {
                K5 = new C0043l(snapshotStateList, obj4, c0055y, 0);
                c3507s.g0(K5);
            }
            C3474b.d(m, (Function1) K5, c3507s);
            C5252J c5252j = c0055y.f222d;
            Intrinsics.b(m, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
            c5252j.m(obj4, ((N) m).f59a);
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = new C0050t();
                c3507s.g0(K9);
            }
            this.f159f.invoke((C0050t) K9, obj4, c3507s, 0);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
