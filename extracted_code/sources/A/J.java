package A;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class J extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f49d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J(Q0.b0 b0Var, int i10) {
        super(1);
        this.f48c = i10;
        this.f49d = b0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f48c) {
            case 0:
                Q0.a0.f((Q0.a0) obj, this.f49d, 0, 0);
                break;
            case 1:
                Q0.a0.f((Q0.a0) obj, this.f49d, 0, 0);
                break;
            case 2:
                Q0.a0.f((Q0.a0) obj, this.f49d, 0, 0);
                break;
            case 3:
                Q0.a0.j((Q0.a0) obj, this.f49d, 0, 0);
                break;
            case 4:
                Q0.a0.f((Q0.a0) obj, this.f49d, 0, 0);
                break;
            case 5:
                Q0.a0.i((Q0.a0) obj, this.f49d, 0, 0);
                break;
            default:
                Q0.a0.i((Q0.a0) obj, this.f49d, 0, 0);
                break;
        }
        return Unit.INSTANCE;
    }
}
