package e0;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.InterfaceC4837r;

/* renamed from: e0.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3099d0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f43556c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43557d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f43558e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C3096c0 f43559f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C4557b f43560g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f43561h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f43562i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3099d0(Function0 function0, InterfaceC4837r interfaceC4837r, boolean z5, C3096c0 c3096c0, C4557b c4557b, int i10, int i11) {
        super(2);
        this.f43556c = function0;
        this.f43557d = interfaceC4837r;
        this.f43558e = z5;
        this.f43559f = c3096c0;
        this.f43560g = c4557b;
        this.f43561h = i10;
        this.f43562i = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        AbstractC3106f1.d(this.f43556c, this.f43557d, this.f43558e, this.f43559f, this.f43560g, (InterfaceC3500o) obj, C3474b.t(this.f43561h | 1), this.f43562i);
        return Unit.INSTANCE;
    }
}
