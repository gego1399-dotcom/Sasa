package S7;

import B9.i;
import h0.InterfaceC3475b0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final O8.a f15043a;

    /* renamed from: b, reason: collision with root package name */
    public final U7.a f15044b;

    /* renamed from: c, reason: collision with root package name */
    public final a f15045c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC3475b0 f15046d;

    /* renamed from: e, reason: collision with root package name */
    public final i f15047e;

    public e(W9.e eVar, O8.a resourceProvider, U7.a aVar, a aVar2) {
        Intrinsics.d(resourceProvider, "resourceProvider");
        this.f15043a = resourceProvider;
        this.f15044b = aVar;
        this.f15045c = aVar2;
        this.f15046d = androidx.compose.runtime.d.j(Boolean.FALSE);
        i iVar = new i(eVar);
        this.f15047e = iVar;
        ((W9.e) iVar.getState()).f17818a.f18687a.f18690b.setValue(CollectionsKt.a0(aVar.f16166a));
    }

    public final void a(boolean z5) {
        i iVar = this.f15047e;
        ((W9.e) iVar.getState()).f17818a.f18687a.f18693e.setValue(Boolean.valueOf(z5));
        ((W9.e) iVar.getState()).f17818a.f18688b.f18698c.setValue(Boolean.valueOf(z5));
    }

    public final String b() {
        return (String) ((W9.e) this.f15047e.getState()).f17818a.f18687a.f18689a.getValue();
    }
}
