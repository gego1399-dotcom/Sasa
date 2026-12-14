package androidx.lifecycle;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1350y {

    /* renamed from: a, reason: collision with root package name */
    public EnumC1343q f21750a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC1347v f21751b;

    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        EnumC1343q a2 = enumC1342p.a();
        EnumC1343q state1 = this.f21750a;
        Intrinsics.d(state1, "state1");
        if (a2.compareTo(state1) < 0) {
            state1 = a2;
        }
        this.f21750a = state1;
        InterfaceC1347v interfaceC1347v = this.f21751b;
        Intrinsics.checkNotNull(interfaceC1349x);
        interfaceC1347v.a(interfaceC1349x, enumC1342p);
        this.f21750a = a2;
    }
}
