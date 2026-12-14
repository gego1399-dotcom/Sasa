package W3;

import A.C0055y;
import A.e0;
import A.f0;
import V3.C0983m;
import h0.H0;
import h0.InterfaceC3475b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class D extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17465c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f17466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f17467e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f17468f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f17469g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(i iVar, Function1 function1, Function1 function12, InterfaceC3475b0 interfaceC3475b0, int i10) {
        super(1);
        this.f17465c = i10;
        this.f17466d = iVar;
        this.f17467e = function1;
        this.f17468f = function12;
        this.f17469g = interfaceC3475b0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = this.f17465c;
        Function1 function1 = this.f17467e;
        Function1 function12 = this.f17468f;
        InterfaceC3475b0 interfaceC3475b0 = this.f17469g;
        i iVar = this.f17466d;
        switch (i10) {
            case 0:
                C0055y c0055y = (C0055y) obj;
                V3.E e10 = ((C0983m) c0055y.a()).f16670b;
                Intrinsics.b(e10, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                h hVar = (h) e10;
                if (((Boolean) ((H0) iVar.f17479c).getValue()).booleanValue() || Ol.l.f(interfaceC3475b0)) {
                    int i11 = V3.E.f16573i;
                    for (V3.E e11 : V3.B.b(hVar)) {
                    }
                    return (e0) function1.invoke(c0055y);
                }
                int i12 = V3.E.f16573i;
                for (V3.E e12 : V3.B.b(hVar)) {
                }
                return (e0) function12.invoke(c0055y);
            default:
                C0055y c0055y2 = (C0055y) obj;
                V3.E e13 = ((C0983m) c0055y2.b()).f16670b;
                Intrinsics.b(e13, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                h hVar2 = (h) e13;
                if (((Boolean) ((H0) iVar.f17479c).getValue()).booleanValue() || Ol.l.f(interfaceC3475b0)) {
                    int i13 = V3.E.f16573i;
                    for (V3.E e14 : V3.B.b(hVar2)) {
                    }
                    return (f0) function1.invoke(c0055y2);
                }
                int i14 = V3.E.f16573i;
                for (V3.E e15 : V3.B.b(hVar2)) {
                }
                return (f0) function12.invoke(c0055y2);
        }
    }
}
