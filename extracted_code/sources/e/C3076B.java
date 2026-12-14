package e;

import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;

/* renamed from: e.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3076B implements InterfaceC1347v, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f43052a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.r f43053b;

    public C3076B(x xVar, C3077C c3077c, androidx.lifecycle.r rVar) {
        this.f43052a = xVar;
        this.f43053b = rVar;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        EnumC1342p enumC1342p2 = EnumC1342p.ON_START;
        x xVar = this.f43052a;
        if (enumC1342p == enumC1342p2) {
            xVar.g(true);
        } else if (enumC1342p == EnumC1342p.ON_STOP) {
            xVar.g(false);
        }
        if (enumC1342p == EnumC1342p.ON_DESTROY) {
            xVar.e();
            this.f43053b.c(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f43053b.c(this);
    }
}
