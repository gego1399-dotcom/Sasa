package Dc;

import A0.C0065i;
import Bd.o;
import E6.E;
import E6.H;
import Ig.J;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import com.checkout.components.ui.model.CardScheme;
import com.google.android.gms.internal.auth.B;
import com.google.android.recaptcha.internal.A5;
import com.google.android.recaptcha.internal.A6;
import com.google.android.recaptcha.internal.AbstractC2493n2;
import com.google.android.recaptcha.internal.C2385b2;
import com.google.android.recaptcha.internal.C2451i5;
import com.google.android.recaptcha.internal.C2461j6;
import com.google.android.recaptcha.internal.C2471k7;
import com.google.android.recaptcha.internal.C2502o2;
import com.google.android.recaptcha.internal.C2521q3;
import com.google.android.recaptcha.internal.C2537s2;
import com.google.android.recaptcha.internal.C2594y5;
import com.google.android.recaptcha.internal.EnumC2377a3;
import com.google.android.recaptcha.internal.G7;
import com.google.android.recaptcha.internal.P;
import com.google.android.recaptcha.internal.Q0;
import d1.C2834e;
import d1.C2836g;
import d1.s;
import gl.InterfaceC3432T;
import gl.l0;
import i1.C3641D;
import i1.InterfaceC3644G;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import l.C4090I;
import le.r;
import q.v;

/* loaded from: classes3.dex */
public final class c implements InterfaceC3644G, v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3496a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3497b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3498c;

    public /* synthetic */ c(int i10, Object obj) {
        this.f3496a = i10;
        this.f3498c = obj;
    }

    public static c b(Context context) {
        boolean z5 = false;
        Float f6 = null;
        try {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver != null) {
                int intExtra = registerReceiver.getIntExtra("status", -1);
                if (intExtra != -1 && (intExtra == 2 || intExtra == 5)) {
                    z5 = true;
                }
                int intExtra2 = registerReceiver.getIntExtra("level", -1);
                int intExtra3 = registerReceiver.getIntExtra("scale", -1);
                if (intExtra2 != -1 && intExtra3 != -1) {
                    f6 = Float.valueOf(intExtra2 / intExtra3);
                }
            }
        } catch (IllegalStateException e10) {
            Log.e("FirebaseCrashlytics", "An error occurred getting battery state.", e10);
        }
        return new c(z5, 4, f6);
    }

    public boolean a() {
        return this.f3497b;
    }

    @Override // q.v
    public void c(q.k kVar, boolean z5) {
        C4090I c4090i = (C4090I) this.f3498c;
        if (this.f3497b) {
            return;
        }
        this.f3497b = true;
        c4090i.f51023a.f20532a.dismissPopupMenus();
        c4090i.f51024b.onPanelClosed(108, kVar);
        this.f3497b = false;
    }

    public Float d() {
        return (Float) this.f3498c;
    }

    public int e() {
        Float f6;
        if (!this.f3497b || (f6 = (Float) this.f3498c) == null) {
            return 1;
        }
        return ((double) f6.floatValue()) < 0.99d ? 2 : 3;
    }

    @Override // q.v
    public boolean f(q.k kVar) {
        ((C4090I) this.f3498c).f51024b.onMenuOpened(108, kVar);
        return true;
    }

    public boolean g(CharSequence charSequence, int i10) {
        if (charSequence == null || i10 < 0 || charSequence.length() - i10 < 0) {
            throw new IllegalArgumentException();
        }
        P1.e eVar = (P1.e) this.f3498c;
        if (eVar == null) {
            return a();
        }
        eVar.getClass();
        char c2 = 2;
        for (int i11 = 0; i11 < i10 && c2 == 2; i11++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i11));
            c cVar = P1.f.f12023a;
            if (directionality != 0) {
                if (directionality != 1 && directionality != 2) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            break;
                        case 16:
                        case 17:
                            break;
                        default:
                            c2 = 2;
                            break;
                    }
                }
                c2 = 0;
            }
            c2 = 1;
        }
        if (c2 == 0) {
            return true;
        }
        if (c2 != 1) {
            return a();
        }
        return false;
    }

    public void h(boolean z5) {
        if (this.f3497b) {
            throw new IllegalStateException("The onKeyEventHandledCallback should be called exactly once.");
        }
        this.f3497b = true;
        g gVar = (g) this.f3498c;
        int i10 = gVar.f3504b - 1;
        gVar.f3504b = i10;
        boolean z6 = z5 | gVar.f3505c;
        gVar.f3505c = z6;
        if (i10 != 0 || z6) {
            return;
        }
        ((o) gVar.f3507e).N((KeyEvent) gVar.f3506d);
    }

    public synchronized void i(E e10, boolean z5) {
        try {
            if (!this.f3497b && !z5) {
                this.f3497b = true;
                e10.b();
                this.f3497b = false;
            }
            ((Handler) this.f3498c).obtainMessage(1, e10).sendToTarget();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void j() {
        C2502o2 c2502o2 = (C2502o2) this.f3498c;
        boolean z5 = this.f3497b;
        String a2 = A6.a("BkCyvAwRMTm0TkOZyDYQMHRR/BfGWZQu16Q1Ljk3pdYDZK5S");
        if (z5) {
            return;
        }
        try {
            HashMap hashMap = AbstractC2493n2.f32538a;
            E6.m mVar = new E6.m(4);
            mVar.p(G7.f31723a, C2537s2.f(A5.f31537s));
            mVar.p(G7.f31725b, P.j(0L));
            mVar.p(G7.f31727c, P.j(1L));
            mVar.p(G7.f31729d, P.j(2L));
            mVar.p(G7.f31730e, P.j(3L));
            mVar.p(G7.f31731f, P.j(4L));
            mVar.p(G7.f31732g, P.j(7L));
            mVar.p(G7.f31733h, P.j(-1L));
            mVar.p(G7.f31734i, P.j(-2L));
            mVar.p(G7.f31735j, C2537s2.f(C2451i5.f32388b));
            mVar.p(G7.f31736k, C2537s2.f(C2451i5.f32390d));
            mVar.p(G7.f31737l, C2537s2.f(C2451i5.f32396j));
            mVar.p(G7.m, C2537s2.f(C2451i5.f32397k));
            mVar.p(G7.n, C2537s2.f(C2451i5.n));
            mVar.p(G7.f31738o, C2537s2.f(A5.n));
            mVar.p(G7.f31739p, C2537s2.f(C2451i5.f32392f));
            mVar.p(G7.f31740q, C2537s2.f(C2451i5.f32393g));
            mVar.p(G7.f31741r, C2537s2.f(C2451i5.f32394h));
            mVar.p(G7.f31742s, C2537s2.f(C2451i5.f32395i));
            mVar.p(G7.f31743t, C2537s2.f(A5.f31528h));
            mVar.p(G7.u, C2537s2.f(A5.f31530j));
            mVar.p(G7.f31745w, C2537s2.f(C2451i5.f32399o));
            mVar.p(G7.f31746x, C2537s2.f(C2451i5.f32400p));
            mVar.p(G7.f31747y, C2537s2.f(C2451i5.f32403s));
            mVar.p(G7.f31748z, C2537s2.f(C2451i5.f32404t));
            mVar.p(G7.f31687A, C2537s2.f(C2451i5.u));
            mVar.p(G7.f31688B, C2537s2.f(C2451i5.f32405v));
            mVar.p(G7.f31689C, C2537s2.f(A5.f31522b));
            mVar.p(G7.f31690D, C2537s2.f(A5.f31524d));
            mVar.p(G7.f31691E, C2537s2.f(A5.f31525e));
            mVar.p(G7.f31692F, C2537s2.f(A5.f31526f));
            mVar.p(G7.f31693G, C2537s2.f(A5.f31531k));
            mVar.p(G7.f31694H, C2537s2.f(A5.f31532l));
            mVar.p(G7.f31695I, C2537s2.f(A5.f31534p));
            mVar.p(G7.f31696J, C2537s2.f(A5.f31535q));
            mVar.p(G7.f31697K, C2537s2.f(A5.u));
            mVar.p(G7.f31698L, C2537s2.f(A5.f31539v));
            mVar.p(G7.f31699M, C2537s2.f(C2461j6.f32442b));
            mVar.p(G7.f31700N, C2537s2.f(C2461j6.f32444d));
            mVar.p(G7.f31714V, C2537s2.f(C2461j6.f32445e));
            mVar.p(G7.f31701O, C2537s2.f(C2461j6.f32450j));
            mVar.p(G7.f31703P, C2537s2.f(C2461j6.f32451k));
            mVar.p(G7.f31705Q, C2537s2.f(C2461j6.n));
            mVar.p(G7.f31707R, C2537s2.f(C2461j6.f32455q));
            mVar.p(G7.f31709S, C2537s2.f(C2451i5.f32401q));
            mVar.p(G7.f31711T, C2537s2.f(C2461j6.f32452l));
            mVar.p(G7.f31715W, C2537s2.f(C2451i5.f32398l));
            mVar.p(G7.f31717X, C2537s2.f(C2461j6.f32447g));
            mVar.p(G7.f31719Y, C2537s2.f(C2461j6.f32448h));
            mVar.p(G7.f31744v, C2537s2.f(A5.f31529i));
            mVar.p(G7.f31721Z, C2537s2.f(C2461j6.f32454p));
            mVar.p(G7.f31702O0, C2537s2.f(A5.m));
            mVar.p(G7.f31704P0, C2537s2.f(C2461j6.f32453o));
            mVar.p(G7.f31706Q0, C2537s2.f(A5.f31523c));
            mVar.p(G7.f31708R0, C2537s2.f(C2461j6.f32443c));
            mVar.p(G7.f31710S0, C2537s2.f(C2451i5.f32402r));
            mVar.p(G7.f31712T0, C2537s2.f(C2461j6.m));
            mVar.p(G7.f31713U0, C2537s2.f(C2451i5.f32391e));
            mVar.p(G7.V0, C2537s2.f(C2461j6.f32446f));
            mVar.p(G7.f31716W0, C2537s2.f(A5.f31538t));
            mVar.p(G7.f31718X0, C2537s2.f(C2451i5.f32389c));
            mVar.p(G7.f31720Y0, C2537s2.f(C2461j6.f32449i));
            mVar.p(G7.f31722Z0, C2537s2.f(A5.f31533o));
            mVar.p(G7.f31724a1, C2537s2.f(C2451i5.m));
            mVar.p(G7.f31726b1, C2537s2.f(A5.f31536r));
            mVar.p(G7.f31728c1, C2537s2.f(A5.f31527g));
            C2594y5 q5 = mVar.q();
            for (long j10 = -1; j10 >= -89; j10--) {
                G7 g72 = (G7) hashMap.get(Long.valueOf(j10));
                if (g72 == null) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 36);
                    sb2.append(a2);
                    sb2.append(j10);
                    throw new C2385b2(sb2.toString());
                }
                c2502o2.f32561a.k((C2537s2) q5.get(g72));
            }
            for (int i10 = 89; i10 < 681; i10++) {
                c2502o2.f32561a.k(C2537s2.a(null));
            }
            this.f3497b = true;
        } catch (Q0 e10) {
            throw new C2521q3(EnumC2377a3.f32157b, e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x040d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0448 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(java.util.Optional r21) {
        /*
            Method dump skipped, instructions count: 1394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Dc.c.k(java.util.Optional):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object l(long r34, java.util.Optional r36) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Dc.c.l(long, java.util.Optional):java.lang.Object");
    }

    public void m(long j10, String str) {
        new B(this, str, Long.valueOf(j10), 0);
    }

    public B n(String str, boolean z5) {
        return new B(this, str, Boolean.valueOf(z5), 1);
    }

    @Override // i1.InterfaceC3644G
    public C3641D s(C2836g text) {
        Intrinsics.d(text, "text");
        String str = text.f41673b;
        List<Integer> numberSeparatorPattern = ((CardScheme) ((l0) ((InterfaceC3432T) this.f3498c)).getValue()).getNumberSeparatorPattern();
        StringBuilder sb2 = new StringBuilder();
        Iterator<T> it = numberSeparatorPattern.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            if (intValue <= str.length()) {
                sb2.append(text.subSequence(i10, intValue).f41673b);
                sb2.append(" ");
                i10 = intValue;
            }
        }
        if (i10 < str.length()) {
            sb2.append(text.subSequence(i10, str.length()).f41673b);
        }
        I3.k kVar = new I3.k(numberSeparatorPattern);
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return new C3641D(new C2836g(sb3, null, kotlin.collections.o.h(new C2834e(0, sb2.length(), new s(this.f3497b ? 2 : 1))), 2), kVar);
    }

    public String toString() {
        switch (this.f3496a) {
            case 6:
                return this.f3497b ? "FALL_THROUGH" : String.valueOf(this.f3498c);
            default:
                return super.toString();
        }
    }

    public c(Uri uri, boolean z5, boolean z6) {
        this.f3496a = 9;
        this.f3498c = uri;
        this.f3497b = z5;
    }

    public /* synthetic */ c(boolean z5, int i10, Object obj) {
        this.f3496a = i10;
        this.f3498c = obj;
        this.f3497b = z5;
    }

    public c(l0 cardScheme, boolean z5) {
        this.f3496a = 3;
        Intrinsics.d(cardScheme, "cardScheme");
        this.f3498c = cardScheme;
        this.f3497b = z5;
    }

    public c(int i10) {
        this.f3496a = i10;
        switch (i10) {
            case 10:
                J j10 = new J(1);
                P p10 = new P(28);
                C0065i c0065i = new C0065i(C2471k7.f32479b, 0, new P(false));
                c0065i.f306d = p10;
                this.f3498c = new C2502o2(j10, c0065i);
                this.f3497b = false;
                break;
            default:
                this.f3498c = new Handler(Looper.getMainLooper(), new H(0));
                break;
        }
    }

    public c(boolean z5, r rVar) {
        this.f3496a = 7;
        this.f3497b = z5;
        this.f3498c = rVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(P1.e eVar, boolean z5) {
        this(5, eVar);
        this.f3496a = 5;
        this.f3497b = z5;
    }

    public c(g gVar) {
        this.f3496a = 2;
        this.f3498c = gVar;
        this.f3497b = false;
    }

    public c(List descriptors, boolean z5) {
        this.f3496a = 14;
        Intrinsics.d(descriptors, "descriptors");
        this.f3498c = descriptors;
        this.f3497b = z5;
    }
}
