package ba;

import Kj.o;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Unit;
import p0.C4557b;

/* renamed from: ba.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1511d implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f22978a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4557b f22979b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22980c;

    public C1511d(List list, C4557b c4557b, int i10) {
        this.f22978a = list;
        this.f22979b = c4557b;
        this.f22980c = i10;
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
            Object obj5 = this.f22978a.get(intValue);
            c3507s.W(-952435834);
            this.f22979b.invoke(obj5, c3507s, Integer.valueOf(this.f22980c & 8));
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
