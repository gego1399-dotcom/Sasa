package ff;

import Rj.J;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* renamed from: ff.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3309c extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f44708c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f44709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f44710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EnumC3307a f44711f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EnumC3308b f44712g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f44713h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f44714i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f44715j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3309c(Function0 function0, String str, InterfaceC4837r interfaceC4837r, EnumC3307a enumC3307a, EnumC3308b enumC3308b, float f6, boolean z5, int i10) {
        super(2);
        this.f44708c = function0;
        this.f44709d = str;
        this.f44710e = interfaceC4837r;
        this.f44711f = enumC3307a;
        this.f44712g = enumC3308b;
        this.f44713h = f6;
        this.f44714i = z5;
        this.f44715j = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        J.c(this.f44708c, this.f44709d, this.f44710e, this.f44711f, this.f44712g, this.f44713h, this.f44714i, (InterfaceC3500o) obj, C3474b.t(this.f44715j | 1));
        return Unit.INSTANCE;
    }
}
