package e0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class r1 extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f43738c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4633e f43739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f43740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f43741f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(boolean z5, InterfaceC4633e interfaceC4633e, u1 u1Var, Function1 function1) {
        super(0);
        this.f43738c = z5;
        this.f43739d = interfaceC4633e;
        this.f43740e = u1Var;
        this.f43741f = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new t1(this.f43738c, this.f43739d, this.f43740e, this.f43741f);
    }
}
