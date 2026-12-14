package a0;

import A.AbstractC0032a;
import I.AbstractC0461d;
import I.C0460c;
import I.g0;
import I.i0;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: a0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1075d implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f19531a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19532b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4837r f19533c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1083l f19534d;

    public C1075d(long j10, boolean z5, InterfaceC4837r interfaceC4837r, InterfaceC1083l interfaceC1083l) {
        this.f19531a = j10;
        this.f19532b = z5;
        this.f19533c = interfaceC4837r;
        this.f19534d = interfaceC1083l;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Number) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            long j10 = this.f19531a;
            h0.W w6 = C3498n.f45850a;
            final InterfaceC1083l interfaceC1083l = this.f19534d;
            boolean z5 = this.f19532b;
            if (j10 != 9205357640488583168L) {
                c3507s.W(3458246);
                C0460c c0460c = z5 ? AbstractC0461d.f6799b : AbstractC0461d.f6798a;
                InterfaceC4837r f6 = androidx.compose.foundation.layout.c.f(this.f19533c, q1.l.b(j10), q1.l.a(j10), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 12);
                i0 a2 = g0.a(c0460c, C4822c.f54980j, c3507s, 0);
                int hashCode = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l10 = c3507s.l();
                InterfaceC4837r c2 = AbstractC4820a.c(c3507s, f6);
                InterfaceC0877l.f14859d0.getClass();
                C0874j c0874j = C0876k.f14845b;
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C3474b.q(c3507s, a2, C0876k.f14849f);
                C3474b.q(c3507s, l10, C0876k.f14848e);
                C0872i c0872i = C0876k.f14850g;
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                    AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
                }
                C3474b.q(c3507s, c2, C0876k.f14847d);
                boolean h6 = c3507s.h(interfaceC1083l);
                Object K5 = c3507s.K();
                if (h6 || K5 == w6) {
                    final int i10 = 0;
                    K5 = new Function0() { // from class: a0.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i10) {
                                case 0:
                                    return Boolean.valueOf((interfaceC1083l.a() & 9223372034707292159L) != 9205357640488583168L);
                                default:
                                    return Boolean.valueOf((interfaceC1083l.a() & 9223372034707292159L) != 9205357640488583168L);
                            }
                        }
                    };
                    c3507s.g0(K5);
                }
                Hf.c.g(C4834o.f54997a, (Function0) K5, z5, c3507s, 6);
                c3507s.p(true);
                c3507s.p(false);
            } else {
                c3507s.W(4389176);
                boolean h10 = c3507s.h(interfaceC1083l);
                Object K9 = c3507s.K();
                if (h10 || K9 == w6) {
                    final int i11 = 1;
                    K9 = new Function0() { // from class: a0.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i11) {
                                case 0:
                                    return Boolean.valueOf((interfaceC1083l.a() & 9223372034707292159L) != 9205357640488583168L);
                                default:
                                    return Boolean.valueOf((interfaceC1083l.a() & 9223372034707292159L) != 9205357640488583168L);
                            }
                        }
                    };
                    c3507s.g0(K9);
                }
                Hf.c.g(this.f19533c, (Function0) K9, z5, c3507s, 0);
                c3507s.p(false);
            }
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
