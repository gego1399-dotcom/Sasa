package G6;

import java.security.MessageDigest;

/* loaded from: classes3.dex */
public final class h implements Z6.b {

    /* renamed from: a, reason: collision with root package name */
    public final MessageDigest f5573a;

    /* renamed from: b, reason: collision with root package name */
    public final Z6.d f5574b = new Z6.d();

    public h(MessageDigest messageDigest) {
        this.f5573a = messageDigest;
    }

    @Override // Z6.b
    public final Z6.d a() {
        return this.f5574b;
    }
}
