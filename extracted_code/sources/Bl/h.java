package bl;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h implements Externalizable {

    /* renamed from: a, reason: collision with root package name */
    public long f23237a;

    /* renamed from: b, reason: collision with root package name */
    public int f23238b;

    private final Object readResolve() {
        d dVar = d.f23228c;
        return f.b(this.f23238b, this.f23237a);
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) {
        Intrinsics.d(input, "input");
        this.f23237a = input.readLong();
        this.f23238b = input.readInt();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) {
        Intrinsics.d(output, "output");
        output.writeLong(this.f23237a);
        output.writeInt(this.f23238b);
    }
}
