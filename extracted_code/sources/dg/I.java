package dg;

import com.incognia.internal.eW;
import com.incognia.internal.pYm;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class I implements pYm {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42501a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ eW f42502b;

    public /* synthetic */ I(eW eWVar, int i10) {
        this.f42501a = i10;
        this.f42502b = eWVar;
    }

    @Override // com.incognia.internal.pYm
    public final void b(List list) {
        switch (this.f42501a) {
            case 0:
                eW.f9(this.f42502b, list);
                break;
            default:
                eW.b(this.f42502b, list);
                break;
        }
    }
}
