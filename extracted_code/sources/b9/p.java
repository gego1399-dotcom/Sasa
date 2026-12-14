package B9;

import android.content.Context;
import da.C2877a;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import rh.C4724c;
import rh.InterfaceC4723b;

/* loaded from: classes3.dex */
public final class p implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1749a;

    /* renamed from: b, reason: collision with root package name */
    public final C4724c f1750b;

    /* renamed from: c, reason: collision with root package name */
    public final C4724c f1751c;

    public /* synthetic */ p(Tc.e eVar, C4724c c4724c, C4724c c4724c2, int i10) {
        this.f1749a = i10;
        this.f1750b = c4724c;
        this.f1751c = c4724c2;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f1749a) {
            case 0:
                Context context = (Context) this.f1750b.f54621a;
                Map map = (Map) this.f1751c.f54621a;
                Intrinsics.d(context, "context");
                return new C2877a(context, map);
            case 1:
                Context context2 = (Context) this.f1750b.f54621a;
                Map map2 = (Map) this.f1751c.f54621a;
                Intrinsics.d(context2, "context");
                return new m(context2, map2, 0);
            default:
                Context context3 = (Context) this.f1750b.f54621a;
                Map map3 = (Map) this.f1751c.f54621a;
                Intrinsics.d(context3, "context");
                return new m(context3, map3, 3);
        }
    }

    public p(C4724c c4724c, C4724c c4724c2) {
        this.f1749a = 2;
        this.f1750b = c4724c;
        this.f1751c = c4724c2;
    }
}
