package e0;

import A0.C0076u;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p0.C4557b;

/* renamed from: e0.j0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3117j0 extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3114i0 f43645c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f43646d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4557b f43647e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3117j0(C3114i0 c3114i0, boolean z5, C4557b c4557b) {
        super(2);
        this.f43645c = c3114i0;
        this.f43646d = z5;
        this.f43647e = c4557b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            C3507s c3507s = (C3507s) interfaceC3500o;
            if (c3507s.z()) {
                c3507s.Q();
                return Unit.INSTANCE;
            }
        }
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.W(1264683960);
        c3507s2.p(false);
        h0.C c2 = W.f43478a;
        boolean z5 = this.f43646d;
        C3114i0 c3114i0 = this.f43645c;
        C3474b.a(c2.a(new C0076u(z5 ? c3114i0.f43616a : c3114i0.f43619d)), p0.h.d(-1728894036, new C3129o(this.f43647e, 2), c3507s2), c3507s2, 56);
        return Unit.INSTANCE;
    }
}
