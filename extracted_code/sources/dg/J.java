package dg;

import com.incognia.internal.d7p;
import com.incognia.internal.eW;
import java.util.List;

/* loaded from: classes4.dex */
public final /* synthetic */ class J implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42503a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ eW f42504b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f42505c;

    public /* synthetic */ J(eW eWVar, List list, int i10) {
        this.f42503a = i10;
        this.f42504b = eWVar;
        this.f42505c = list;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42503a) {
            case 0:
                eW.W(this.f42504b, this.f42505c);
                break;
            default:
                eW.sVU(this.f42504b, this.f42505c);
                break;
        }
    }
}
