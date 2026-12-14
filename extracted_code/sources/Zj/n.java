package Zj;

import ak.InterfaceC1186e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class n extends Zk.q {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f19372b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f19373c;

    public n(String str, Ref.ObjectRef objectRef) {
        this.f19372b = str;
        this.f19373c = objectRef;
    }

    @Override // Zk.q
    public final boolean b(Object obj) {
        InterfaceC1186e javaClassDescriptor = (InterfaceC1186e) obj;
        Intrinsics.d(javaClassDescriptor, "javaClassDescriptor");
        String d7 = q8.c.d(javaClassDescriptor, this.f19372b);
        boolean contains = q.f19386b.contains(d7);
        Ref.ObjectRef objectRef = this.f19373c;
        if (contains) {
            objectRef.f50892a = j.f19362a;
        } else if (q.f19387c.contains(d7)) {
            objectRef.f50892a = j.f19363b;
        } else if (q.f19385a.contains(d7)) {
            objectRef.f50892a = j.f19365d;
        }
        return objectRef.f50892a == null;
    }

    @Override // Zk.q
    public final Object g() {
        j jVar = (j) this.f19373c.f50892a;
        return jVar == null ? j.f19364c : jVar;
    }
}
