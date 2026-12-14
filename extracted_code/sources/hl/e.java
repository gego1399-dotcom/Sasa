package hl;

import Rd.A0;
import dl.AbstractC3024A;
import dl.G;
import dl.H;
import dl.J;
import fl.EnumC3320a;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class e implements t {

    /* renamed from: a, reason: collision with root package name */
    public final Aj.k f46444a;

    /* renamed from: b, reason: collision with root package name */
    public final int f46445b;

    /* renamed from: c, reason: collision with root package name */
    public final EnumC3320a f46446c;

    public e(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        this.f46444a = kVar;
        this.f46445b = i10;
        this.f46446c = enumC3320a;
    }

    @Override // hl.t
    public final InterfaceC3447i a(Aj.k kVar, int i10, EnumC3320a enumC3320a) {
        Aj.k kVar2 = this.f46444a;
        Aj.k plus = kVar.plus(kVar2);
        EnumC3320a enumC3320a2 = EnumC3320a.f44789a;
        EnumC3320a enumC3320a3 = this.f46446c;
        int i11 = this.f46445b;
        if (enumC3320a == enumC3320a2) {
            if (i11 != -3) {
                if (i10 != -3) {
                    if (i11 != -2) {
                        if (i10 != -2) {
                            i10 += i11;
                            if (i10 < 0) {
                                i10 = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i10 = i11;
            }
            enumC3320a = enumC3320a3;
        }
        return (Intrinsics.areEqual(plus, kVar2) && i10 == i11 && enumC3320a == enumC3320a3) ? this : e(plus, i10, enumC3320a);
    }

    public String c() {
        return null;
    }

    @Override // gl.InterfaceC3447i
    public Object collect(InterfaceC3448j interfaceC3448j, Continuation continuation) {
        Object k10 = J.k(new I4.j(interfaceC3448j, this, null, 10), continuation);
        return k10 == Bj.h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }

    public abstract Object d(fl.w wVar, Continuation continuation);

    public abstract e e(Aj.k kVar, int i10, EnumC3320a enumC3320a);

    public InterfaceC3447i f() {
        return null;
    }

    public fl.y g(G g8) {
        int i10 = this.f46445b;
        if (i10 == -3) {
            i10 = -2;
        }
        H h6 = H.f42934c;
        Function2 bVar = new G4.b(this, (Continuation) null, 12);
        fl.v vVar = new fl.v(AbstractC3024A.b(g8, this.f46444a), A0.a(i10, this.f46446c, null, 4), true, true);
        vVar.j0(h6, vVar, bVar);
        return vVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String c2 = c();
        if (c2 != null) {
            arrayList.add(c2);
        }
        Aj.l lVar = Aj.l.f841a;
        Aj.k kVar = this.f46444a;
        if (kVar != lVar) {
            arrayList.add("context=" + kVar);
        }
        int i10 = this.f46445b;
        if (i10 != -3) {
            arrayList.add("capacity=" + i10);
        }
        EnumC3320a enumC3320a = EnumC3320a.f44789a;
        EnumC3320a enumC3320a2 = this.f46446c;
        if (enumC3320a2 != enumC3320a) {
            arrayList.add("onBufferOverflow=" + enumC3320a2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return Rh.C.s(sb2, CollectionsKt.T(arrayList, ", ", null, null, null, 62), ']');
    }
}
