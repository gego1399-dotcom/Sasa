package F;

import A0.C0064h;
import A0.C0070n;
import A0.InterfaceC0074s;
import B.C0152o;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class T0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4603a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f4604b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4605c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4606d;

    public /* synthetic */ T0(float f6, C0064h c0064h, C0070n c0070n) {
        this.f4604b = f6;
        this.f4605c = c0064h;
        this.f4606d = c0070n;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f4603a) {
            case 0:
                V0 v02 = (V0) this.f4605c;
                Function1 function1 = (Function1) this.f4606d;
                long longValue = ((Long) obj).longValue();
                if (v02.f4615b == Long.MIN_VALUE) {
                    v02.f4615b = longValue;
                }
                float f6 = v02.f4618e;
                C0152o c0152o = new C0152o(f6);
                float f10 = this.f4604b;
                C0152o c0152o2 = V0.f4613f;
                long b7 = f10 == BitmapDescriptorFactory.HUE_RED ? v02.f4614a.b(new C0152o(f6), c0152o2, v02.f4616c) : Mj.a.S((longValue - v02.f4615b) / f10);
                float f11 = ((C0152o) v02.f4614a.s(b7, c0152o, c0152o2, v02.f4616c)).f1242a;
                v02.f4616c = (C0152o) v02.f4614a.p(b7, c0152o, c0152o2, v02.f4616c);
                v02.f4615b = longValue;
                float f12 = v02.f4618e - f11;
                v02.f4618e = f11;
                function1.invoke(Float.valueOf(f12));
                return Unit.INSTANCE;
            default:
                float f13 = this.f4604b;
                C0064h c0064h = (C0064h) this.f4605c;
                C0070n c0070n = (C0070n) this.f4606d;
                S0.M m = (S0.M) obj;
                m.a();
                C0.b bVar = m.f14674a;
                com.google.android.gms.auth.api.signin.internal.i iVar = bVar.f2201b;
                long G5 = iVar.G();
                iVar.v().k();
                try {
                    A.s0 s0Var = (A.s0) iVar.f28677b;
                    s0Var.L(f13, BitmapDescriptorFactory.HUE_RED);
                    InterfaceC0074s v10 = ((com.google.android.gms.auth.api.signin.internal.i) s0Var.f200b).v();
                    int i10 = (int) 0;
                    v10.h(Float.intBitsToFloat(i10), Float.intBitsToFloat(i10));
                    v10.r();
                    v10.h(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i10));
                    bVar.c(c0064h, c0070n);
                    iVar.v().i();
                    iVar.O(G5);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    iVar.v().i();
                    iVar.O(G5);
                    throw th2;
                }
        }
    }

    public /* synthetic */ T0(V0 v02, float f6, Function1 function1) {
        this.f4605c = v02;
        this.f4604b = f6;
        this.f4606d = function1;
    }
}
