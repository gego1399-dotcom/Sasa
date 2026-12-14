package dg;

import com.incognia.internal.K4F;
import com.incognia.internal.LoK;
import com.incognia.internal.MDG;
import com.incognia.internal.d7p;
import com.incognia.internal.hp;
import com.incognia.internal.rCM;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: dg.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C2982m implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42581a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f42582b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42583c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f42584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f42585e;

    public /* synthetic */ C2982m(K4F k4f, List list, hp hpVar, Function1 function1) {
        this.f42583c = k4f;
        this.f42582b = list;
        this.f42584d = hpVar;
        this.f42585e = function1;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42581a) {
            case 0:
                LoK.b((K4F) this.f42583c, this.f42582b, (hp) this.f42584d, (Function1) this.f42585e);
                break;
            default:
                MDG.W((MDG) this.f42583c, (String) this.f42584d, this.f42582b, (rCM) this.f42585e);
                break;
        }
    }

    public /* synthetic */ C2982m(MDG mdg, String str, List list, rCM rcm) {
        this.f42583c = mdg;
        this.f42584d = str;
        this.f42582b = list;
        this.f42585e = rcm;
    }
}
