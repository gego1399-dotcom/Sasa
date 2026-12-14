package e0;

import D.C0248v;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;
import t0.InterfaceC4837r;

/* renamed from: e0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3089a extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43504c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f43505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B.S f43506e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f43507f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D.x0 f43508g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ A0.Q f43509h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f43510i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f43511j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f43512k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0248v f43513l;
    public final /* synthetic */ C4557b m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3089a(InterfaceC4837r interfaceC4837r, B.S s6, InterfaceC3475b0 interfaceC3475b0, D.x0 x0Var, A0.Q q5, long j10, float f6, float f10, C0248v c0248v, C4557b c4557b) {
        super(2);
        this.f43505d = interfaceC4837r;
        this.f43506e = s6;
        this.f43507f = interfaceC3475b0;
        this.f43508g = x0Var;
        this.f43509h = q5;
        this.f43510i = j10;
        this.f43511j = f6;
        this.f43512k = f10;
        this.f43513l = c0248v;
        this.m = c4557b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f43504c) {
            case 0:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C3507s c3507s = (C3507s) interfaceC3500o;
                    if (c3507s.z()) {
                        c3507s.Q();
                        break;
                    }
                }
                AbstractC3120k0.a(this.f43505d, this.f43506e, this.f43507f, this.f43508g, this.f43509h, this.f43510i, this.f43511j, this.f43512k, this.f43513l, this.m, interfaceC3500o, 384);
            default:
                ((Number) obj2).intValue();
                AbstractC3120k0.a(this.f43505d, this.f43506e, this.f43507f, this.f43508g, this.f43509h, this.f43510i, this.f43511j, this.f43512k, this.f43513l, this.m, (InterfaceC3500o) obj, C3474b.t(385));
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3089a(InterfaceC4837r interfaceC4837r, B.S s6, InterfaceC3475b0 interfaceC3475b0, D.x0 x0Var, A0.Q q5, long j10, float f6, float f10, C0248v c0248v, C4557b c4557b, int i10) {
        super(2);
        this.f43505d = interfaceC4837r;
        this.f43506e = s6;
        this.f43507f = interfaceC3475b0;
        this.f43508g = x0Var;
        this.f43509h = q5;
        this.f43510i = j10;
        this.f43511j = f6;
        this.f43512k = f10;
        this.f43513l = c0248v;
        this.m = c4557b;
    }
}
