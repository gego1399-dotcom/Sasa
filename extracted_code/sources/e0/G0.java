package e0;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class G0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f43224c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f43225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f43226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f43227f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(long j10, Function0 function0, boolean z5, int i10) {
        super(2);
        this.f43224c = j10;
        this.f43225d = function0;
        this.f43226e = z5;
        this.f43227f = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        I0.c(this.f43224c, this.f43225d, this.f43226e, (InterfaceC3500o) obj, C3474b.t(this.f43227f | 1));
        return Unit.INSTANCE;
    }
}
