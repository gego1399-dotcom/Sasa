package Qk;

import Wk.AbstractC1040a;
import Wk.AbstractC1043d;
import Wk.C1042c;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class M extends AbstractC1043d {

    /* renamed from: b, reason: collision with root package name */
    public static final io.sentry.internal.debugmeta.b f12994b = new io.sentry.internal.debugmeta.b(20);

    /* renamed from: c, reason: collision with root package name */
    public static final M f12995c = new M(CollectionsKt.emptyList());

    public M(List list) {
        this.f18049a = Wk.m.f18061a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0730k c0730k = (C0730k) it.next();
            c0730k.getClass();
            int H4 = f12994b.H(kotlin.jvm.internal.w.f50902a.b(C0730k.class));
            int f6 = this.f18049a.f();
            if (f6 != 0) {
                if (f6 == 1) {
                    AbstractC1040a abstractC1040a = this.f18049a;
                    Intrinsics.b(abstractC1040a, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                    Wk.r rVar = (Wk.r) abstractC1040a;
                    int i10 = rVar.f18072b;
                    if (i10 == H4) {
                        this.f18049a = new Wk.r(H4, c0730k);
                    } else {
                        C1042c c1042c = new C1042c();
                        c1042c.f18047a = new Object[20];
                        c1042c.f18048b = 0;
                        this.f18049a = c1042c;
                        c1042c.n(i10, rVar.f18071a);
                    }
                }
                this.f18049a.n(H4, c0730k);
            } else {
                this.f18049a = new Wk.r(H4, c0730k);
            }
        }
    }
}
