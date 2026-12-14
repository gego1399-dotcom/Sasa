package dg;

import com.incognia.internal.Gg;
import com.incognia.internal.L8H;
import com.incognia.internal.PIe;
import com.incognia.internal.cFV;
import com.incognia.internal.d7p;
import com.incognia.internal.wKp;
import java.io.Serializable;

/* renamed from: dg.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C2980k implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42576a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f42577b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Gg f42578c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f42579d;

    public /* synthetic */ C2980k(Gg gg2, Serializable serializable, boolean z5, int i10) {
        this.f42576a = i10;
        this.f42578c = gg2;
        this.f42579d = serializable;
        this.f42577b = z5;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42576a) {
            case 0:
                L8H.b((L8H) this.f42578c, (Throwable) this.f42579d, this.f42577b);
                break;
            case 1:
                L8H.b(this.f42577b, (PIe) this.f42579d, (L8H) this.f42578c);
                break;
            default:
                wKp.b((cFV) this.f42578c, (String) this.f42579d, this.f42577b);
                break;
        }
    }

    public /* synthetic */ C2980k(boolean z5, PIe pIe, L8H l8h) {
        this.f42576a = 1;
        this.f42577b = z5;
        this.f42579d = pIe;
        this.f42578c = l8h;
    }
}
