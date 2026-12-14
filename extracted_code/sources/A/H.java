package A;

import e0.AbstractC3120k0;
import e0.C3114i0;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class H extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C4557b f33d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f34e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f35f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f36g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f37h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f38i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f39j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(C4557b c4557b, Function0 function0, InterfaceC4837r interfaceC4837r, boolean z5, C3114i0 c3114i0, I.b0 b0Var, int i10) {
        super(2);
        this.f33d = c4557b;
        this.f37h = function0;
        this.f34e = interfaceC4837r;
        this.f35f = z5;
        this.f38i = c3114i0;
        this.f39j = b0Var;
        this.f36g = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f32c) {
            case 0:
                ((Number) obj2).intValue();
                e0 e0Var = (e0) this.f37h;
                f0 f0Var = (f0) this.f38i;
                String str = (String) this.f39j;
                androidx.compose.animation.b.c(this.f35f, this.f34e, e0Var, f0Var, str, this.f33d, (InterfaceC3500o) obj, C3474b.t(196609), this.f36g);
                break;
            default:
                ((Number) obj2).intValue();
                Function0 function0 = (Function0) this.f37h;
                C3114i0 c3114i0 = (C3114i0) this.f38i;
                I.b0 b0Var = (I.b0) this.f39j;
                AbstractC3120k0.b(this.f33d, function0, this.f34e, this.f35f, c3114i0, b0Var, (InterfaceC3500o) obj, C3474b.t(this.f36g | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(boolean z5, InterfaceC4837r interfaceC4837r, e0 e0Var, f0 f0Var, String str, C4557b c4557b, int i10, int i11) {
        super(2);
        this.f35f = z5;
        this.f34e = interfaceC4837r;
        this.f37h = e0Var;
        this.f38i = f0Var;
        this.f39j = str;
        this.f33d = c4557b;
        this.f36g = i11;
    }
}
