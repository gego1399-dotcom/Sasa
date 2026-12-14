package Qk;

import B.C0128c;
import e0.C3134q0;
import e0.C3149y0;
import e0.DialogC3145w0;
import e0.J0;
import e0.t1;
import e0.u1;
import h0.H0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: Qk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0723d extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13024c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f13026e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f13027f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f13028g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0723d(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        super(0);
        this.f13024c = i10;
        this.f13025d = obj;
        this.f13026e = obj2;
        this.f13027f = obj3;
        this.f13028g = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f13024c) {
            case 0:
                break;
            case 1:
                dl.G g8 = (dl.G) this.f13026e;
                t1 t1Var = (t1) this.f13025d;
                if (((u1) ((H0) t1Var.f43756b.f44364g).getValue()) == u1.f43765b) {
                    f0.v d7 = t1Var.f43756b.d();
                    if (d7.f44399a.containsKey(u1.f43766c)) {
                        dl.J.x(g8, null, null, new C3134q0((C0128c) this.f13027f, null, 1), 3);
                        dl.J.x(g8, null, null, new C3149y0(t1Var, null, 0), 3);
                        break;
                    }
                }
                dl.J.x(g8, null, null, new C3149y0(t1Var, null, 1), 3).l(new com.shakebugs.shake.internal.F(1, (Function0) this.f13028g));
            case 2:
                ((DialogC3145w0) this.f13025d).c((Function0) this.f13026e, (J0) this.f13027f, (q1.t) this.f13028g);
                break;
            default:
                ((u1.p) this.f13025d).d((Function0) this.f13026e, (u1.o) this.f13027f, (q1.t) this.f13028g);
                break;
        }
        return Unit.INSTANCE;
    }
}
