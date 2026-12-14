package A;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class I extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f40c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f41d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f42e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f43f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f44g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C4557b f45h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f46i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f47j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(boolean z5, InterfaceC4837r interfaceC4837r, e0 e0Var, f0 f0Var, String str, C4557b c4557b, int i10, int i11) {
        super(2);
        this.f40c = z5;
        this.f41d = interfaceC4837r;
        this.f42e = e0Var;
        this.f43f = f0Var;
        this.f44g = str;
        this.f45h = c4557b;
        this.f46i = i10;
        this.f47j = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        androidx.compose.animation.b.d(this.f40c, this.f41d, this.f42e, this.f43f, this.f44g, this.f45h, (InterfaceC3500o) obj, C3474b.t(this.f46i | 1), this.f47j);
        return Unit.INSTANCE;
    }
}
