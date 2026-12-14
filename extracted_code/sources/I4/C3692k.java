package i4;

import androidx.room.P;
import kotlin.jvm.functions.Function1;
import q4.InterfaceC4643a;

/* renamed from: i4.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3692k implements P, InterfaceC3681F {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3697p f46894a;

    public C3692k(C3697p c3697p) {
        this.f46894a = c3697p;
    }

    @Override // androidx.room.InterfaceC1417w
    public final Object b(String str, Function1 function1, Cj.c cVar) {
        return this.f46894a.b(str, function1, cVar);
    }

    @Override // i4.InterfaceC3681F
    public final InterfaceC4643a c() {
        return this.f46894a.f46908b;
    }
}
