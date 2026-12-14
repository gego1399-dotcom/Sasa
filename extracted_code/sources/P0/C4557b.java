package p0;

import B.C0174z0;
import F.C0361u0;
import I.E;
import Kj.l;
import Kj.n;
import Kj.o;
import Kj.p;
import Kj.q;
import Kj.r;
import Kj.s;
import Kj.t;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: p0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4557b implements Function2, n, o, p, q, r, s, t, Kj.a, Kj.b, Kj.d, Kj.e, Kj.f, Kj.g, Kj.h, Kj.i, Kj.j, Kj.k, l {

    /* renamed from: a, reason: collision with root package name */
    public final int f53777a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f53778b;

    /* renamed from: c, reason: collision with root package name */
    public Object f53779c;

    /* renamed from: d, reason: collision with root package name */
    public C3497m0 f53780d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f53781e;

    public C4557b(boolean z5, int i10, Object obj) {
        this.f53777a = i10;
        this.f53778b = z5;
        this.f53779c = obj;
    }

    public final Object a(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(this.f53777a);
        f(c3507s);
        int a2 = i10 | (c3507s.f(this) ? h.a(2, 0) : h.a(1, 0));
        Object obj = this.f53779c;
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        A.e(2, obj);
        Object invoke = ((Function2) obj).invoke(c3507s, Integer.valueOf(a2));
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0361u0(2, this, C4557b.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, 1);
        }
        return invoke;
    }

    public final Object b(Object obj, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(this.f53777a);
        f(c3507s);
        int a2 = c3507s.f(this) ? h.a(2, 1) : h.a(1, 1);
        Object obj2 = this.f53779c;
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        A.e(3, obj2);
        Object invoke = ((n) obj2).invoke(obj, c3507s, Integer.valueOf(a2 | i10));
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(this, obj, i10, 15);
        }
        return invoke;
    }

    public final Object d(Object obj, Object obj2, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(this.f53777a);
        f(c3507s);
        int a2 = c3507s.f(this) ? h.a(2, 2) : h.a(1, 2);
        Object obj3 = this.f53779c;
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        A.e(4, obj3);
        Object invoke = ((o) obj3).invoke(obj, obj2, c3507s, Integer.valueOf(a2 | i10));
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(this, obj, obj2, i10, 13);
        }
        return invoke;
    }

    public final Object e(Object obj, Object obj2, Object obj3, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(this.f53777a);
        f(c3507s);
        int a2 = c3507s.f(this) ? h.a(2, 3) : h.a(1, 3);
        Object obj4 = this.f53779c;
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        A.e(5, obj4);
        Object k10 = ((p) obj4).k(obj, obj2, obj3, c3507s, Integer.valueOf(a2 | i10));
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new E(this, obj, obj2, obj3, i10);
        }
        return k10;
    }

    public final void f(InterfaceC3500o interfaceC3500o) {
        C3507s c3507s;
        C3497m0 w6;
        if (!this.f53778b || (w6 = (c3507s = (C3507s) interfaceC3500o).w()) == null) {
            return;
        }
        c3507s.getClass();
        w6.f45844b |= 1;
        if (h.e(this.f53780d, w6)) {
            this.f53780d = w6;
            return;
        }
        ArrayList arrayList = this.f53781e;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.f53781e = arrayList2;
            arrayList2.add(w6);
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (h.e((C3497m0) arrayList.get(i10), w6)) {
                arrayList.set(i10, w6);
                return;
            }
        }
        arrayList.add(w6);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a((InterfaceC3500o) obj, ((Number) obj2).intValue());
    }

    @Override // Kj.p
    public final /* bridge */ /* synthetic */ Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return e(obj, obj2, obj3, (InterfaceC3500o) obj4, ((Number) obj5).intValue());
    }

    @Override // Kj.n
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return b(obj, (InterfaceC3500o) obj2, ((Number) obj3).intValue());
    }

    @Override // Kj.o
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return d(obj, obj2, (InterfaceC3500o) obj3, ((Number) obj4).intValue());
    }
}
