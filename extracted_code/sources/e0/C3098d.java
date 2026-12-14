package e0;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.InterfaceC4837r;

/* renamed from: e0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3098d extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4557b f43550c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f43551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43552e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f43553f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3114i0 f43554g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ I.b0 f43555h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3098d(C4557b c4557b, Function0 function0, InterfaceC4837r interfaceC4837r, boolean z5, C3114i0 c3114i0, I.b0 b0Var, int i10) {
        super(2);
        this.f43550c = c4557b;
        this.f43551d = function0;
        this.f43552e = interfaceC4837r;
        this.f43553f = z5;
        this.f43554g = c3114i0;
        this.f43555h = b0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int t9 = C3474b.t(12582919);
        AbstractC3101e.b(this.f43550c, this.f43551d, this.f43552e, this.f43553f, this.f43554g, this.f43555h, (InterfaceC3500o) obj, t9);
        return Unit.INSTANCE;
    }
}
