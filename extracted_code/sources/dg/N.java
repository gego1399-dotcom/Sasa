package dg;

import com.incognia.internal.AZ;
import com.incognia.internal.Me;
import com.incognia.internal.d7p;
import com.incognia.internal.gzW;
import com.incognia.internal.jNy;
import com.incognia.internal.rCM;
import com.incognia.internal.vC;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class N implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42515a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f42516b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f42517c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f42518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f42519e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f42520f;

    public /* synthetic */ N(List list, Function1 function1, boolean z5, gzW gzw, rCM rcm) {
        this.f42517c = list;
        this.f42518d = function1;
        this.f42516b = z5;
        this.f42519e = gzw;
        this.f42520f = rcm;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42515a) {
            case 0:
                gzW.b(this.f42517c, (Function1) this.f42518d, this.f42516b, (gzW) this.f42519e, (rCM) this.f42520f);
                break;
            default:
                vC.b(this.f42516b, this.f42517c, (Me) this.f42518d, (AZ) this.f42519e, (jNy) this.f42520f);
                break;
        }
    }

    public /* synthetic */ N(boolean z5, List list, Me me2, AZ az, jNy jny) {
        this.f42516b = z5;
        this.f42517c = list;
        this.f42518d = me2;
        this.f42519e = az;
        this.f42520f = jny;
    }
}
