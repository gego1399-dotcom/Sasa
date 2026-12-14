package xj;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xj.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5225i implements Externalizable {

    /* renamed from: a, reason: collision with root package name */
    public C5222f f57684a;

    public C5225i(C5222f c5222f) {
        this.f57684a = c5222f;
    }

    private final Object readResolve() {
        return this.f57684a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) {
        Intrinsics.d(input, "input");
        byte readByte = input.readByte();
        if (readByte != 0) {
            throw new InvalidObjectException(j0.f.f(readByte, "Unsupported flags value: "));
        }
        int readInt = input.readInt();
        if (readInt < 0) {
            throw new InvalidObjectException("Illegal size value: " + readInt + '.');
        }
        C5222f c5222f = new C5222f(readInt);
        for (int i10 = 0; i10 < readInt; i10++) {
            c5222f.put(input.readObject(), input.readObject());
        }
        this.f57684a = c5222f.b();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) {
        Intrinsics.d(output, "output");
        output.writeByte(0);
        output.writeInt(this.f57684a.f57676i);
        Iterator it = ((C5223g) this.f57684a.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            output.writeObject(entry.getKey());
            output.writeObject(entry.getValue());
        }
    }
}
