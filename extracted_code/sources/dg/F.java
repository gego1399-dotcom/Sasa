package dg;

import com.incognia.internal.Gg;
import com.incognia.internal.YKm;
import com.incognia.internal.cFV;
import com.incognia.internal.eW;
import com.incognia.internal.gx0;

/* loaded from: classes.dex */
public final /* synthetic */ class F implements YKm {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Gg f42495b;

    public /* synthetic */ F(Gg gg2, int i10) {
        this.f42494a = i10;
        this.f42495b = gg2;
    }

    @Override // com.incognia.internal.YKm
    public final void b(boolean z5) {
        switch (this.f42494a) {
            case 0:
                cFV.b((cFV) this.f42495b, z5);
                break;
            case 1:
                eW.b((eW) this.f42495b, z5);
                break;
            default:
                gx0.b((gx0) this.f42495b, z5);
                break;
        }
    }
}
