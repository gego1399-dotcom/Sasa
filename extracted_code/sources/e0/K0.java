package e0;

import B.C0128c;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class K0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43267c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f43268d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.e f43269e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f43270f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f43271g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.e f43272h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K0(kotlin.e eVar, Object obj, Object obj2, kotlin.e eVar2, int i10, int i11) {
        super(2);
        this.f43267c = i11;
        this.f43269e = eVar;
        this.f43270f = obj;
        this.f43271g = obj2;
        this.f43272h = eVar2;
        this.f43268d = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f43267c) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC3106f1.e((Function0) this.f43269e, (J0) this.f43270f, (C0128c) this.f43271g, (C4557b) this.f43272h, (InterfaceC3500o) obj, C3474b.t(this.f43268d | 1));
                break;
            default:
                ((Number) obj2).intValue();
                androidx.compose.ui.viewinterop.a.b((Function1) this.f43269e, (InterfaceC4837r) this.f43270f, (Function1) this.f43271g, (Function1) this.f43272h, (InterfaceC3500o) obj, C3474b.t(this.f43268d | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
