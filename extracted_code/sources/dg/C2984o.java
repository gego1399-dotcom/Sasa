package dg;

import com.incognia.internal.Czx;
import com.incognia.internal.JMS;
import com.incognia.internal.MDG;
import com.incognia.internal.MP;
import com.incognia.internal.Me;
import com.incognia.internal.UZb;
import com.incognia.internal.br;
import com.incognia.internal.d7p;
import com.incognia.internal.qK;
import com.incognia.internal.rCM;
import com.incognia.internal.urQ;
import com.incognia.internal.zZG;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: dg.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2984o implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42587a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42588b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42589c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f42590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f42591e;

    public /* synthetic */ C2984o(MDG mdg, String str, List list, rCM rcm) {
        this.f42587a = 1;
        this.f42588b = mdg;
        this.f42591e = str;
        this.f42589c = list;
        this.f42590d = rcm;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42587a) {
            case 0:
                MDG.b((List) this.f42589c, (Czx) this.f42591e, (MDG) this.f42588b, (rCM) this.f42590d);
                break;
            case 1:
                MDG.b((MDG) this.f42588b, (String) this.f42591e, (List) this.f42589c, (rCM) this.f42590d);
                break;
            case 2:
                UZb.b(this.f42589c, (zZG) this.f42591e, (Function1) this.f42588b, (Function1) this.f42590d);
                break;
            case 3:
                br.b((urQ) this.f42589c, (JSONObject) this.f42591e, (JMS) this.f42588b, (Function1) this.f42590d);
                break;
            default:
                qK.b(this.f42589c, (Me) this.f42591e, (MP) this.f42588b, (Function0) this.f42590d);
                break;
        }
    }

    public /* synthetic */ C2984o(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f42587a = i10;
        this.f42589c = obj;
        this.f42591e = obj2;
        this.f42588b = obj3;
        this.f42590d = obj4;
    }
}
