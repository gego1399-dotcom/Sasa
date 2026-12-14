package B9;

import android.content.Context;
import com.checkout.components.interfaces.component.CardCvvComponentFactory;
import da.C2877a;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p9.C4567a;
import rh.C4724c;
import rh.InterfaceC4723b;

/* loaded from: classes3.dex */
public final class h implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1737a;

    /* renamed from: b, reason: collision with root package name */
    public final C4724c f1738b;

    /* renamed from: c, reason: collision with root package name */
    public final C4724c f1739c;

    public /* synthetic */ h(Object obj, C4724c c4724c, C4724c c4724c2, int i10) {
        this.f1737a = i10;
        this.f1738b = c4724c;
        this.f1739c = c4724c2;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f1737a) {
            case 0:
                CardCvvComponentFactory cardCvvComponentFactory = (CardCvvComponentFactory) this.f1738b.f54621a;
                F9.c cVar = (F9.c) this.f1739c.f54621a;
                return new C4567a(cardCvvComponentFactory, cVar != null ? cVar.f5009f : false);
            case 1:
                Context context = (Context) this.f1738b.f54621a;
                Map map = (Map) this.f1739c.f54621a;
                Intrinsics.d(context, "context");
                return new C2877a(context, map);
            default:
                Context context2 = (Context) this.f1738b.f54621a;
                Map map2 = (Map) this.f1739c.f54621a;
                Intrinsics.d(context2, "context");
                return new m(context2, map2, 1);
        }
    }

    public h(C4724c c4724c, C4724c c4724c2) {
        this.f1737a = 1;
        this.f1738b = c4724c;
        this.f1739c = c4724c2;
    }
}
