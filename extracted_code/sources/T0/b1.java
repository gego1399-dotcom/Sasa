package T0;

import V3.AbstractC0990u;
import V3.C0983m;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1347v;
import androidx.lifecycle.InterfaceC1349x;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public final /* synthetic */ class b1 implements InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15360a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15361b;

    public /* synthetic */ b1(int i10, Object obj) {
        this.f15360a = i10;
        this.f15361b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        switch (this.f15360a) {
            case 0:
                AbstractC0891a abstractC0891a = (AbstractC0891a) this.f15361b;
                if (enumC1342p == EnumC1342p.ON_DESTROY) {
                    abstractC0891a.d();
                    break;
                }
                break;
            default:
                AbstractC0990u abstractC0990u = (AbstractC0990u) this.f15361b;
                abstractC0990u.f16727r = enumC1342p.a();
                if (abstractC0990u.f16714c != null) {
                    Iterator it = CollectionsKt.I0(abstractC0990u.f16718g).iterator();
                    while (it.hasNext()) {
                        C0983m c0983m = (C0983m) it.next();
                        c0983m.getClass();
                        c0983m.f16672d = enumC1342p.a();
                        c0983m.c();
                    }
                    break;
                }
                break;
        }
    }
}
