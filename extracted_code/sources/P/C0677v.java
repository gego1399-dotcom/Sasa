package P;

import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import z0.C5364b;

/* renamed from: P.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0677v implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11967a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f11968b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f11969c;

    public /* synthetic */ C0677v(InterfaceC3475b0 interfaceC3475b0, Function1 function1, int i10) {
        this.f11967a = i10;
        this.f11968b = interfaceC3475b0;
        this.f11969c = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f11967a) {
            case 0:
                d1.J j10 = (d1.J) obj;
                this.f11968b.setValue(j10);
                this.f11969c.invoke(j10);
                break;
            default:
                C5364b c5364b = (C5364b) obj;
                d1.J j11 = (d1.J) this.f11968b.getValue();
                if (j11 != null) {
                    this.f11969c.invoke(Integer.valueOf(j11.f41636b.g(c5364b.f58658a)));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
