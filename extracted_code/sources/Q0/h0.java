package Q0;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class h0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f12618c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f12619d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f12620e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12621f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(InterfaceC4837r interfaceC4837r, Function2 function2, int i10, int i11) {
        super(2);
        this.f12618c = interfaceC4837r;
        this.f12619d = function2;
        this.f12620e = i10;
        this.f12621f = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int t9 = C3474b.t(this.f12620e | 1);
        int i10 = this.f12621f;
        j0.b(this.f12618c, this.f12619d, (InterfaceC3500o) obj, t9, i10);
        return Unit.INSTANCE;
    }
}
