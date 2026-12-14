package d9;

import A0.M;
import A0.P;
import am.y;
import b9.EnumC1487G;
import c9.i;
import c9.j;
import c9.l;
import d1.C2833d;
import d1.C2836g;
import d1.E;
import h0.InterfaceC3500o;
import h1.AbstractC3530i;
import h1.C3515A;
import h1.C3534m;
import h1.o;
import h1.p;
import h1.s;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import o1.C4464a;
import o1.C4475l;

/* renamed from: d9.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2870b {

    /* renamed from: a, reason: collision with root package name */
    public static final c9.a f41851a = new c9.a(4, 4, 4, 4);

    /* renamed from: b, reason: collision with root package name */
    public static final c9.a f41852b = new c9.a(8, 8, 8, 8);

    public static final long a(c9.c cVar) {
        Intrinsics.d(cVar, "<this>");
        return M.d(cVar.f23613a.f23603d);
    }

    public static final String b(C2876h c2876h, y resId, InterfaceC3500o interfaceC3500o) {
        Intrinsics.d(c2876h, "<this>");
        Intrinsics.d(resId, "resId");
        return c2876h.b(resId, "%s", interfaceC3500o, 48);
    }

    public static final long c(c9.c cVar) {
        Intrinsics.d(cVar, "<this>");
        return M.d(cVar.f23613a.f23600a);
    }

    public static final C2836g d(String emboldenPartialText, long j10, String boldText) {
        Intrinsics.d(emboldenPartialText, "$this$emboldenPartialText");
        Intrinsics.d(boldText, "boldText");
        C2833d c2833d = new C2833d();
        List Q12 = StringsKt.Q1(emboldenPartialText, new String[]{"%s"}, 0, 6);
        c2833d.b((String) Q12.get(0));
        if (StringsKt.w1(emboldenPartialText, "%s", false)) {
            int f6 = c2833d.f(new E(j10, 0L, s.f46069i, (o) null, (p) null, (AbstractC3530i) null, (String) null, 0L, (C4464a) null, (o1.p) null, (k1.b) null, 0L, (C4475l) null, (P) null, 65530));
            try {
                c2833d.b(boldText);
                Unit unit = Unit.INSTANCE;
            } finally {
                c2833d.d(f6);
            }
        }
        if (Q12.size() > 1) {
            c2833d.b((String) Q12.get(1));
        }
        return c2833d.g();
    }

    public static EnumC1487G e(y resId) {
        Intrinsics.d(resId, "resId");
        if (Intrinsics.areEqual(resId, (y) W8.d.f17788p.getValue())) {
            return EnumC1487G.f22913f;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17790r.getValue())) {
            return EnumC1487G.f22914g;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17789q.getValue())) {
            return EnumC1487G.f22915h;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17787o.getValue())) {
            return EnumC1487G.f22916i;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.n.getValue())) {
            return EnumC1487G.f22917j;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17791s.getValue())) {
            return EnumC1487G.f22918k;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17792t.getValue())) {
            return EnumC1487G.f22919l;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17774E.getValue())) {
            return EnumC1487G.f22908a;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17793v.getValue())) {
            return EnumC1487G.f22909b;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.u.getValue())) {
            return EnumC1487G.f22910c;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17775a.getValue())) {
            return EnumC1487G.f22912e;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17777c.getValue())) {
            return EnumC1487G.m;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17776b.getValue())) {
            return EnumC1487G.n;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17781g.getValue())) {
            return EnumC1487G.f22920o;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17782h.getValue())) {
            return EnumC1487G.f22921p;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17784j.getValue())) {
            return EnumC1487G.f22922q;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17778d.getValue())) {
            return EnumC1487G.f22923r;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17779e.getValue())) {
            return EnumC1487G.f22924s;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17780f.getValue())) {
            return EnumC1487G.f22925t;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17783i.getValue())) {
            return EnumC1487G.u;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17786l.getValue())) {
            return EnumC1487G.f22926v;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17795x.getValue())) {
            return EnumC1487G.f22911d;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.m.getValue())) {
            return EnumC1487G.f22927w;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17797z.getValue())) {
            return EnumC1487G.f22928x;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17796y.getValue())) {
            return EnumC1487G.f22929y;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17771B.getValue())) {
            return EnumC1487G.f22930z;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17770A.getValue())) {
            return EnumC1487G.f22903A;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17773D.getValue())) {
            return EnumC1487G.f22904B;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17772C.getValue())) {
            return EnumC1487G.f22905C;
        }
        if (Intrinsics.areEqual(resId, (y) W8.d.f17794w.getValue())) {
            return EnumC1487G.f22906D;
        }
        return null;
    }

    public static final long f(c9.c cVar) {
        Intrinsics.d(cVar, "<this>");
        return M.d(cVar.f23613a.f23602c);
    }

    public static final long g(c9.c cVar) {
        Intrinsics.d(cVar, "<this>");
        return M.d(cVar.f23613a.f23605f);
    }

    public static final long h(c9.c cVar) {
        Intrinsics.d(cVar, "<this>");
        return M.d(cVar.f23613a.f23606g);
    }

    public static final AbstractC3530i i(Ol.d dVar) {
        Intrinsics.d(dVar, "<this>");
        if (dVar instanceof c9.g) {
            return AbstractC3530i.f46042a;
        }
        if (dVar instanceof j) {
            return AbstractC3530i.f46044c;
        }
        if (dVar instanceof i) {
            return AbstractC3530i.f46043b;
        }
        if (dVar instanceof c9.h) {
            return AbstractC3530i.f46045d;
        }
        if (dVar instanceof c9.e) {
            return AbstractC3530i.f46046e;
        }
        if (!(dVar instanceof c9.f)) {
            throw new NoWhenBranchMatchedException();
        }
        c9.f fVar = (c9.f) dVar;
        int i10 = fVar.f23624b;
        s sVar = s.f46066f;
        C3515A g8 = io.sentry.config.a.g(i10, sVar, 0, 12);
        Integer num = fVar.f23625c;
        C3515A g9 = num != null ? io.sentry.config.a.g(num.intValue(), sVar, 1, 8) : null;
        Integer num2 = fVar.f23626d;
        C3515A g10 = num2 != null ? io.sentry.config.a.g(num2.intValue(), s.f46065e, 0, 12) : null;
        Integer num3 = fVar.f23627e;
        C3515A g11 = num3 != null ? io.sentry.config.a.g(num3.intValue(), s.f46067g, 0, 12) : null;
        Integer num4 = fVar.f23628f;
        C3515A g12 = num4 != null ? io.sentry.config.a.g(num4.intValue(), s.f46068h, 0, 12) : null;
        Integer num5 = fVar.f23629g;
        C3515A g13 = num5 != null ? io.sentry.config.a.g(num5.intValue(), s.f46069i, 0, 12) : null;
        Integer num6 = fVar.f23630h;
        return new C3534m(CollectionsKt.Y(g8, g9, g10, g11, g12, g13, num6 != null ? io.sentry.config.a.g(num6.intValue(), s.f46070j, 0, 12) : null));
    }

    public static final s j(l lVar) {
        Intrinsics.d(lVar, "<this>");
        int ordinal = lVar.ordinal();
        if (ordinal == 0) {
            s sVar = s.f46062b;
            return s.f46065e;
        }
        if (ordinal == 1) {
            s sVar2 = s.f46062b;
            return s.f46066f;
        }
        if (ordinal == 2) {
            s sVar3 = s.f46062b;
            return s.f46067g;
        }
        if (ordinal == 3) {
            s sVar4 = s.f46062b;
            return s.f46068h;
        }
        if (ordinal == 4) {
            s sVar5 = s.f46062b;
            return s.f46069i;
        }
        if (ordinal != 5) {
            throw new NoWhenBranchMatchedException();
        }
        s sVar6 = s.f46062b;
        return s.f46070j;
    }
}
