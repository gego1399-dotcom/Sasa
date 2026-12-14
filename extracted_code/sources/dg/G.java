package dg;

import com.incognia.internal.d7p;
import com.incognia.internal.d94;
import com.incognia.internal.pYm;

/* loaded from: classes.dex */
public final /* synthetic */ class G implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42496a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d94 f42497b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pYm f42498c;

    public /* synthetic */ G(d94 d94Var, pYm pym, int i10) {
        this.f42496a = i10;
        this.f42497b = d94Var;
        this.f42498c = pym;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42496a) {
            case 0:
                d94.b(this.f42497b, this.f42498c);
                break;
            default:
                d94.W(this.f42497b, this.f42498c);
                break;
        }
    }
}
