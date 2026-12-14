package u1;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;

/* renamed from: u1.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4901g extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f55320c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f55321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f55322e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C4557b f55323f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f55324g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f55325h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4901g(u uVar, Function0 function0, v vVar, C4557b c4557b, int i10, int i11) {
        super(2);
        this.f55320c = uVar;
        this.f55321d = function0;
        this.f55322e = vVar;
        this.f55323f = c4557b;
        this.f55324g = i10;
        this.f55325h = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        h.a(this.f55320c, this.f55321d, this.f55322e, this.f55323f, (InterfaceC3500o) obj, C3474b.t(this.f55324g | 1), this.f55325h);
        return Unit.INSTANCE;
    }
}
