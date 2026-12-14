package Dk;

import Qk.AbstractC0744z;
import Qk.U;
import Qk.X;
import ak.InterfaceC1173Q;
import ak.InterfaceC1188g;
import bk.InterfaceC1536h;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.huawei.hms.flutter.map.constants.Param;
import h1.AbstractC3533l;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class d extends X {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3577b;

    /* renamed from: c, reason: collision with root package name */
    public final X f3578c;

    public /* synthetic */ d(X x10, int i10) {
        this.f3577b = i10;
        this.f3578c = x10;
    }

    @Override // Qk.X
    public boolean a() {
        switch (this.f3577b) {
            case 0:
                return this.f3578c.a();
            default:
                return super.a();
        }
    }

    @Override // Qk.X
    public boolean b() {
        switch (this.f3577b) {
            case 0:
                return true;
            default:
                return super.b();
        }
    }

    @Override // Qk.X
    public final InterfaceC1536h c(InterfaceC1536h annotations) {
        switch (this.f3577b) {
            case 0:
                Intrinsics.d(annotations, "annotations");
                break;
            default:
                Intrinsics.d(annotations, "annotations");
                break;
        }
        return this.f3578c.c(annotations);
    }

    @Override // Qk.X
    public final U d(AbstractC0744z abstractC0744z) {
        switch (this.f3577b) {
            case 0:
                U d7 = this.f3578c.d(abstractC0744z);
                if (d7 == null) {
                    return null;
                }
                InterfaceC1188g j10 = abstractC0744z.x().j();
                return AbstractC2093y.q(d7, j10 instanceof InterfaceC1173Q ? (InterfaceC1173Q) j10 : null);
            default:
                return this.f3578c.d(abstractC0744z);
        }
    }

    @Override // Qk.X
    public final boolean e() {
        switch (this.f3577b) {
        }
        return this.f3578c.e();
    }

    @Override // Qk.X
    public final AbstractC0744z f(int i10, AbstractC0744z topLevelType) {
        switch (this.f3577b) {
            case 0:
                Intrinsics.d(topLevelType, "topLevelType");
                AbstractC3533l.p(i10, Param.POSITION);
                break;
            default:
                Intrinsics.d(topLevelType, "topLevelType");
                AbstractC3533l.p(i10, Param.POSITION);
                break;
        }
        return this.f3578c.f(i10, topLevelType);
    }
}
