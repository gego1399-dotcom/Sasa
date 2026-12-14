package e0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class B0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43130c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f43131d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f43132e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B0(t1 t1Var, Function0 function0, int i10) {
        super(1);
        this.f43130c = i10;
        this.f43131d = t1Var;
        this.f43132e = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f43130c) {
            case 0:
                if (!this.f43131d.c()) {
                    this.f43132e.invoke();
                }
                break;
            default:
                if (!this.f43131d.c()) {
                    this.f43132e.invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
