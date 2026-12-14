package t1;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class k extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f55057c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f55058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f55059e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f55060f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f55061g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Function1 function1, InterfaceC4837r interfaceC4837r, Function1 function12, int i10, int i11) {
        super(2);
        this.f55057c = function1;
        this.f55058d = interfaceC4837r;
        this.f55059e = function12;
        this.f55060f = i10;
        this.f55061g = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        androidx.compose.ui.viewinterop.a.a(this.f55057c, this.f55058d, this.f55059e, (InterfaceC3500o) obj, C3474b.t(this.f55060f | 1), this.f55061g);
        return Unit.INSTANCE;
    }
}
