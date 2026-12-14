package dg;

import com.incognia.internal.APn;
import com.incognia.internal.b8P;
import com.incognia.internal.d7p;
import com.incognia.internal.e7L;
import com.incognia.internal.gzW;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: dg.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2968D implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42485a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f42486b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42487c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f42488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f42489e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f42490f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f42491g;

    public /* synthetic */ C2968D(b8P b8p, e7L e7l, Map map, Object obj, boolean z5, APn aPn) {
        this.f42487c = b8p;
        this.f42488d = e7l;
        this.f42489e = map;
        this.f42490f = obj;
        this.f42486b = z5;
        this.f42491g = aPn;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42485a) {
            case 0:
                b8P.b((b8P) this.f42487c, (e7L) this.f42488d, (Map) this.f42489e, this.f42490f, this.f42486b, (APn) this.f42491g);
                break;
            default:
                gzW.b((Function1) this.f42487c, this.f42486b, (gzW) this.f42488d, (List) this.f42489e, (List) this.f42490f, (List) this.f42491g);
                break;
        }
    }

    public /* synthetic */ C2968D(Function1 function1, boolean z5, gzW gzw, List list, List list2, List list3) {
        this.f42487c = function1;
        this.f42486b = z5;
        this.f42488d = gzw;
        this.f42489e = list;
        this.f42490f = list2;
        this.f42491g = list3;
    }
}
