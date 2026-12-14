package W3;

import A.C0043l;
import A0.Q;
import D.C0248v;
import V3.C0983m;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import e0.AbstractC3106f1;
import e0.C3088B;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import q0.C4621d;
import q0.InterfaceC4620c;

/* loaded from: classes3.dex */
public final class k extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17482c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f17483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17484e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f17485f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f17486g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f17487h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Q q5, C3088B c3088b, e0.C c2, C0248v c0248v, C4557b c4557b, int i10) {
        super(2);
        this.f17483d = q5;
        this.f17484e = c3088b;
        this.f17485f = c2;
        this.f17486g = c0248v;
        this.f17487h = c4557b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f17482c) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Number) obj2).intValue();
                o oVar = (o) this.f17484e;
                C0983m c0983m = (C0983m) this.f17483d;
                if ((intValue & 3) == 2) {
                    C3507s c3507s = (C3507s) interfaceC3500o;
                    if (c3507s.z()) {
                        c3507s.Q();
                        break;
                    }
                }
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                boolean h6 = c3507s2.h(c0983m) | c3507s2.f(oVar);
                SnapshotStateList snapshotStateList = (SnapshotStateList) this.f17486g;
                Object K5 = c3507s2.K();
                if (h6 || K5 == C3498n.f45850a) {
                    K5 = new C0043l(snapshotStateList, c0983m, oVar, 3);
                    c3507s2.g0(K5);
                }
                C3474b.d(c0983m, (Function1) K5, c3507s2);
                Mj.a.d(c0983m, (InterfaceC4620c) this.f17485f, p0.h.d(-497631156, new Ck.b(4, (n) this.f17487h, c0983m), c3507s2), c3507s2, 384);
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC3106f1.f((Q) this.f17483d, (C3088B) this.f17484e, (e0.C) this.f17485f, (C0248v) this.f17486g, (C4557b) this.f17487h, (InterfaceC3500o) obj, C3474b.t(196615));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(C0983m c0983m, o oVar, C4621d c4621d, SnapshotStateList snapshotStateList, n nVar) {
        super(2);
        this.f17483d = c0983m;
        this.f17484e = oVar;
        this.f17485f = c4621d;
        this.f17486g = snapshotStateList;
        this.f17487h = nVar;
    }
}
