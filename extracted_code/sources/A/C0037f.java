package A;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.InterfaceC4824e;
import t0.InterfaceC4837r;

/* renamed from: A.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0037f extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Boolean f118c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f119d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f120e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4824e f121f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f122g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f123h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C4557b f124i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f125j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f126k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0037f(Boolean bool, InterfaceC4837r interfaceC4837r, Function1 function1, InterfaceC4824e interfaceC4824e, String str, Function1 function12, C4557b c4557b, int i10, int i11) {
        super(2);
        this.f118c = bool;
        this.f119d = interfaceC4837r;
        this.f120e = function1;
        this.f121f = interfaceC4824e;
        this.f122g = str;
        this.f123h = function12;
        this.f124i = c4557b;
        this.f125j = i10;
        this.f126k = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        androidx.compose.animation.a.b(this.f118c, this.f119d, this.f120e, this.f121f, this.f122g, this.f123h, this.f124i, (InterfaceC3500o) obj, C3474b.t(this.f125j | 1), this.f126k);
        return Unit.INSTANCE;
    }
}
