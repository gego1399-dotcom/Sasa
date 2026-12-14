package e0;

import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4837r;

/* renamed from: e0.c1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3097c1 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f43543c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f43544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43545e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f43546f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3094b1 f43547g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f43548h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f43549i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3097c1(boolean z5, Function0 function0, InterfaceC4837r interfaceC4837r, boolean z6, C3094b1 c3094b1, int i10, int i11) {
        super(2);
        this.f43543c = z5;
        this.f43544d = function0;
        this.f43545e = interfaceC4837r;
        this.f43546f = z6;
        this.f43547g = c3094b1;
        this.f43548h = i10;
        this.f43549i = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        AbstractC3100d1.a(this.f43543c, this.f43544d, this.f43545e, this.f43546f, this.f43547g, (InterfaceC3500o) obj, C3474b.t(this.f43548h | 1), this.f43549i);
        return Unit.INSTANCE;
    }
}
