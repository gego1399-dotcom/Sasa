package B8;

import Gl.C;
import Gl.I;
import Gl.u;
import Gl.v;
import Ll.f;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1678a;

    public /* synthetic */ a(int i10) {
        this.f1678a = i10;
    }

    @Override // Gl.v
    public final I intercept(u uVar) {
        switch (this.f1678a) {
            case 0:
                f fVar = (f) uVar;
                C b7 = fVar.f9903e.b();
                b7.h("User-Agent", Q8.a.f12793b);
                return fVar.b(b7.b());
            case 1:
                f fVar2 = (f) uVar;
                C b8 = fVar2.f9903e.b();
                b8.h("User-Agent", Q8.a.f12793b);
                return fVar2.b(b8.b());
            default:
                f fVar3 = (f) uVar;
                C b10 = fVar3.f9903e.b();
                b10.h("User-Agent", Q8.a.f12793b);
                return fVar3.b(b10.b());
        }
    }
}
