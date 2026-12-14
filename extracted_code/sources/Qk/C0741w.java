package Qk;

import ak.InterfaceC1173Q;
import ak.InterfaceC1188g;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0741w extends X {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1173Q[] f13058b;

    /* renamed from: c, reason: collision with root package name */
    public final U[] f13059c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13060d;

    public C0741w(InterfaceC1173Q[] parameters, U[] arguments, boolean z5) {
        Intrinsics.d(parameters, "parameters");
        Intrinsics.d(arguments, "arguments");
        this.f13058b = parameters;
        this.f13059c = arguments;
        this.f13060d = z5;
    }

    @Override // Qk.X
    public final boolean b() {
        return this.f13060d;
    }

    @Override // Qk.X
    public final U d(AbstractC0744z abstractC0744z) {
        InterfaceC1188g j10 = abstractC0744z.x().j();
        InterfaceC1173Q interfaceC1173Q = j10 instanceof InterfaceC1173Q ? (InterfaceC1173Q) j10 : null;
        if (interfaceC1173Q != null) {
            int index = interfaceC1173Q.getIndex();
            InterfaceC1173Q[] interfaceC1173QArr = this.f13058b;
            if (index < interfaceC1173QArr.length && Intrinsics.areEqual(interfaceC1173QArr[index].v(), interfaceC1173Q.v())) {
                return this.f13059c[index];
            }
        }
        return null;
    }

    @Override // Qk.X
    public final boolean e() {
        return this.f13059c.length == 0;
    }
}
