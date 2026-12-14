package com.shakebugs.shake.internal;

import B.C0133e0;
import android.app.Application;
import androidx.lifecycle.AbstractC1327a;
import com.shakebugs.shake.internal.domain.models.ChatMessage;
import com.shakebugs.shake.internal.domain.models.ChatParticipant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.shakebugs.shake.internal.i0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2749i0 extends AbstractC1327a {

    /* renamed from: a, reason: collision with root package name */
    private final String f40633a;

    /* renamed from: b, reason: collision with root package name */
    private final C2725c0 f40634b;

    /* renamed from: c, reason: collision with root package name */
    private final C2810z f40635c;

    /* renamed from: d, reason: collision with root package name */
    private final i5 f40636d;

    /* renamed from: e, reason: collision with root package name */
    private final f5 f40637e;

    /* renamed from: f, reason: collision with root package name */
    private final g5 f40638f;

    /* renamed from: g, reason: collision with root package name */
    private final u2 f40639g;

    /* renamed from: h, reason: collision with root package name */
    private final C2769n0 f40640h;

    /* renamed from: i, reason: collision with root package name */
    private final n7 f40641i;

    /* renamed from: j, reason: collision with root package name */
    private final w8 f40642j;

    /* renamed from: k, reason: collision with root package name */
    private final o7 f40643k;

    /* renamed from: l, reason: collision with root package name */
    private final C2806x1 f40644l;
    private final androidx.lifecycle.J m;
    private final androidx.lifecycle.J n;

    /* renamed from: o, reason: collision with root package name */
    private final q8 f40645o;

    /* renamed from: p, reason: collision with root package name */
    private final q8 f40646p;

    /* renamed from: q, reason: collision with root package name */
    private List f40647q;

    /* renamed from: r, reason: collision with root package name */
    private List f40648r;

    /* renamed from: s, reason: collision with root package name */
    private String f40649s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2749i0(Application application, String ticketId, C2725c0 c2725c0, C2810z c2810z, i5 i5Var, f5 f5Var, g5 g5Var, u2 u2Var, C2769n0 c2769n0, n7 n7Var, w8 w8Var, o7 o7Var, C2806x1 c2806x1) {
        super(application);
        Intrinsics.d(application, "application");
        Intrinsics.d(ticketId, "ticketId");
        this.f40633a = ticketId;
        this.f40634b = c2725c0;
        this.f40635c = c2810z;
        this.f40636d = i5Var;
        this.f40637e = f5Var;
        this.f40638f = g5Var;
        this.f40639g = u2Var;
        this.f40640h = c2769n0;
        this.f40641i = n7Var;
        this.f40642j = w8Var;
        this.f40643k = o7Var;
        this.f40644l = c2806x1;
        this.m = new androidx.lifecycle.J();
        this.n = new androidx.lifecycle.J();
        this.f40645o = new q8();
        this.f40646p = new q8();
        this.f40647q = new ArrayList();
        this.f40648r = new ArrayList();
        this.f40649s = "";
        d();
        c();
        l();
        j();
        k();
        m();
        b();
    }

    private final void m() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new K0(this, null), 3);
    }

    public final void n() {
        AbstractC2792t0.c(this.f40633a);
    }

    public final void o() {
        AbstractC2792t0.c((String) null);
    }

    public final void p() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new L0(this, null), 3);
    }

    private final void c() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new F0(this, null), 3);
    }

    private final void d() {
        C2806x1 c2806x1 = this.f40644l;
        if (c2806x1 != null) {
            AbstractC2797u1.a(c2806x1, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new G0(this, null), 3);
    }

    private final void j() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new I0(this, null), 3);
    }

    private final void k() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new C0133e0(this, null, 21), 3);
    }

    private final void l() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new J0(this, null), 3);
    }

    public final q8 e() {
        return this.f40645o;
    }

    public final androidx.lifecycle.J f() {
        return this.m;
    }

    public final q8 g() {
        return this.f40646p;
    }

    public final androidx.lifecycle.J h() {
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        j8 j8Var = new j8();
        j8Var.a().addAll(a());
        this.m.setValue(j8Var);
    }

    private final List a() {
        Object obj;
        List list = this.f40647q;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            AbstractC2777p0 abstractC2777p0 = null;
            if (!it.hasNext()) {
                break;
            }
            ChatMessage chatMessage = (ChatMessage) it.next();
            Iterator it2 = this.f40648r.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (Intrinsics.areEqual(((ChatParticipant) obj).getId(), chatMessage.getSenderId())) {
                    break;
                }
            }
            ChatParticipant chatParticipant = (ChatParticipant) obj;
            if (Intrinsics.areEqual(chatParticipant != null ? chatParticipant.getRole() : null, ChatParticipant.ROLE_MOBILE_SDK)) {
                C2725c0 c2725c0 = this.f40634b;
                if (c2725c0 != null) {
                    abstractC2777p0 = c2725c0.a(chatMessage, new E0(1, this, C2749i0.class, "syncMessage", "syncMessage(Ljava/lang/String;)V", 0, 8));
                }
            } else {
                C2810z c2810z = this.f40635c;
                if (c2810z != null) {
                    abstractC2777p0 = c2810z.a(chatMessage);
                }
            }
            if (abstractC2777p0 != null) {
                arrayList.add(abstractC2777p0);
            }
        }
        Iterator it3 = arrayList.iterator();
        int i10 = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AbstractC2777p0 abstractC2777p02 = (AbstractC2777p0) next;
            AbstractC2777p0 abstractC2777p03 = (AbstractC2777p0) CollectionsKt.P(i10 - 1, arrayList);
            boolean z5 = abstractC2777p02 instanceof C2721b0;
            C2721b0 c2721b0 = z5 ? (C2721b0) abstractC2777p02 : null;
            if (c2721b0 != null) {
                c2721b0.a(!(abstractC2777p03 != null && abstractC2777p03.c() == abstractC2777p02.c()));
            }
            boolean z6 = abstractC2777p02 instanceof C2807y;
            C2807y c2807y = z6 ? (C2807y) abstractC2777p02 : null;
            if (c2807y != null) {
                c2807y.a(!(abstractC2777p03 != null && abstractC2777p03.c() == abstractC2777p02.c()));
            }
            AbstractC2777p0 abstractC2777p04 = (AbstractC2777p0) CollectionsKt.P(i11, arrayList);
            C2721b0 c2721b02 = z5 ? (C2721b0) abstractC2777p02 : null;
            if (c2721b02 != null) {
                c2721b02.b(!(abstractC2777p04 != null && abstractC2777p04.c() == abstractC2777p02.c()));
            }
            C2807y c2807y2 = z6 ? (C2807y) abstractC2777p02 : null;
            if (c2807y2 != null) {
                c2807y2.b(!(abstractC2777p04 != null && abstractC2777p04.c() == abstractC2777p02.c()));
            }
            i10 = i11;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new M0(str, this, null), 3);
    }

    public final void a(String message) {
        Intrinsics.d(message, "message");
        this.f40649s = message;
        this.f40645o.setValue(Boolean.valueOf(!StringsKt.G1(message)));
    }
}
