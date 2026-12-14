package M9;

import A0.C0070n;
import Kj.o;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Unit;
import t0.C4834o;
import t0.InterfaceC4837r;
import v9.n;

/* loaded from: classes3.dex */
public final class d implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f10235a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O8.a f10236b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B9.c f10237c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0070n f10238d;

    public d(List list, O8.a aVar, B9.c cVar, C0070n c0070n) {
        this.f10235a = list;
        this.f10236b = aVar;
        this.f10237c = cVar;
        this.f10238d = c0070n;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i10;
        K.d dVar = (K.d) obj;
        int intValue = ((Number) obj2).intValue();
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i10 = (((C3507s) interfaceC3500o).f(dVar) ? 4 : 2) | intValue2;
        } else {
            i10 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i10 |= ((C3507s) interfaceC3500o).d(intValue) ? 32 : 16;
        }
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(i10 & 1, (i10 & 147) != 146)) {
            n nVar = (n) this.f10235a.get(intValue);
            c3507s.W(-431739555);
            int i11 = nVar.f56751a;
            int i12 = nVar.f56752b;
            int i13 = nVar.f56753c;
            InterfaceC4837r i14 = androidx.compose.foundation.layout.b.i(C4834o.f54997a, BitmapDescriptorFactory.HUE_RED, 32, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
            O8.a aVar = this.f10236b;
            b.a(this.f10237c, this.f10238d, i11, aVar.a(i12), aVar.a(i13), i14, c3507s, 196608);
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
