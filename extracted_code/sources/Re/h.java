package Re;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h implements Externalizable {

    /* renamed from: A, reason: collision with root package name */
    public boolean f14368A;

    /* renamed from: C, reason: collision with root package name */
    public boolean f14370C;

    /* renamed from: E, reason: collision with root package name */
    public boolean f14372E;

    /* renamed from: G, reason: collision with root package name */
    public boolean f14374G;

    /* renamed from: L, reason: collision with root package name */
    public boolean f14379L;

    /* renamed from: N, reason: collision with root package name */
    public boolean f14381N;

    /* renamed from: O0, reason: collision with root package name */
    public boolean f14383O0;

    /* renamed from: P, reason: collision with root package name */
    public boolean f14384P;

    /* renamed from: R, reason: collision with root package name */
    public boolean f14388R;

    /* renamed from: T, reason: collision with root package name */
    public boolean f14390T;

    /* renamed from: a, reason: collision with root package name */
    public boolean f14396a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14398c;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14400e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14402g;

    /* renamed from: i, reason: collision with root package name */
    public boolean f14404i;

    /* renamed from: k, reason: collision with root package name */
    public boolean f14406k;
    public boolean m;

    /* renamed from: o, reason: collision with root package name */
    public boolean f14408o;

    /* renamed from: q, reason: collision with root package name */
    public boolean f14410q;

    /* renamed from: s, reason: collision with root package name */
    public boolean f14412s;
    public boolean u;

    /* renamed from: w, reason: collision with root package name */
    public boolean f14415w;

    /* renamed from: y, reason: collision with root package name */
    public boolean f14417y;

    /* renamed from: b, reason: collision with root package name */
    public i f14397b = null;

    /* renamed from: d, reason: collision with root package name */
    public i f14399d = null;

    /* renamed from: f, reason: collision with root package name */
    public i f14401f = null;

    /* renamed from: h, reason: collision with root package name */
    public i f14403h = null;

    /* renamed from: j, reason: collision with root package name */
    public i f14405j = null;

    /* renamed from: l, reason: collision with root package name */
    public i f14407l = null;
    public i n = null;

    /* renamed from: p, reason: collision with root package name */
    public i f14409p = null;

    /* renamed from: r, reason: collision with root package name */
    public i f14411r = null;

    /* renamed from: t, reason: collision with root package name */
    public i f14413t = null;

    /* renamed from: v, reason: collision with root package name */
    public i f14414v = null;

    /* renamed from: x, reason: collision with root package name */
    public i f14416x = null;

    /* renamed from: z, reason: collision with root package name */
    public i f14418z = null;

    /* renamed from: B, reason: collision with root package name */
    public i f14369B = null;

    /* renamed from: D, reason: collision with root package name */
    public i f14371D = null;

    /* renamed from: F, reason: collision with root package name */
    public i f14373F = null;

    /* renamed from: H, reason: collision with root package name */
    public i f14375H = null;

    /* renamed from: I, reason: collision with root package name */
    public String f14376I = "";

    /* renamed from: J, reason: collision with root package name */
    public int f14377J = 0;

    /* renamed from: K, reason: collision with root package name */
    public String f14378K = "";

    /* renamed from: M, reason: collision with root package name */
    public String f14380M = "";

    /* renamed from: O, reason: collision with root package name */
    public String f14382O = "";

    /* renamed from: Q, reason: collision with root package name */
    public String f14386Q = "";

    /* renamed from: S, reason: collision with root package name */
    public String f14389S = "";

    /* renamed from: V, reason: collision with root package name */
    public String f14391V = "";

    /* renamed from: W, reason: collision with root package name */
    public boolean f14392W = false;

    /* renamed from: X, reason: collision with root package name */
    public final ArrayList f14393X = new ArrayList();

    /* renamed from: Y, reason: collision with root package name */
    public final ArrayList f14394Y = new ArrayList();

    /* renamed from: Z, reason: collision with root package name */
    public boolean f14395Z = false;

    /* renamed from: P0, reason: collision with root package name */
    public String f14385P0 = "";

    /* renamed from: Q0, reason: collision with root package name */
    public boolean f14387Q0 = false;

    public void a(String str) {
        this.f14376I = str;
    }

    public void b(String str) {
        this.f14378K = str;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        if (objectInput.readBoolean()) {
            i iVar = new i();
            iVar.readExternal(objectInput);
            this.f14396a = true;
            this.f14397b = iVar;
        }
        if (objectInput.readBoolean()) {
            i iVar2 = new i();
            iVar2.readExternal(objectInput);
            this.f14398c = true;
            this.f14399d = iVar2;
        }
        if (objectInput.readBoolean()) {
            i iVar3 = new i();
            iVar3.readExternal(objectInput);
            this.f14400e = true;
            this.f14401f = iVar3;
        }
        if (objectInput.readBoolean()) {
            i iVar4 = new i();
            iVar4.readExternal(objectInput);
            this.f14402g = true;
            this.f14403h = iVar4;
        }
        if (objectInput.readBoolean()) {
            i iVar5 = new i();
            iVar5.readExternal(objectInput);
            this.f14404i = true;
            this.f14405j = iVar5;
        }
        if (objectInput.readBoolean()) {
            i iVar6 = new i();
            iVar6.readExternal(objectInput);
            this.f14406k = true;
            this.f14407l = iVar6;
        }
        if (objectInput.readBoolean()) {
            i iVar7 = new i();
            iVar7.readExternal(objectInput);
            this.m = true;
            this.n = iVar7;
        }
        if (objectInput.readBoolean()) {
            i iVar8 = new i();
            iVar8.readExternal(objectInput);
            this.f14408o = true;
            this.f14409p = iVar8;
        }
        if (objectInput.readBoolean()) {
            i iVar9 = new i();
            iVar9.readExternal(objectInput);
            this.f14410q = true;
            this.f14411r = iVar9;
        }
        if (objectInput.readBoolean()) {
            i iVar10 = new i();
            iVar10.readExternal(objectInput);
            this.f14412s = true;
            this.f14413t = iVar10;
        }
        if (objectInput.readBoolean()) {
            i iVar11 = new i();
            iVar11.readExternal(objectInput);
            this.u = true;
            this.f14414v = iVar11;
        }
        if (objectInput.readBoolean()) {
            i iVar12 = new i();
            iVar12.readExternal(objectInput);
            this.f14415w = true;
            this.f14416x = iVar12;
        }
        if (objectInput.readBoolean()) {
            i iVar13 = new i();
            iVar13.readExternal(objectInput);
            this.f14417y = true;
            this.f14418z = iVar13;
        }
        if (objectInput.readBoolean()) {
            i iVar14 = new i();
            iVar14.readExternal(objectInput);
            this.f14368A = true;
            this.f14369B = iVar14;
        }
        if (objectInput.readBoolean()) {
            i iVar15 = new i();
            iVar15.readExternal(objectInput);
            this.f14370C = true;
            this.f14371D = iVar15;
        }
        if (objectInput.readBoolean()) {
            i iVar16 = new i();
            iVar16.readExternal(objectInput);
            this.f14372E = true;
            this.f14373F = iVar16;
        }
        if (objectInput.readBoolean()) {
            i iVar17 = new i();
            iVar17.readExternal(objectInput);
            this.f14374G = true;
            this.f14375H = iVar17;
        }
        a(objectInput.readUTF());
        this.f14377J = objectInput.readInt();
        b(objectInput.readUTF());
        if (objectInput.readBoolean()) {
            String readUTF = objectInput.readUTF();
            this.f14379L = true;
            this.f14380M = readUTF;
        }
        if (objectInput.readBoolean()) {
            String readUTF2 = objectInput.readUTF();
            this.f14381N = true;
            this.f14382O = readUTF2;
        }
        if (objectInput.readBoolean()) {
            String readUTF3 = objectInput.readUTF();
            this.f14384P = true;
            this.f14386Q = readUTF3;
        }
        if (objectInput.readBoolean()) {
            String readUTF4 = objectInput.readUTF();
            this.f14388R = true;
            this.f14389S = readUTF4;
        }
        if (objectInput.readBoolean()) {
            String readUTF5 = objectInput.readUTF();
            this.f14390T = true;
            this.f14391V = readUTF5;
        }
        this.f14392W = objectInput.readBoolean();
        int readInt = objectInput.readInt();
        for (int i10 = 0; i10 < readInt; i10++) {
            f fVar = new f();
            fVar.readExternal(objectInput);
            this.f14393X.add(fVar);
        }
        int readInt2 = objectInput.readInt();
        for (int i11 = 0; i11 < readInt2; i11++) {
            f fVar2 = new f();
            fVar2.readExternal(objectInput);
            this.f14394Y.add(fVar2);
        }
        this.f14395Z = objectInput.readBoolean();
        if (objectInput.readBoolean()) {
            String readUTF6 = objectInput.readUTF();
            this.f14383O0 = true;
            this.f14385P0 = readUTF6;
        }
        this.f14387Q0 = objectInput.readBoolean();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeBoolean(this.f14396a);
        if (this.f14396a) {
            this.f14397b.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14398c);
        if (this.f14398c) {
            this.f14399d.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14400e);
        if (this.f14400e) {
            this.f14401f.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14402g);
        if (this.f14402g) {
            this.f14403h.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14404i);
        if (this.f14404i) {
            this.f14405j.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14406k);
        if (this.f14406k) {
            this.f14407l.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.m);
        if (this.m) {
            this.n.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14408o);
        if (this.f14408o) {
            this.f14409p.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14410q);
        if (this.f14410q) {
            this.f14411r.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14412s);
        if (this.f14412s) {
            this.f14413t.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.u);
        if (this.u) {
            this.f14414v.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14415w);
        if (this.f14415w) {
            this.f14416x.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14417y);
        if (this.f14417y) {
            this.f14418z.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14368A);
        if (this.f14368A) {
            this.f14369B.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14370C);
        if (this.f14370C) {
            this.f14371D.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14372E);
        if (this.f14372E) {
            this.f14373F.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14374G);
        if (this.f14374G) {
            this.f14375H.writeExternal(objectOutput);
        }
        objectOutput.writeUTF(this.f14376I);
        objectOutput.writeInt(this.f14377J);
        objectOutput.writeUTF(this.f14378K);
        objectOutput.writeBoolean(this.f14379L);
        if (this.f14379L) {
            objectOutput.writeUTF(this.f14380M);
        }
        objectOutput.writeBoolean(this.f14381N);
        if (this.f14381N) {
            objectOutput.writeUTF(this.f14382O);
        }
        objectOutput.writeBoolean(this.f14384P);
        if (this.f14384P) {
            objectOutput.writeUTF(this.f14386Q);
        }
        objectOutput.writeBoolean(this.f14388R);
        if (this.f14388R) {
            objectOutput.writeUTF(this.f14389S);
        }
        objectOutput.writeBoolean(this.f14390T);
        if (this.f14390T) {
            objectOutput.writeUTF(this.f14391V);
        }
        objectOutput.writeBoolean(this.f14392W);
        ArrayList arrayList = this.f14393X;
        int size = arrayList.size();
        objectOutput.writeInt(size);
        for (int i10 = 0; i10 < size; i10++) {
            ((f) arrayList.get(i10)).writeExternal(objectOutput);
        }
        ArrayList arrayList2 = this.f14394Y;
        int size2 = arrayList2.size();
        objectOutput.writeInt(size2);
        for (int i11 = 0; i11 < size2; i11++) {
            ((f) arrayList2.get(i11)).writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.f14395Z);
        objectOutput.writeBoolean(this.f14383O0);
        if (this.f14383O0) {
            objectOutput.writeUTF(this.f14385P0);
        }
        objectOutput.writeBoolean(this.f14387Q0);
    }
}
