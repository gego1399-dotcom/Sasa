package ok;

import Qk.Q;
import Y.i;
import ak.InterfaceC1173Q;
import ak.InterfaceC1188g;
import dc.C2914i0;
import gk.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import u1.r;
import u1.v;

/* renamed from: ok.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4537b extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53591c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f53592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f53593e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f53594f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f53595g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f53596h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4537b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i10) {
        super(0);
        this.f53591c = i10;
        this.f53592d = obj;
        this.f53593e = obj2;
        this.f53594f = obj3;
        this.f53595g = obj4;
        this.f53596h = obj5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f53591c) {
            case 0:
                i iVar = (i) ((C2914i0) this.f53592d).f42132d;
                InterfaceC1173Q interfaceC1173Q = (InterfaceC1173Q) this.f53593e;
                C4536a c4536a = (C4536a) this.f53594f;
                InterfaceC1188g j10 = ((Q) this.f53595g).j();
                return iVar.I0(interfaceC1173Q, C4536a.a(C4536a.a(c4536a, 0, false, null, j10 != null ? j10.m() : null, 31), 0, ((t) this.f53596h).d(), null, null, 59));
            default:
                ((r) this.f53592d).k((Function0) this.f53593e, (v) this.f53594f, (String) this.f53595g, (q1.t) this.f53596h);
                return Unit.INSTANCE;
        }
    }
}
