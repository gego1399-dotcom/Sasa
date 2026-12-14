package U;

import B.C0132e;
import B.I;
import Q0.InterfaceC0716w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import z0.C5365c;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15904a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f15905b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ W.e f15906c;

    public /* synthetic */ b(g gVar, W.e eVar, int i10) {
        this.f15904a = i10;
        this.f15905b = gVar;
        this.f15906c = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f15904a) {
            case 0:
                g gVar = this.f15905b;
                a aVar = gVar.f15923f;
                I i10 = new I(29, this.f15906c);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                gVar.f15922e.d("dataBuilder", aVar, new C0132e(29, objectRef, i10));
                Object obj = objectRef.f50892a;
                if (obj != null) {
                    return (S.c) obj;
                }
                Intrinsics.k("result");
                throw null;
            case 1:
                g gVar2 = this.f15905b;
                a aVar2 = gVar2.f15924g;
                b bVar = new b(gVar2, this.f15906c, 2);
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                gVar2.f15922e.d("positioner", aVar2, new C0132e(29, objectRef2, bVar));
                Object obj2 = objectRef2.f50892a;
                if (obj2 != null) {
                    return (C5365c) obj2;
                }
                Intrinsics.k("result");
                throw null;
            default:
                InterfaceC0716w interfaceC0716w = (InterfaceC0716w) this.f15905b.f15920c.invoke();
                return this.f15906c.J(interfaceC0716w).h(interfaceC0716w.O(0L));
        }
    }
}
