package nk;

import ak.InterfaceC1186e;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class F extends Zk.q {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1186e f53206b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedHashSet f53207c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f53208d;

    public F(InterfaceC1186e interfaceC1186e, LinkedHashSet linkedHashSet, Function1 function1) {
        this.f53206b = interfaceC1186e;
        this.f53207c = linkedHashSet;
        this.f53208d = function1;
    }

    @Override // Zk.q
    public final boolean b(Object obj) {
        InterfaceC1186e current = (InterfaceC1186e) obj;
        Intrinsics.d(current, "current");
        if (current == this.f53206b) {
            return true;
        }
        Jk.o z12 = current.z1();
        Intrinsics.c(z12, "current.staticScope");
        if (!(z12 instanceof H)) {
            return true;
        }
        this.f53207c.addAll((Collection) this.f53208d.invoke(z12));
        return false;
    }

    @Override // Zk.q
    public final /* bridge */ /* synthetic */ Object g() {
        return Unit.INSTANCE;
    }
}
