package Gl;

import Vl.C1014e;
import Vl.InterfaceC1020k;
import java.io.File;
import java.io.FileInputStream;
import java.util.logging.Logger;

/* loaded from: classes4.dex */
public final class E extends G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f5835a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f5836b;

    public E(w wVar, File file) {
        this.f5835a = wVar;
        this.f5836b = file;
    }

    @Override // Gl.G
    public final long a() {
        return this.f5836b.length();
    }

    @Override // Gl.G
    public final w b() {
        return this.f5835a;
    }

    @Override // Gl.G
    public final void c(InterfaceC1020k interfaceC1020k) {
        Logger logger = Vl.y.f17196a;
        C1014e c1014e = new C1014e(new FileInputStream(this.f5836b), Vl.M.f17128d);
        try {
            interfaceC1020k.S(c1014e);
            c1014e.close();
        } finally {
        }
    }
}
