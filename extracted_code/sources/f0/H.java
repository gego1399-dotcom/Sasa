package f0;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class H extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f44302c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f44303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f44304e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(int i10, long j10, Function2 function2) {
        super(2);
        this.f44302c = j10;
        this.f44303d = function2;
        this.f44304e = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int t9 = C3474b.t(this.f44304e | 1);
        K.c(this.f44302c, this.f44303d, (InterfaceC3500o) obj, t9);
        return Unit.INSTANCE;
    }
}
