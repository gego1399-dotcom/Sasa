package B;

import V7.C1007l;
import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: B.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0128c {

    /* renamed from: a, reason: collision with root package name */
    public final Q0 f1132a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1133b;

    /* renamed from: c, reason: collision with root package name */
    public final C0150n f1134c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC3475b0 f1135d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC3475b0 f1136e;

    /* renamed from: f, reason: collision with root package name */
    public final W f1137f;

    /* renamed from: g, reason: collision with root package name */
    public final C0149m0 f1138g;

    /* renamed from: h, reason: collision with root package name */
    public final AbstractC0159s f1139h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC0159s f1140i;

    /* renamed from: j, reason: collision with root package name */
    public final AbstractC0159s f1141j;

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC0159s f1142k;

    public C0128c(Object obj, Q0 q02, Object obj2) {
        this.f1132a = q02;
        this.f1133b = obj2;
        C0150n c0150n = new C0150n(q02, obj, null, 60);
        this.f1134c = c0150n;
        this.f1135d = androidx.compose.runtime.d.j(Boolean.FALSE);
        this.f1136e = androidx.compose.runtime.d.j(obj);
        this.f1137f = new W();
        this.f1138g = new C0149m0(obj2);
        AbstractC0159s abstractC0159s = c0150n.f1236c;
        boolean z5 = abstractC0159s instanceof C0152o;
        AbstractC0159s abstractC0159s2 = z5 ? AbstractC0130d.f1150e : abstractC0159s instanceof C0154p ? AbstractC0130d.f1151f : abstractC0159s instanceof C0156q ? AbstractC0130d.f1152g : AbstractC0130d.f1153h;
        this.f1139h = abstractC0159s2;
        AbstractC0159s abstractC0159s3 = z5 ? AbstractC0130d.f1146a : abstractC0159s instanceof C0154p ? AbstractC0130d.f1147b : abstractC0159s instanceof C0156q ? AbstractC0130d.f1148c : AbstractC0130d.f1149d;
        this.f1140i = abstractC0159s3;
        this.f1141j = abstractC0159s2;
        this.f1142k = abstractC0159s3;
    }

    public static final Object a(C0128c c0128c, Object obj) {
        Q0 q02 = c0128c.f1132a;
        AbstractC0159s abstractC0159s = c0128c.f1142k;
        AbstractC0159s abstractC0159s2 = c0128c.f1141j;
        if (!Intrinsics.areEqual(abstractC0159s2, c0128c.f1139h) || !Intrinsics.areEqual(abstractC0159s, c0128c.f1140i)) {
            AbstractC0159s abstractC0159s3 = (AbstractC0159s) q02.f1066a.invoke(obj);
            int b7 = abstractC0159s3.b();
            boolean z5 = false;
            for (int i10 = 0; i10 < b7; i10++) {
                if (abstractC0159s3.a(i10) < abstractC0159s2.a(i10) || abstractC0159s3.a(i10) > abstractC0159s.a(i10)) {
                    abstractC0159s3.e(androidx.room.I.T(abstractC0159s3.a(i10), abstractC0159s2.a(i10), abstractC0159s.a(i10)), i10);
                    z5 = true;
                }
            }
            if (z5) {
                return q02.f1067b.invoke(abstractC0159s3);
            }
        }
        return obj;
    }

    public static final void b(C0128c c0128c) {
        C0150n c0150n = c0128c.f1134c;
        c0150n.f1236c.d();
        c0150n.f1237d = Long.MIN_VALUE;
        ((h0.H0) c0128c.f1135d).setValue(Boolean.FALSE);
    }

    public static Object c(C0128c c0128c, Object obj, InterfaceC0148m interfaceC0148m, Continuation continuation, int i10) {
        if ((i10 & 2) != 0) {
            interfaceC0148m = c0128c.f1138g;
        }
        InterfaceC0148m interfaceC0148m2 = interfaceC0148m;
        Object invoke = c0128c.f1132a.f1067b.invoke(c0128c.f1134c.f1236c);
        Object d7 = c0128c.d();
        Q0 q02 = c0128c.f1132a;
        return W.a(c0128c.f1137f, new C0126b(c0128c, invoke, new C0170x0(interfaceC0148m2, q02, d7, obj, (AbstractC0159s) q02.f1066a.invoke(invoke)), c0128c.f1134c.f1237d, null), continuation);
    }

    public final Object d() {
        return ((h0.H0) this.f1134c.f1235b).getValue();
    }

    public final Object e(Object obj, Continuation continuation) {
        Object a2 = W.a(this.f1137f, new C1007l(this, obj, null, 2), continuation);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Unit.INSTANCE;
    }

    public /* synthetic */ C0128c(Object obj, Q0 q02, Object obj2, int i10) {
        this(obj, q02, (i10 & 4) != 0 ? null : obj2);
    }
}
