package ll;

import Aj.k;
import Kj.n;
import dl.J;
import i3.RunnableC3658B;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ll.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C4172a extends kotlin.jvm.internal.i implements n {

    /* renamed from: a, reason: collision with root package name */
    public static final C4172a f51534a = new C4172a(3, C4173b.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C4173b c4173b = (C4173b) obj;
        InterfaceC4177f interfaceC4177f = (InterfaceC4177f) obj2;
        long j10 = c4173b.f51535a;
        if (j10 <= 0) {
            ((C4176e) interfaceC4177f).f51553e = Unit.INSTANCE;
        } else {
            RunnableC3658B runnableC3658B = new RunnableC3658B(18, interfaceC4177f, c4173b);
            Intrinsics.b(interfaceC4177f, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            C4176e c4176e = (C4176e) interfaceC4177f;
            k kVar = c4176e.f51549a;
            c4176e.f51551c = J.o(kVar).a(j10, runnableC3658B, kVar);
        }
        return Unit.INSTANCE;
    }
}
