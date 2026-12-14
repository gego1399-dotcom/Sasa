package W3;

import Rj.InterfaceC0848d;
import V3.F;
import p0.C4557b;

/* loaded from: classes3.dex */
public final class j extends F {

    /* renamed from: g, reason: collision with root package name */
    public final i f17480g;

    /* renamed from: h, reason: collision with root package name */
    public final C4557b f17481h;

    public j(i iVar, String str, C4557b c4557b) {
        super(iVar, -1, str);
        this.f17480g = iVar;
        this.f17481h = c4557b;
    }

    @Override // V3.F
    public final V3.E a() {
        return (h) super.a();
    }

    @Override // V3.F
    public final V3.E c() {
        return new h(this.f17480g, this.f17481h);
    }

    public j(i iVar, InterfaceC0848d interfaceC0848d, C4557b c4557b) {
        super(iVar, interfaceC0848d, kotlin.collections.t.f50853a);
        this.f17480g = iVar;
        this.f17481h = c4557b;
    }
}
