package cl;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c implements Externalizable {

    /* renamed from: a, reason: collision with root package name */
    public long f24116a;

    /* renamed from: b, reason: collision with root package name */
    public long f24117b;

    private final Object readResolve() {
        long j10 = this.f24116a;
        long j11 = this.f24117b;
        return (j10 == 0 && j11 == 0) ? b.f24113c : new b(j10, j11);
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) {
        Intrinsics.d(input, "input");
        this.f24116a = input.readLong();
        this.f24117b = input.readLong();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) {
        Intrinsics.d(output, "output");
        output.writeLong(this.f24116a);
        output.writeLong(this.f24117b);
    }
}
