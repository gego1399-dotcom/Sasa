package e0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: e0.l0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3123l0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43668c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f43670e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3123l0(int i10, Q0.b0 b0Var, int i11) {
        super(1);
        this.f43668c = i10;
        this.f43669d = b0Var;
        this.f43670e = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Q0.a0.f((Q0.a0) obj, this.f43669d, Mj.a.R((this.f43668c - r0.f12597a) / 2.0f), Mj.a.R((this.f43670e - r0.f12598b) / 2.0f));
        return Unit.INSTANCE;
    }
}
