package xj;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractCollection;
import java.util.Iterator;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xj.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5224h implements Externalizable {

    /* renamed from: a, reason: collision with root package name */
    public AbstractCollection f57682a;

    /* renamed from: b, reason: collision with root package name */
    public final int f57683b;

    public C5224h(AbstractCollection abstractCollection, int i10) {
        this.f57682a = abstractCollection;
        this.f57683b = i10;
    }

    private final Object readResolve() {
        return this.f57682a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) {
        AbstractCollection a2;
        Intrinsics.d(input, "input");
        byte readByte = input.readByte();
        int i10 = readByte & 1;
        if ((readByte & (-2)) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) readByte) + '.');
        }
        int readInt = input.readInt();
        if (readInt < 0) {
            throw new InvalidObjectException("Illegal size value: " + readInt + '.');
        }
        int i11 = 0;
        if (i10 == 0) {
            C5218b c5218b = new C5218b(readInt);
            while (i11 < readInt) {
                c5218b.add(input.readObject());
                i11++;
            }
            a2 = o.a(c5218b);
        } else {
            if (i10 != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i10 + '.');
            }
            C5226j c5226j = new C5226j(new C5222f(readInt));
            while (i11 < readInt) {
                c5226j.add(input.readObject());
                i11++;
            }
            a2 = o.b(c5226j);
        }
        this.f57682a = a2;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) {
        Intrinsics.d(output, "output");
        output.writeByte(this.f57683b);
        output.writeInt(this.f57682a.size());
        Iterator it = this.f57682a.iterator();
        while (it.hasNext()) {
            output.writeObject(it.next());
        }
    }
}
