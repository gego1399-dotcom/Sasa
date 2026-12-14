package y4;

import java.util.ArrayList;
import y.C5263f;

/* loaded from: classes3.dex */
public final class w extends v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5263f f58346a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f58347b;

    public w(x xVar, C5263f c5263f) {
        this.f58347b = xVar;
        this.f58346a = c5263f;
    }

    @Override // y4.v, y4.s
    public final void d(u uVar) {
        ((ArrayList) this.f58346a.get(this.f58347b.f58349b)).remove(uVar);
        uVar.B(this);
    }
}
