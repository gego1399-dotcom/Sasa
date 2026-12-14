package e0;

import I.AbstractC0467j;
import I.C0460c;
import I.C0463f;
import I.InterfaceC0466i;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import q1.C4631c;

/* renamed from: e0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3110h extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43602c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f43603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43604e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f43605f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f43606g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q0.O f43607h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0466i f43608i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f43609j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f43610k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3110h(Q0.b0 b0Var, int i10, Q0.b0 b0Var2, long j10, Q0.b0 b0Var3, Q0.O o3, InterfaceC0466i interfaceC0466i, int i11, int i12) {
        super(1);
        C0460c c0460c = AbstractC0467j.f6825a;
        this.f43602c = b0Var;
        this.f43603d = i10;
        this.f43604e = b0Var2;
        this.f43605f = j10;
        this.f43606g = b0Var3;
        this.f43607h = o3;
        this.f43608i = interfaceC0466i;
        this.f43609j = i11;
        this.f43610k = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int h6;
        int h10;
        Q0.a0 a0Var = (Q0.a0) obj;
        Q0.b0 b0Var = this.f43602c;
        int i10 = b0Var.f12598b;
        int i11 = this.f43603d;
        int i12 = 0;
        Q0.a0.i(a0Var, b0Var, 0, (i11 - i10) / 2);
        C0460c c0460c = AbstractC0467j.f6825a;
        C0463f c0463f = AbstractC0467j.f6829e;
        boolean areEqual = Intrinsics.areEqual(c0460c, c0463f);
        Q0.b0 b0Var2 = this.f43606g;
        Q0.b0 b0Var3 = this.f43604e;
        long j10 = this.f43605f;
        if (areEqual) {
            int h11 = C4631c.h(j10);
            int i13 = b0Var3.f12597a;
            h6 = (h11 - i13) / 2;
            int i14 = b0Var.f12597a;
            if (h6 < i14) {
                h10 = i14 - h6;
            } else if (i13 + h6 > C4631c.h(j10) - b0Var2.f12597a) {
                h10 = (C4631c.h(j10) - b0Var2.f12597a) - (b0Var3.f12597a + h6);
            }
            h6 += h10;
        } else {
            h6 = Intrinsics.areEqual(c0460c, AbstractC0467j.f6826b) ? (C4631c.h(j10) - b0Var3.f12597a) - b0Var2.f12597a : Math.max(this.f43607h.F(r.f43734d), b0Var.f12597a);
        }
        InterfaceC0466i interfaceC0466i = this.f43608i;
        if (Intrinsics.areEqual(interfaceC0466i, c0463f)) {
            i12 = (i11 - b0Var3.f12598b) / 2;
        } else if (Intrinsics.areEqual(interfaceC0466i, AbstractC0467j.f6828d)) {
            int i15 = this.f43609j;
            if (i15 == 0) {
                i12 = i11 - b0Var3.f12598b;
            } else {
                int i16 = b0Var3.f12598b;
                int i17 = i15 - (i16 - this.f43610k);
                int i18 = i16 + i17;
                if (i18 > C4631c.g(j10)) {
                    i17 -= i18 - C4631c.g(j10);
                }
                i12 = (i11 - b0Var3.f12598b) - Math.max(0, i17);
            }
        }
        Q0.a0.i(a0Var, b0Var3, h6, i12);
        Q0.a0.i(a0Var, b0Var2, C4631c.h(j10) - b0Var2.f12597a, (i11 - b0Var2.f12598b) / 2);
        return Unit.INSTANCE;
    }
}
