package Ck;

import Ok.t;
import P4.y;
import ak.InterfaceC1168L;
import ak.InterfaceC1186e;
import ak.InterfaceC1190i;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final class i implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final i f2772b = new i(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2773a;

    public /* synthetic */ i(int i10) {
        this.f2773a = i10;
    }

    public static int a(InterfaceC1191j interfaceC1191j) {
        if (f.m(interfaceC1191j)) {
            return 8;
        }
        if (interfaceC1191j instanceof InterfaceC1190i) {
            return 7;
        }
        if (interfaceC1191j instanceof InterfaceC1168L) {
            return ((InterfaceC1168L) interfaceC1191j).A0() == null ? 6 : 5;
        }
        if (interfaceC1191j instanceof InterfaceC1201t) {
            return ((InterfaceC1201t) interfaceC1191j).A0() == null ? 4 : 3;
        }
        if (interfaceC1191j instanceof InterfaceC1186e) {
            return 2;
        }
        return interfaceC1191j instanceof t ? 1 : 0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer valueOf;
        switch (this.f2773a) {
            case 0:
                InterfaceC1191j interfaceC1191j = (InterfaceC1191j) obj;
                InterfaceC1191j interfaceC1191j2 = (InterfaceC1191j) obj2;
                int a2 = a(interfaceC1191j2) - a(interfaceC1191j);
                if (a2 != 0) {
                    valueOf = Integer.valueOf(a2);
                } else if (f.n(interfaceC1191j, 4) && f.n(interfaceC1191j2, 4)) {
                    valueOf = 0;
                } else {
                    int compareTo = interfaceC1191j.getName().f59215a.compareTo(interfaceC1191j2.getName().f59215a);
                    valueOf = compareTo != 0 ? Integer.valueOf(compareTo) : null;
                }
                if (valueOf != null) {
                    return valueOf.intValue();
                }
                return 0;
            default:
                return y.D(Gk.e.g((InterfaceC1186e) obj).b(), Gk.e.g((InterfaceC1186e) obj2).b());
        }
    }
}
