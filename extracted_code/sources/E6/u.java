package E6;

import java.security.MessageDigest;
import java.util.Map;

/* loaded from: classes3.dex */
public final class u implements C6.f {

    /* renamed from: b, reason: collision with root package name */
    public final Object f4110b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4111c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4112d;

    /* renamed from: e, reason: collision with root package name */
    public final Class f4113e;

    /* renamed from: f, reason: collision with root package name */
    public final Class f4114f;

    /* renamed from: g, reason: collision with root package name */
    public final C6.f f4115g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f4116h;

    /* renamed from: i, reason: collision with root package name */
    public final C6.i f4117i;

    /* renamed from: j, reason: collision with root package name */
    public int f4118j;

    public u(Object obj, C6.f fVar, int i10, int i11, Map map, Class cls, Class cls2, C6.i iVar) {
        Y6.g.c(obj, "Argument must not be null");
        this.f4110b = obj;
        this.f4115g = fVar;
        this.f4111c = i10;
        this.f4112d = i11;
        Y6.g.c(map, "Argument must not be null");
        this.f4116h = map;
        Y6.g.c(cls, "Resource class must not be null");
        this.f4113e = cls;
        Y6.g.c(cls2, "Transcode class must not be null");
        this.f4114f = cls2;
        Y6.g.c(iVar, "Argument must not be null");
        this.f4117i = iVar;
    }

    @Override // C6.f
    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // C6.f
    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f4110b.equals(uVar.f4110b) && this.f4115g.equals(uVar.f4115g) && this.f4112d == uVar.f4112d && this.f4111c == uVar.f4111c && this.f4116h.equals(uVar.f4116h) && this.f4113e.equals(uVar.f4113e) && this.f4114f.equals(uVar.f4114f) && this.f4117i.equals(uVar.f4117i)) {
                return true;
            }
        }
        return false;
    }

    @Override // C6.f
    public final int hashCode() {
        if (this.f4118j == 0) {
            int hashCode = this.f4110b.hashCode();
            this.f4118j = hashCode;
            int hashCode2 = ((((this.f4115g.hashCode() + (hashCode * 31)) * 31) + this.f4111c) * 31) + this.f4112d;
            this.f4118j = hashCode2;
            int hashCode3 = this.f4116h.hashCode() + (hashCode2 * 31);
            this.f4118j = hashCode3;
            int hashCode4 = this.f4113e.hashCode() + (hashCode3 * 31);
            this.f4118j = hashCode4;
            int hashCode5 = this.f4114f.hashCode() + (hashCode4 * 31);
            this.f4118j = hashCode5;
            this.f4118j = this.f4117i.f2631b.hashCode() + (hashCode5 * 31);
        }
        return this.f4118j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f4110b + ", width=" + this.f4111c + ", height=" + this.f4112d + ", resourceClass=" + this.f4113e + ", transcodeClass=" + this.f4114f + ", signature=" + this.f4115g + ", hashCode=" + this.f4118j + ", transformations=" + this.f4116h + ", options=" + this.f4117i + '}';
    }
}
