package jb;

import Gl.C;
import java.util.Set;

/* loaded from: classes.dex */
public final class o implements gb.g {

    /* renamed from: a, reason: collision with root package name */
    public final Set f50010a;

    /* renamed from: b, reason: collision with root package name */
    public final i f50011b;

    /* renamed from: c, reason: collision with root package name */
    public final p f50012c;

    public o(Set set, i iVar, p pVar) {
        this.f50010a = set;
        this.f50011b = iVar;
        this.f50012c = pVar;
    }

    public final C a(String str, gb.c cVar, gb.f fVar) {
        Set set = this.f50010a;
        if (!set.contains(cVar)) {
            throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, set));
        }
        return new C(this.f50011b, str, cVar, fVar, this.f50012c, 6);
    }
}
