package Re;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i implements Externalizable {

    /* renamed from: a, reason: collision with root package name */
    public boolean f14419a;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14423e;

    /* renamed from: b, reason: collision with root package name */
    public String f14420b = "";

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f14421c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f14422d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public String f14424f = "";

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        if (objectInput.readBoolean()) {
            String readUTF = objectInput.readUTF();
            this.f14419a = true;
            this.f14420b = readUTF;
        }
        int readInt = objectInput.readInt();
        for (int i10 = 0; i10 < readInt; i10++) {
            this.f14421c.add(Integer.valueOf(objectInput.readInt()));
        }
        int readInt2 = objectInput.readInt();
        for (int i11 = 0; i11 < readInt2; i11++) {
            this.f14422d.add(Integer.valueOf(objectInput.readInt()));
        }
        if (objectInput.readBoolean()) {
            String readUTF2 = objectInput.readUTF();
            this.f14423e = true;
            this.f14424f = readUTF2;
        }
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeBoolean(this.f14419a);
        if (this.f14419a) {
            objectOutput.writeUTF(this.f14420b);
        }
        ArrayList arrayList = this.f14421c;
        int size = arrayList.size();
        objectOutput.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            objectOutput.writeInt(((Integer) arrayList.get(i10)).intValue());
        }
        ArrayList arrayList2 = this.f14422d;
        int size2 = arrayList2.size();
        objectOutput.writeInt(size2);
        for (int i11 = 0; i11 < size2; i11++) {
            objectOutput.writeInt(((Integer) arrayList2.get(i11)).intValue());
        }
        objectOutput.writeBoolean(this.f14423e);
        if (this.f14423e) {
            objectOutput.writeUTF(this.f14424f);
        }
    }
}
