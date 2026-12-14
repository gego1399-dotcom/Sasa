package hl;

import androidx.room.I;
import fl.EnumC3320a;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* renamed from: hl.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3613c {

    /* renamed from: a, reason: collision with root package name */
    public static final Continuation[] f46440a = new Continuation[0];

    /* renamed from: b, reason: collision with root package name */
    public static final Od.w f46441b;

    /* renamed from: c, reason: collision with root package name */
    public static final Od.w f46442c;

    /* renamed from: d, reason: collision with root package name */
    public static final Od.w f46443d;

    static {
        int i10 = 3;
        f46441b = new Od.w("NULL", i10);
        f46442c = new Od.w("UNINITIALIZED", i10);
        f46443d = new Od.w("DONE", i10);
    }

    public static final Object a(Kj.n nVar, InterfaceC3448j interfaceC3448j, Continuation continuation, Function0 function0, InterfaceC3447i[] interfaceC3447iArr) {
        q qVar = new q(nVar, interfaceC3448j, null, function0, interfaceC3447iArr);
        s sVar = new s(continuation.getContext(), continuation);
        Object L12 = I.L1(sVar, true, sVar, qVar);
        Bj.h.getCOROUTINE_SUSPENDED();
        return L12 == Bj.h.getCOROUTINE_SUSPENDED() ? L12 : Unit.INSTANCE;
    }

    public static /* synthetic */ InterfaceC3447i b(t tVar, Aj.k kVar, int i10, EnumC3320a enumC3320a, int i11) {
        if ((i11 & 1) != 0) {
            kVar = Aj.l.f841a;
        }
        if ((i11 & 2) != 0) {
            i10 = -3;
        }
        if ((i11 & 4) != 0) {
            enumC3320a = EnumC3320a.f44789a;
        }
        return tVar.a(kVar, i10, enumC3320a);
    }
}
