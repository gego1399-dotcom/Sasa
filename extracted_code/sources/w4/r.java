package W4;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4643a;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17608a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f17609b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f17610c;

    public /* synthetic */ r(u uVar, o oVar, int i10) {
        this.f17608a = i10;
        this.f17609b = uVar;
        this.f17610c = oVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC4643a _connection = (InterfaceC4643a) obj;
        switch (this.f17608a) {
            case 0:
                Intrinsics.d(_connection, "_connection");
                this.f17609b.f17615b.insert(_connection, this.f17610c);
                break;
            default:
                Intrinsics.d(_connection, "_connection");
                this.f17609b.f17616c.handle(_connection, this.f17610c);
                break;
        }
        return Unit.INSTANCE;
    }
}
