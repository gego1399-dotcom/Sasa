package io.ktor.utils.io;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class T implements Externalizable {

    /* renamed from: a, reason: collision with root package name */
    public Fi.O f47660a;

    /* renamed from: b, reason: collision with root package name */
    public Fi.M f47661b;

    private final Object readResolve() {
        Fi.M m = this.f47661b;
        Intrinsics.checkNotNull(m);
        return m;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput in) {
        Intrinsics.d(in, "in");
        Object readObject = in.readObject();
        Intrinsics.b(readObject, "null cannot be cast to non-null type io.ktor.utils.io.JvmSerializer<T of io.ktor.utils.io.DefaultJvmSerializerReplacement>");
        Fi.O o3 = (Fi.O) readObject;
        this.f47660a = o3;
        Intrinsics.checkNotNull(o3);
        Object readObject2 = in.readObject();
        Intrinsics.b(readObject2, "null cannot be cast to non-null type kotlin.ByteArray");
        this.f47661b = kotlin.jvm.internal.k.h(kotlin.text.p.b1((byte[]) readObject2));
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput out) {
        Intrinsics.d(out, "out");
        out.writeObject(this.f47660a);
        Intrinsics.checkNotNull(this.f47660a);
        Fi.M m = this.f47661b;
        Intrinsics.checkNotNull(m);
        out.writeObject(kotlin.text.p.c1(m.f5198e));
    }
}
