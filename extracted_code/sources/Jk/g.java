package Jk;

import ak.InterfaceC1184c;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class g extends Ck.n {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8574b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f8575c;

    public g(ArrayList arrayList, h hVar) {
        this.f8574b = arrayList;
        this.f8575c = hVar;
    }

    @Override // Ck.n
    public final void b(InterfaceC1184c fakeOverride) {
        Intrinsics.d(fakeOverride, "fakeOverride");
        Ck.m.r(fakeOverride, null);
        this.f8574b.add(fakeOverride);
    }

    @Override // Ck.n
    public final void d(InterfaceC1184c interfaceC1184c, InterfaceC1184c fromCurrent) {
        Intrinsics.d(fromCurrent, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.f8575c.f8577b + ": " + interfaceC1184c + " vs " + fromCurrent).toString());
    }
}
