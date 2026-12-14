package E6;

import B.W0;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.ArrayDeque;

/* loaded from: classes3.dex */
public final class G implements C6.f {

    /* renamed from: j, reason: collision with root package name */
    public static final W0 f3983j = new W0(50);

    /* renamed from: b, reason: collision with root package name */
    public final F6.f f3984b;

    /* renamed from: c, reason: collision with root package name */
    public final C6.f f3985c;

    /* renamed from: d, reason: collision with root package name */
    public final C6.f f3986d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3987e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3988f;

    /* renamed from: g, reason: collision with root package name */
    public final Class f3989g;

    /* renamed from: h, reason: collision with root package name */
    public final C6.i f3990h;

    /* renamed from: i, reason: collision with root package name */
    public final C6.m f3991i;

    public G(F6.f fVar, C6.f fVar2, C6.f fVar3, int i10, int i11, C6.m mVar, Class cls, C6.i iVar) {
        this.f3984b = fVar;
        this.f3985c = fVar2;
        this.f3986d = fVar3;
        this.f3987e = i10;
        this.f3988f = i11;
        this.f3991i = mVar;
        this.f3989g = cls;
        this.f3990h = iVar;
    }

    @Override // C6.f
    public final void b(MessageDigest messageDigest) {
        Object q5;
        F6.f fVar = this.f3984b;
        synchronized (fVar) {
            F6.e eVar = (F6.e) fVar.f4977d;
            F6.h hVar = (F6.h) ((ArrayDeque) eVar.f1059a).poll();
            if (hVar == null) {
                hVar = eVar.b3();
            }
            F6.d dVar = (F6.d) hVar;
            dVar.f4971b = 8;
            dVar.f4972c = byte[].class;
            q5 = fVar.q(dVar, byte[].class);
        }
        byte[] bArr = (byte[]) q5;
        ByteBuffer.wrap(bArr).putInt(this.f3987e).putInt(this.f3988f).array();
        this.f3986d.b(messageDigest);
        this.f3985c.b(messageDigest);
        messageDigest.update(bArr);
        C6.m mVar = this.f3991i;
        if (mVar != null) {
            mVar.b(messageDigest);
        }
        this.f3990h.b(messageDigest);
        W0 w02 = f3983j;
        Class cls = this.f3989g;
        byte[] bArr2 = (byte[]) w02.c(cls);
        if (bArr2 == null) {
            bArr2 = cls.getName().getBytes(C6.f.f2625a);
            w02.f(cls, bArr2);
        }
        messageDigest.update(bArr2);
        this.f3984b.s(bArr);
    }

    @Override // C6.f
    public final boolean equals(Object obj) {
        if (obj instanceof G) {
            G g8 = (G) obj;
            if (this.f3988f == g8.f3988f && this.f3987e == g8.f3987e && Y6.m.b(this.f3991i, g8.f3991i) && this.f3989g.equals(g8.f3989g) && this.f3985c.equals(g8.f3985c) && this.f3986d.equals(g8.f3986d) && this.f3990h.equals(g8.f3990h)) {
                return true;
            }
        }
        return false;
    }

    @Override // C6.f
    public final int hashCode() {
        int hashCode = ((((this.f3986d.hashCode() + (this.f3985c.hashCode() * 31)) * 31) + this.f3987e) * 31) + this.f3988f;
        C6.m mVar = this.f3991i;
        if (mVar != null) {
            hashCode = (hashCode * 31) + mVar.hashCode();
        }
        return this.f3990h.f2631b.hashCode() + ((this.f3989g.hashCode() + (hashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f3985c + ", signature=" + this.f3986d + ", width=" + this.f3987e + ", height=" + this.f3988f + ", decodedResourceClass=" + this.f3989g + ", transformation='" + this.f3991i + "', options=" + this.f3990h + '}';
    }
}
