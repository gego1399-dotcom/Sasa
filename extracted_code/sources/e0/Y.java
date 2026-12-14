package e0;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class Y extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43491c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f43492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f43493e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(InterfaceC4837r interfaceC4837r, float f6, long j10, int i10) {
        super(2);
        this.f43491c = interfaceC4837r;
        this.f43492d = f6;
        this.f43493e = j10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int t9 = C3474b.t(49);
        AbstractC3106f1.c(this.f43491c, this.f43492d, this.f43493e, (InterfaceC3500o) obj, t9);
        return Unit.INSTANCE;
    }
}
