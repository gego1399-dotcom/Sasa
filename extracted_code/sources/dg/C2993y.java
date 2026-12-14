package dg;

import com.incognia.internal.Gg;
import com.incognia.internal.XO;
import com.incognia.internal.qv;

/* renamed from: dg.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2993y implements XO {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42609a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Gg f42610b;

    public /* synthetic */ C2993y(Gg gg2, int i10) {
        this.f42609a = i10;
        this.f42610b = gg2;
    }

    @Override // com.incognia.internal.XO
    public final void b() {
        switch (this.f42609a) {
            case 0:
                com.incognia.internal.T.b((com.incognia.internal.T) this.f42610b);
                break;
            default:
                qv.b((qv) this.f42610b);
                break;
        }
    }
}
