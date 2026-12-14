package a0;

import T0.AbstractC0931u0;
import T0.c1;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* renamed from: a0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1076e implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f19537a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f19538b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19539c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f19540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1083l f19541e;

    public C1076e(c1 c1Var, long j10, boolean z5, InterfaceC4837r interfaceC4837r, InterfaceC1083l interfaceC1083l) {
        this.f19537a = c1Var;
        this.f19538b = j10;
        this.f19539c = z5;
        this.f19540d = interfaceC4837r;
        this.f19541e = interfaceC1083l;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Number) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            C3474b.a(AbstractC0931u0.f15478s.a(this.f19537a), p0.h.d(1260045569, new C1075d(this.f19538b, this.f19539c, this.f19540d, this.f19541e), c3507s), c3507s, 56);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
