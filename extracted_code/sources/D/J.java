package D;

import B.C0132e;
import B.C0133e0;
import Q0.InterfaceC0716w;
import S0.AbstractC0882q;
import com.checkout.address.model.AddressFieldItem;
import com.checkout.components.interfaces.model.AddressField;
import f7.C3280a;
import h0.InterfaceC3475b0;
import j7.AbstractC3928a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes3.dex */
public final /* synthetic */ class J extends kotlin.jvm.internal.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2834a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J(int i10, Object obj, Class cls, String str, String str2, int i11, int i12) {
        super(i10, i11, cls, obj, str, str2);
        this.f2834a = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean a2;
        L O02;
        switch (this.f2834a) {
            case 0:
                y0.t tVar = (y0.t) obj;
                y0.t tVar2 = (y0.t) obj2;
                K k10 = (K) this.receiver;
                if (k10.n && (a2 = ((y0.u) tVar2).a()) != ((y0.u) tVar).a()) {
                    Function1 function1 = k10.f2837r;
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(a2));
                    }
                    Continuation continuation = null;
                    if (a2) {
                        dl.J.x(k10.y0(), null, null, new C0133e0(k10, continuation, 2), 3);
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        AbstractC0882q.p(k10, new C0132e(2, objectRef, k10));
                        L.u uVar = (L.u) objectRef.f50892a;
                        if (uVar != null) {
                            uVar.a();
                        } else {
                            uVar = null;
                        }
                        k10.f2839t = uVar;
                        InterfaceC0716w interfaceC0716w = k10.u;
                        if (interfaceC0716w != null) {
                            Intrinsics.checkNotNull(interfaceC0716w);
                            if (interfaceC0716w.f() && (O02 = k10.O0()) != null) {
                                O02.K0(k10.u);
                            }
                        }
                    } else {
                        L.u uVar2 = k10.f2839t;
                        if (uVar2 != null) {
                            uVar2.b();
                        }
                        k10.f2839t = null;
                        L O03 = k10.O0();
                        if (O03 != null) {
                            O03.K0(null);
                        }
                    }
                    AbstractC0882q.k(k10);
                    G.j jVar = k10.f2836q;
                    if (jVar != null) {
                        if (a2) {
                            G.d dVar = k10.f2838s;
                            if (dVar != null) {
                                k10.N0(jVar, new G.e(dVar));
                                k10.f2838s = null;
                            }
                            G.d dVar2 = new G.d();
                            k10.N0(jVar, dVar2);
                            k10.f2838s = dVar2;
                        } else {
                            G.d dVar3 = k10.f2838s;
                            if (dVar3 != null) {
                                k10.N0(jVar, new G.e(dVar3));
                                k10.f2838s = null;
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 1:
                return Vb.c.m((androidx.room.H) this.receiver, (Function1) obj, (Continuation) obj2);
            case 2:
                int intValue = ((Number) obj).intValue();
                String p1 = (String) obj2;
                Intrinsics.d(p1, "p1");
                C3280a c3280a = (C3280a) this.receiver;
                c3280a.getClass();
                Regex regex = C3280a.f44580N;
                AddressFieldItem addressFieldItem = (AddressFieldItem) c3280a.f44586F.get(intValue);
                InterfaceC3475b0 interfaceC3475b0 = addressFieldItem.getState().f18687a.f18693e;
                Boolean bool = Boolean.FALSE;
                interfaceC3475b0.setValue(bool);
                addressFieldItem.getState().f18688b.f18698c.setValue(bool);
                InterfaceC3475b0 interfaceC3475b02 = addressFieldItem.getState().f18687a.f18689a;
                if (addressFieldItem instanceof AddressFieldItem.Phone) {
                    p1 = regex.d(p1, "");
                } else if ((addressFieldItem.getField() instanceof AddressField.Zip) && c3280a.f44589I.getValue() == AbstractC3928a.f49941b) {
                    Y9.a inputComponentState = addressFieldItem.getState();
                    Intrinsics.d(inputComponentState, "inputComponentState");
                    p1 = p1.length() > 9 ? (String) inputComponentState.f18687a.f18689a.getValue() : regex.d(p1, "");
                }
                interfaceC3475b02.setValue(p1);
                return Unit.INSTANCE;
            default:
                SerialDescriptor p02 = (SerialDescriptor) obj;
                int intValue2 = ((Number) obj2).intValue();
                Intrinsics.d(p02, "p0");
                yl.n nVar = (yl.n) this.receiver;
                nVar.getClass();
                boolean z5 = !p02.i(intValue2) && p02.g(intValue2).b();
                nVar.f58622b = z5;
                return Boolean.valueOf(z5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(androidx.room.H h6) {
        super(2, 1, androidx.room.I.class, h6, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
        this.f2834a = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(yl.n nVar) {
        super(2, 0, yl.n.class, nVar, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z");
        this.f2834a = 3;
    }
}
