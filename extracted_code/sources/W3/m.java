package W3;

import B.N;
import V3.C0983m;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;
import e0.t1;
import e0.u1;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class m extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f17491c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f17492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17493e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f17494f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(C0983m c0983m, List list, boolean z5) {
        super(1);
        this.f17493e = c0983m;
        this.f17492d = z5;
        this.f17494f = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f17491c) {
            case 0:
                final List list = (List) this.f17494f;
                final C0983m c0983m = (C0983m) this.f17493e;
                final boolean z5 = this.f17492d;
                InterfaceC1347v interfaceC1347v = new InterfaceC1347v() { // from class: W3.l
                    @Override // androidx.lifecycle.InterfaceC1347v
                    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
                        boolean z6 = z5;
                        List list2 = list;
                        C0983m c0983m2 = c0983m;
                        if (z6 && !list2.contains(c0983m2)) {
                            list2.add(c0983m2);
                        }
                        if (enumC1342p == EnumC1342p.ON_START && !list2.contains(c0983m2)) {
                            list2.add(c0983m2);
                        }
                        if (enumC1342p == EnumC1342p.ON_STOP) {
                            list2.remove(c0983m2);
                        }
                    }
                };
                c0983m.f16676h.a(interfaceC1347v);
                return new N(10, c0983m, interfaceC1347v);
            default:
                InterfaceC4633e interfaceC4633e = (InterfaceC4633e) this.f17493e;
                Function1 function1 = (Function1) this.f17494f;
                return new t1(this.f17492d, interfaceC4633e, (u1) obj, function1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(boolean z5, InterfaceC4633e interfaceC4633e, Function1 function1) {
        super(1);
        this.f17492d = z5;
        this.f17493e = interfaceC4633e;
        this.f17494f = function1;
    }
}
