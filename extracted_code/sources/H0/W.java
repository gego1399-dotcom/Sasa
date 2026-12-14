package h0;

import k0.InterfaceC3999b;
import kotlin.jvm.internal.Intrinsics;
import m0.C4181b;
import m0.C4189j;
import n0.C4333a;
import n0.C4334b;
import o0.C4463b;

/* loaded from: classes3.dex */
public final class W implements Aj.j, I0 {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ W f45772b = new W(0);

    /* renamed from: c, reason: collision with root package name */
    public static final W f45773c = new W(1);

    /* renamed from: d, reason: collision with root package name */
    public static final W f45774d = new W(2);

    /* renamed from: e, reason: collision with root package name */
    public static final W f45775e = new W(3);

    /* renamed from: f, reason: collision with root package name */
    public static final W f45776f = new W(4);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45777a;

    public /* synthetic */ W(int i10) {
        this.f45777a = i10;
    }

    public static final void b(W w6) {
        gl.l0 l0Var;
        InterfaceC3999b interfaceC3999b;
        C4334b c4334b;
        gl.l0 l0Var2 = C3505q0.f45879y;
        do {
            l0Var = C3505q0.f45879y;
            interfaceC3999b = (InterfaceC3999b) l0Var.getValue();
            c4334b = (C4334b) interfaceC3999b;
            C4181b c4181b = c4334b.f52130c;
            C4333a c4333a = (C4333a) c4181b.get(w6);
            if (c4333a != null) {
                Object obj = c4333a.f52125a;
                Object obj2 = c4333a.f52126b;
                C4189j c4189j = c4181b.f51570a;
                C4189j v10 = c4189j.v(w6 != null ? w6.hashCode() : 0, 0, w6);
                if (c4189j != v10) {
                    c4181b = v10 == null ? C4181b.f51569c : new C4181b(v10, c4181b.f51571b - 1);
                }
                C4463b c4463b = C4463b.f53318a;
                if (obj != c4463b) {
                    Object obj3 = c4181b.get(obj);
                    Intrinsics.checkNotNull(obj3);
                    c4181b = c4181b.a(obj, new C4333a(((C4333a) obj3).f52125a, obj2));
                }
                if (obj2 != c4463b) {
                    Object obj4 = c4181b.get(obj2);
                    Intrinsics.checkNotNull(obj4);
                    c4181b = c4181b.a(obj2, new C4333a(obj, ((C4333a) obj4).f52126b));
                }
                Object obj5 = obj != c4463b ? c4334b.f52128a : obj2;
                if (obj2 != c4463b) {
                    obj = c4334b.f52129b;
                }
                c4334b = new C4334b(obj5, obj, c4181b);
            }
            if (interfaceC3999b == c4334b) {
                return;
            }
        } while (!l0Var.h(interfaceC3999b, c4334b));
    }

    @Override // h0.I0
    public boolean a(Object obj, Object obj2) {
        switch (this.f45777a) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return Intrinsics.areEqual(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f45777a) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
            case 5:
            default:
                return super.toString();
            case 4:
                return "StructuralEqualityPolicy";
            case 6:
                return "Empty";
        }
    }
}
