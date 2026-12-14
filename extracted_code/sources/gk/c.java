package Gk;

import Zk.q;
import ak.InterfaceC1184c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class c extends q {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f5785b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f5786c;

    public c(Ref.ObjectRef objectRef, Function1 function1) {
        this.f5785b = objectRef;
        this.f5786c = function1;
    }

    @Override // Zk.q
    public final void a(Object obj) {
        InterfaceC1184c current = (InterfaceC1184c) obj;
        Intrinsics.d(current, "current");
        Ref.ObjectRef objectRef = this.f5785b;
        if (objectRef.f50892a == null && ((Boolean) this.f5786c.invoke(current)).booleanValue()) {
            objectRef.f50892a = current;
        }
    }

    @Override // Zk.q
    public final boolean b(Object obj) {
        InterfaceC1184c current = (InterfaceC1184c) obj;
        Intrinsics.d(current, "current");
        return this.f5785b.f50892a == null;
    }

    @Override // Zk.q
    public final Object g() {
        return (InterfaceC1184c) this.f5785b.f50892a;
    }
}
