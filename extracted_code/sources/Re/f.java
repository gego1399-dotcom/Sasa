package Re;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f implements Externalizable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f14363d;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14366g;

    /* renamed from: a, reason: collision with root package name */
    public String f14360a = "";

    /* renamed from: b, reason: collision with root package name */
    public String f14361b = "";

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f14362c = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public String f14364e = "";

    /* renamed from: f, reason: collision with root package name */
    public boolean f14365f = false;

    /* renamed from: h, reason: collision with root package name */
    public String f14367h = "";

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        this.f14360a = objectInput.readUTF();
        this.f14361b = objectInput.readUTF();
        int readInt = objectInput.readInt();
        for (int i10 = 0; i10 < readInt; i10++) {
            this.f14362c.add(objectInput.readUTF());
        }
        if (objectInput.readBoolean()) {
            String readUTF = objectInput.readUTF();
            this.f14363d = true;
            this.f14364e = readUTF;
        }
        if (objectInput.readBoolean()) {
            String readUTF2 = objectInput.readUTF();
            this.f14366g = true;
            this.f14367h = readUTF2;
        }
        this.f14365f = objectInput.readBoolean();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeUTF(this.f14360a);
        objectOutput.writeUTF(this.f14361b);
        ArrayList arrayList = this.f14362c;
        int size = arrayList.size();
        objectOutput.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            objectOutput.writeUTF((String) arrayList.get(i10));
        }
        objectOutput.writeBoolean(this.f14363d);
        if (this.f14363d) {
            objectOutput.writeUTF(this.f14364e);
        }
        objectOutput.writeBoolean(this.f14366g);
        if (this.f14366g) {
            objectOutput.writeUTF(this.f14367h);
        }
        objectOutput.writeBoolean(this.f14365f);
    }
}
