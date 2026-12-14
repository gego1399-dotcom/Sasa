package U8;

import R8.m;
import d9.C2875g;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final T8.f f16183a;

    /* renamed from: b, reason: collision with root package name */
    public final Y8.b f16184b;

    public f(T8.f fVar, Y8.b bVar) {
        this.f16183a = fVar;
        this.f16184b = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r5, java.lang.String r6, Cj.c r7) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U8.f.a(java.lang.String, java.lang.String, Cj.c):java.lang.Object");
    }

    public final m b(C2875g c2875g) {
        String message = c2875g.getMessage();
        if (message == null) {
            message = c2875g.f41868a.f41865a;
        }
        this.f16184b.b("Respond challenge request failed", "REMEMBER_ME_RESPOND_CHALLENGE_FAILED", message, null);
        return new m(null, c2875g);
    }
}
