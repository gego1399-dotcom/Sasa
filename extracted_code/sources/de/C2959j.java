package de;

import Qk.AbstractC0744z;
import Rd.A0;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import android.accounts.Account;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.SpannableString;
import android.text.style.LocaleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.widget.TextView;
import androidx.compose.ui.platform.AndroidComposeView;
import bk.InterfaceC1530b;
import c7.C1597a;
import com.checkout.components.interfaces.model.CardholderNamePosition;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.google.android.gms.internal.auth.AbstractC2078q;
import com.google.android.gms.internal.auth.InterfaceC2047a0;
import com.google.android.gms.internal.auth.S;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.C2637g;
import com.google.maps.android.ui.RotationLayout;
import com.shakebugs.shake.internal.V;
import com.talabat.R;
import dc.RunnableC2926o0;
import dl.E0;
import dl.W;
import ef.C3209a;
import fk.C3317a;
import g0.AbstractC3328c;
import gl.C3442d;
import gl.j0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import je.InterfaceC3940a;
import je.InterfaceC3941b;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import l7.C4144a;
import ma.C4220a;
import ma.C4221b;
import mi.AbstractC4307q;
import o2.C4479d;
import p.AbstractC4544b;
import p.C4548f;
import p.InterfaceC4543a;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import rk.C4745q;
import u8.C4910c;
import v8.InterfaceC5029a;
import y.C5263f;
import y.C5276t;
import y.U;
import yb.AbstractC5333b;
import yb.InterfaceC5337f;
import zk.C5431b;
import zk.C5435f;

/* renamed from: de.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2959j implements be.u, InterfaceC3941b, InterfaceC4723b, InterfaceC4543a, sk.n, sk.l, sk.m, u0.f, InterfaceC5029a, InterfaceC5337f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42402a;

    /* renamed from: b, reason: collision with root package name */
    public Object f42403b;

    /* renamed from: c, reason: collision with root package name */
    public Object f42404c;

    /* renamed from: d, reason: collision with root package name */
    public Object f42405d;

    /* renamed from: e, reason: collision with root package name */
    public Object f42406e;

    public /* synthetic */ C2959j(int i10) {
        this.f42402a = i10;
    }

    public void A(String str) {
        this.f42404c = str;
    }

    public void B(String str) {
        this.f42403b = str;
    }

    public void C(String str) {
        this.f42405d = str;
    }

    public SpannableString D() {
        if (((String) this.f42403b) == null) {
            return null;
        }
        SpannableString spannableString = new SpannableString((String) this.f42403b);
        List<io.flutter.view.i> list = (List) this.f42406e;
        if (list != null) {
            for (io.flutter.view.i iVar : list) {
                int d7 = AbstractC3328c.d(iVar.f47607c);
                if (d7 == 0) {
                    spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), iVar.f47605a, iVar.f47606b, 0);
                } else if (d7 == 1) {
                    spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag(((io.flutter.view.g) iVar).f47604d)), iVar.f47605a, iVar.f47606b, 0);
                }
            }
        }
        String str = (String) this.f42405d;
        if (str != null && !str.isEmpty()) {
            spannableString.setSpan(new URLSpan((String) this.f42405d), 0, ((String) this.f42403b).length(), 0);
        }
        String str2 = (String) this.f42404c;
        if (str2 != null && !str2.isEmpty()) {
            spannableString.setSpan(new LocaleSpan(Locale.forLanguageTag((String) this.f42404c)), 0, ((String) this.f42403b).length(), 0);
        }
        return spannableString;
    }

    public C4548f E(AbstractC4544b abstractC4544b) {
        ArrayList arrayList = (ArrayList) this.f42404c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C4548f c4548f = (C4548f) arrayList.get(i10);
            if (c4548f != null && c4548f.f53733b == abstractC4544b) {
                return c4548f;
            }
        }
        C4548f c4548f2 = new C4548f((Context) this.f42406e, abstractC4544b);
        arrayList.add(c4548f2);
        return c4548f2;
    }

    public Bitmap F(String str) {
        TextView textView = (TextView) this.f42405d;
        if (textView != null) {
            textView.setText(str);
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.f42406e;
        viewGroup.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredWidth = viewGroup.getMeasuredWidth();
        int measuredHeight = viewGroup.getMeasuredHeight();
        viewGroup.layout(0, 0, measuredWidth, measuredHeight);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(0);
        viewGroup.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    public boolean G(le.p pVar) {
        le.k kVar = (le.k) this.f42406e;
        return kVar.compare((le.p) this.f42404c, pVar) <= 0 && kVar.compare(pVar, (le.p) this.f42405d) <= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object H(Cj.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof V7.v
            if (r0 == 0) goto L13
            r0 = r5
            V7.v r0 = (V7.v) r0
            int r1 = r0.f16887l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16887l = r1
            goto L18
        L13:
            V7.v r0 = new V7.v
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f16885j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f16887l
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.a(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r5 = r5.getValue()
            return r5
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L37:
            kotlin.ResultKt.a(r5)
            java.lang.Object r5 = r4.f42405d
            com.checkout.risk.w r5 = (com.checkout.risk.w) r5
            if (r5 == 0) goto L45
            java.lang.Object r5 = kotlin.Result.m66constructorimpl(r5)
            return r5
        L45:
            java.lang.Object r5 = r4.f42406e
            com.google.firebase.messaging.g r5 = (com.google.firebase.messaging.C2637g) r5
            r0.f16887l = r3
            java.lang.Object r5 = r5.f(r0)
            if (r5 != r1) goto L52
            return r1
        L52:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: de.C2959j.H(Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object I(java.lang.String r6, Cj.c r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f42403b
            K8.c r0 = (K8.c) r0
            boolean r1 = r7 instanceof V7.x
            if (r1 == 0) goto L17
            r1 = r7
            V7.x r1 = (V7.x) r1
            int r2 = r1.f16895l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.f16895l = r2
            goto L1c
        L17:
            V7.x r1 = new V7.x
            r1.<init>(r5, r7)
        L1c:
            java.lang.Object r7 = r1.f16893j
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.f16895l
            r4 = 1
            if (r3 == 0) goto L35
            if (r3 != r4) goto L2d
            kotlin.ResultKt.a(r7)
            goto L41
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.a(r7)
            r1.f16895l = r4
            java.lang.Object r7 = r5.J(r6, r1)
            if (r7 != r2) goto L41
            return r2
        L41:
            com.checkout.risk.u r7 = (com.checkout.risk.u) r7
            com.checkout.risk.s r6 = com.checkout.risk.s.f26626a
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            r1 = 0
            if (r6 == 0) goto L5b
            u8.c r0 = (u8.C4910c) r0
            r0.getClass()
            com.checkout.components.interfaces.insight.LogLevel r6 = com.checkout.components.interfaces.insight.LogLevel.WARN
            r7 = 12
            java.lang.String r2 = "RISK_SDK_PUBLISH_DATA_FAILED"
            u8.C4910c.g(r0, r6, r2, r1, r7)
            return r1
        L5b:
            boolean r6 = r7 instanceof com.checkout.risk.t
            if (r6 == 0) goto L64
            com.checkout.risk.t r7 = (com.checkout.risk.t) r7
            java.lang.String r6 = r7.f26627a
            return r6
        L64:
            if (r7 != 0) goto L70
            java.lang.String r6 = "RISK_SDK_PUBLISH_DATA_ERROR"
            java.lang.String r7 = "Risk SDK failed to publish data due to an unexpected error or timeout issue exceeding 5000 ms"
            java.lang.String r2 = "integration_error"
            K8.c.a(r0, r2, r6, r7)
            return r1
        L70:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: de.C2959j.I(java.lang.String, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object J(java.lang.String r6, Cj.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof V7.z
            if (r0 == 0) goto L13
            r0 = r7
            V7.z r0 = (V7.z) r0
            int r1 = r0.f16899l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16899l = r1
            goto L18
        L13:
            V7.z r0 = new V7.z
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f16897j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f16899l
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r7)     // Catch: java.util.concurrent.CancellationException -> L2a java.lang.Throwable -> L4c
            goto L49
        L2a:
            r6 = move-exception
            goto L4d
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.a(r7)
            D.b r7 = new D.b     // Catch: java.util.concurrent.CancellationException -> L2a java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            r2 = 16
            r7.<init>(r5, r6, r4, r2)     // Catch: java.util.concurrent.CancellationException -> L2a java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            r0.f16899l = r3     // Catch: java.util.concurrent.CancellationException -> L2a java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            r2 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r7 = dl.N0.d(r2, r7, r0)     // Catch: java.util.concurrent.CancellationException -> L2a java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            if (r7 != r1) goto L49
            return r1
        L49:
            com.checkout.risk.u r7 = (com.checkout.risk.u) r7     // Catch: java.util.concurrent.CancellationException -> L2a java.lang.Throwable -> L4c java.lang.Throwable -> L4c
            return r7
        L4c:
            return r4
        L4d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: de.C2959j.J(java.lang.String, Cj.c):java.lang.Object");
    }

    public void K(Drawable drawable) {
        ViewGroup viewGroup = (ViewGroup) this.f42406e;
        viewGroup.setBackgroundDrawable(drawable);
        Rect rect = new Rect();
        drawable.getPadding(rect);
        viewGroup.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    public Bundle L() {
        Bundle bundle = new Bundle();
        Integer num = (Integer) this.f42403b;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = (Integer) this.f42406e;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = (Integer) this.f42404c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = (Integer) this.f42405d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }

    public B9.q M(int i10, C5431b c5431b, C3317a c3317a) {
        sk.p pVar = new sk.p(((sk.p) this.f42403b).f54937a + '@' + i10);
        C4745q c4745q = (C4745q) this.f42405d;
        HashMap hashMap = (HashMap) c4745q.f54677c;
        List list = (List) hashMap.get(pVar);
        if (list == null) {
            list = new ArrayList();
            hashMap.put(pVar, list);
        }
        return ((A8.a) c4745q.f54676b).L(c5431b, c3317a, list);
    }

    @Override // yb.InterfaceC5337f
    public Object a(IBinder iBinder) {
        InterfaceC2047a0 c2;
        Account account = (Account) this.f42403b;
        String str = (String) this.f42406e;
        Bundle bundle = (Bundle) this.f42404c;
        Context context = (Context) this.f42405d;
        int i10 = S.f29382b;
        if (iBinder == null) {
            c2 = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.auth.IAuthManagerService");
            c2 = queryLocalInterface instanceof InterfaceC2047a0 ? (InterfaceC2047a0) queryLocalInterface : new com.google.android.gms.internal.auth.C(iBinder, "com.google.android.auth.IAuthManagerService", 2);
        }
        com.google.android.gms.internal.auth.C c4 = (com.google.android.gms.internal.auth.C) c2;
        Parcel H02 = c4.H0();
        AbstractC2078q.c(H02, account);
        H02.writeString(str);
        AbstractC2078q.c(H02, bundle);
        Parcel I02 = c4.I0(5, H02);
        Bundle bundle2 = (Bundle) AbstractC2078q.a(I02, Bundle.CREATOR);
        I02.recycle();
        if (bundle2 != null) {
            return AbstractC5333b.c(context, bundle2);
        }
        throw new IOException("Service call returned null");
    }

    @Override // sk.l
    public void b() {
        switch (this.f42402a) {
            case 13:
                ArrayList arrayList = (ArrayList) this.f42406e;
                if (!arrayList.isEmpty()) {
                    ((HashMap) ((C4745q) this.f42404c).f54677c).put((sk.p) this.f42403b, arrayList);
                    break;
                }
                break;
            case 14:
                ((B9.q) this.f42406e).b();
                ((ArrayList) ((C2959j) this.f42404c).f42403b).add(new Ek.a((InterfaceC1530b) CollectionsKt.r0((ArrayList) this.f42405d)));
                break;
            default:
                B9.q qVar = (B9.q) this.f42405d;
                C5435f c5435f = (C5435f) this.f42404c;
                ArrayList elements = (ArrayList) this.f42403b;
                qVar.getClass();
                Intrinsics.d(elements, "elements");
                if (c5435f != null) {
                    dk.S E10 = kotlin.jvm.internal.j.E(c5435f, (InterfaceC1186e) qVar.f1755d);
                    if (E10 == null) {
                        if (((A8.a) qVar.f1754c).J((C5431b) qVar.f1756e) && Intrinsics.areEqual(c5435f.b(), AppMeasurementSdk.ConditionalUserProperty.VALUE)) {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = elements.iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                if (next instanceof Ek.a) {
                                    arrayList2.add(next);
                                }
                            }
                            List list = (List) qVar.f1757f;
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                list.add((InterfaceC1530b) ((Ek.a) it2.next()).f4298a);
                            }
                            break;
                        }
                    } else {
                        HashMap hashMap = (HashMap) qVar.f1753b;
                        List value = A0.o(elements);
                        AbstractC0744z type = E10.getType();
                        Intrinsics.c(type, "parameter.type");
                        Intrinsics.d(value, "value");
                        hashMap.put(c5435f, new Ek.x(value, type));
                        break;
                    }
                }
                break;
        }
    }

    @Override // je.InterfaceC3941b
    public io.flutter.plugin.platform.y c() {
        return (io.flutter.plugin.platform.y) this.f42403b;
    }

    @Override // sk.l
    public void d(C5435f c5435f, C5431b c5431b, C5435f c5435f2) {
        ((B9.q) this.f42403b).d(c5435f, c5431b, c5435f2);
    }

    @Override // sk.l
    public sk.l e(C5431b c5431b, C5435f c5435f) {
        return ((B9.q) this.f42403b).e(c5431b, c5435f);
    }

    @Override // p.InterfaceC4543a
    public boolean f(AbstractC4544b abstractC4544b, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f42403b).onActionItemClicked(E(abstractC4544b), new q.r((Context) this.f42406e, (K1.a) menuItem));
    }

    @Override // v8.InterfaceC5029a
    public void g() {
        E0 e02 = (E0) this.f42405d;
        if (e02 != null) {
            e02.b(null);
        }
        this.f42405d = null;
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f42402a) {
            case 7:
                L8.a aVar = (L8.a) ((C4144a) this.f42403b).get();
                L8.a stateMapper = (L8.a) ((InterfaceC4725d) this.f42406e).get();
                O8.a resourceProvider = (O8.a) ((InterfaceC4725d) this.f42404c).get();
                DesignTokens designTokens = (DesignTokens) ((C4724c) this.f42405d).f54621a;
                Intrinsics.d(stateMapper, "stateMapper");
                Intrinsics.d(resourceProvider, "resourceProvider");
                return new C1597a(designTokens, aVar, stateMapper, resourceProvider);
            default:
                U9.b supportedSchemesRepository = (U9.b) ((C4724c) this.f42403b).f54621a;
                U9.a displayCvvRepository = (U9.a) ((C4724c) this.f42406e).f54621a;
                j0 paymentStatusFlow = (j0) ((C4724c) this.f42404c).f54621a;
                G8.g gVar = (G8.g) ((C4724c) this.f42405d).f54621a;
                Intrinsics.d(supportedSchemesRepository, "supportedSchemesRepository");
                Intrinsics.d(displayCvvRepository, "displayCvvRepository");
                Intrinsics.d(paymentStatusFlow, "paymentStatusFlow");
                Regex regex = R7.b.f13785a;
                boolean z5 = true;
                String str = "";
                if (gVar != null) {
                    String str2 = gVar.f5607f;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String obj = StringsKt.g2(R7.b.c(str2)).toString();
                    if (obj.length() != 0) {
                        str = StringsKt.d2(androidx.room.I.U(gVar.f5606e, 1, 255), obj);
                    }
                }
                String str3 = str;
                if ((gVar != null ? gVar.f5602a : null) != CardholderNamePosition.HIDDEN && str3.length() <= 0) {
                    z5 = false;
                }
                return new O7.g(z5, str3, displayCvvRepository, supportedSchemesRepository, paymentStatusFlow);
        }
    }

    @Override // je.InterfaceC3941b
    public le.k getIndex() {
        return (le.k) this.f42406e;
    }

    @Override // je.InterfaceC3941b
    public le.l h(le.l lVar, le.c cVar, le.r rVar, C2957h c2957h, InterfaceC3940a interfaceC3940a, Ih.g gVar) {
        if (!G(new le.p(cVar, rVar))) {
            rVar = le.j.f51404e;
        }
        return ((io.flutter.plugin.platform.y) this.f42403b).h(lVar, cVar, rVar, c2957h, interfaceC3940a, gVar);
    }

    @Override // je.InterfaceC3941b
    public le.l i(le.l lVar, le.l lVar2, Ih.g gVar) {
        le.l lVar3;
        if (lVar2.f51406a.F0()) {
            lVar3 = new le.l(le.j.f51404e, (le.k) this.f42406e);
        } else {
            lVar3 = new le.l(lVar2.f51406a.z0(le.j.f51404e), lVar2.f51408c, lVar2.f51407b);
            Iterator it = lVar2.iterator();
            while (it.hasNext()) {
                le.p pVar = (le.p) it.next();
                if (!G(pVar)) {
                    lVar3 = lVar3.r(pVar.f51415a, le.j.f51404e);
                }
            }
        }
        ((io.flutter.plugin.platform.y) this.f42403b).i(lVar, lVar3, gVar);
        return lVar3;
    }

    @Override // sk.m
    public void j(C5431b c5431b, C5435f c5435f) {
        ((ArrayList) this.f42403b).add(new Ek.i(c5431b, c5435f));
    }

    @Override // p.InterfaceC4543a
    public boolean k(AbstractC4544b abstractC4544b, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f42403b;
        C4548f E10 = E(abstractC4544b);
        U u = (U) this.f42405d;
        Menu menu2 = (Menu) u.get(menu);
        if (menu2 == null) {
            menu2 = new q.z((Context) this.f42406e, (q.k) menu);
            u.put(menu, menu2);
        }
        return callback.onPrepareActionMode(E10, menu2);
    }

    @Override // p.InterfaceC4543a
    public void l(AbstractC4544b abstractC4544b) {
        ((ActionMode.Callback) this.f42403b).onDestroyActionMode(E(abstractC4544b));
    }

    @Override // sk.m
    public sk.l m(C5431b c5431b) {
        ArrayList arrayList = new ArrayList();
        B9.q K5 = ((A8.a) this.f42406e).K(c5431b, InterfaceC1170N.f20014i0, arrayList);
        Intrinsics.checkNotNull(K5);
        return new C2959j(K5, this, arrayList);
    }

    @Override // je.InterfaceC3941b
    public le.l n(le.l lVar, le.r rVar) {
        return lVar;
    }

    @Override // p.InterfaceC4543a
    public boolean o(AbstractC4544b abstractC4544b, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f42403b;
        C4548f E10 = E(abstractC4544b);
        U u = (U) this.f42405d;
        Menu menu2 = (Menu) u.get(menu);
        if (menu2 == null) {
            menu2 = new q.z((Context) this.f42406e, (q.k) menu);
            u.put(menu, menu2);
        }
        return callback.onCreateActionMode(E10, menu2);
    }

    @Override // be.u
    public void p(String str, String str2) {
        switch (this.f42402a) {
            case 0:
                Yd.c c2 = p.c(str, str2);
                p pVar = (p) this.f42405d;
                C2957h c2957h = (C2957h) this.f42403b;
                p.d(pVar, "onDisconnect().setValue", c2957h, c2);
                if (c2 == null) {
                    pVar.f42431e.c(c2957h, (le.r) this.f42406e);
                }
                pVar.i((ge.j) this.f42404c, c2, c2957h);
                break;
            case 1:
                Yd.c c4 = p.c(str, str2);
                p pVar2 = (p) this.f42405d;
                C2957h c2957h2 = (C2957h) this.f42403b;
                p.d(pVar2, "onDisconnect().updateChildren", c2957h2, c4);
                if (c4 == null) {
                    for (Map.Entry entry : ((TreeMap) this.f42406e).entrySet()) {
                        pVar2.f42431e.c(c2957h2.n((C2957h) entry.getKey()), (le.r) entry.getValue());
                    }
                }
                pVar2.i((ge.j) this.f42404c, c4, c2957h2);
                break;
            default:
                p pVar3 = (p) this.f42405d;
                List<o> list = (List) this.f42406e;
                Yd.c c10 = p.c(str, str2);
                p pVar4 = (p) this.f42404c;
                C2957h c2957h3 = (C2957h) this.f42403b;
                p.d(pVar4, "Transaction", c2957h3, c10);
                ArrayList arrayList = new ArrayList();
                if (c10 == null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (o oVar : list) {
                        oVar.f42419d = 4;
                        C2957h c2957h4 = oVar.f42416a;
                        arrayList.addAll(pVar4.n.c(oVar.f42423h, false, false, pVar4.f42428b));
                        int i10 = 2;
                        arrayList2.add(new RunnableC2926o0(i10, oVar, new Yd.b(new Yd.f(pVar3, c2957h4), le.l.n(oVar.f42426k)), false));
                        pVar4.o(new J(pVar4, oVar.f42418c, ie.g.a(c2957h4)));
                    }
                    pVar4.n(pVar4.f42432f.s(c2957h3));
                    C2637g c2637g = pVar4.f42432f;
                    pVar4.n(c2637g);
                    pVar4.r(c2637g);
                    pVar3.m(arrayList);
                    for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                        pVar4.l((Runnable) arrayList2.get(i11));
                    }
                    break;
                } else {
                    if (c10.f18720a == -1) {
                        for (o oVar2 : list) {
                            if (oVar2.f42419d == 5) {
                                oVar2.f42419d = 6;
                            } else {
                                oVar2.f42419d = 2;
                            }
                        }
                    } else {
                        for (o oVar3 : list) {
                            oVar3.f42419d = 6;
                            oVar3.f42422g = c10;
                        }
                    }
                    pVar4.p(c2957h3);
                    break;
                }
        }
    }

    @Override // je.InterfaceC3941b
    public boolean q() {
        return true;
    }

    @Override // v8.InterfaceC5029a
    public void r() {
        if (((E0) this.f42405d) != null) {
            return;
        }
        this.f42405d = dl.J.x((dl.G) this.f42403b, null, null, new V(this, (Continuation) null, 24), 3);
    }

    @Override // sk.n
    public sk.l s(C5431b c5431b, C3317a c3317a) {
        return ((A8.a) ((C4745q) this.f42404c).f54676b).L(c5431b, c3317a, (ArrayList) this.f42406e);
    }

    @Override // sk.l
    public void t(C5435f c5435f, Ek.f fVar) {
        ((B9.q) this.f42403b).t(c5435f, fVar);
    }

    public String toString() {
        switch (this.f42402a) {
            case 16:
                return ((C4479d) ((sm.a) this.f42405d)).toString();
            default:
                return super.toString();
        }
    }

    @Override // sk.m
    public void u(Object obj) {
        ((ArrayList) this.f42403b).add(A8.a.l((A8.a) this.f42406e, (C5435f) this.f42404c, obj));
    }

    @Override // sk.l
    public sk.m v(C5435f c5435f) {
        return ((B9.q) this.f42403b).v(c5435f);
    }

    @Override // sk.m
    public void w(Ek.f fVar) {
        ((ArrayList) this.f42403b).add(new Ek.s(new Ek.q(fVar)));
    }

    @Override // v8.InterfaceC5029a
    public C3442d x() {
        return (C3442d) this.f42404c;
    }

    @Override // sk.l
    public void y(C5435f c5435f, Object obj) {
        ((B9.q) this.f42403b).y(c5435f, obj);
    }

    public void z(List list) {
        this.f42406e = list;
    }

    public C2959j(dl.G scope) {
        this.f42402a = 19;
        Intrinsics.d(scope, "scope");
        this.f42403b = scope;
        fl.i a2 = A0.a(-1, null, null, 6);
        this.f42406e = a2;
        this.f42404c = new C3442d(a2, false);
    }

    public /* synthetic */ C2959j(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f42402a = i10;
        this.f42405d = obj;
        this.f42403b = obj2;
        this.f42406e = obj3;
        this.f42404c = obj4;
    }

    public /* synthetic */ C2959j(Object obj, Object obj2, Object obj3, Object obj4, int i10, boolean z5) {
        this.f42402a = i10;
        this.f42403b = obj;
        this.f42406e = obj2;
        this.f42404c = obj3;
        this.f42405d = obj4;
    }

    public /* synthetic */ C2959j(Object obj, InterfaceC4723b interfaceC4723b, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, C4724c c4724c, int i10) {
        this.f42402a = i10;
        this.f42403b = interfaceC4723b;
        this.f42406e = interfaceC4725d;
        this.f42404c = interfaceC4725d2;
        this.f42405d = c4724c;
    }

    public C2959j(ra.c cVar, io.flutter.plugin.platform.y yVar) {
        this.f42402a = 9;
        this.f42404c = cVar;
        this.f42405d = yVar;
        this.f42403b = LazyKt.lazy(C4221b.f51749c);
        this.f42406e = LazyKt.lazy(C4220a.f51748c);
    }

    public C2959j(C4910c logger, C2637g c2637g) {
        this.f42402a = 8;
        C4061e c4061e = W.f42970a;
        il.d b7 = dl.J.b(ExecutorC4060d.f50774b);
        Intrinsics.d(logger, "logger");
        this.f42403b = logger;
        this.f42406e = c2637g;
        this.f42404c = b7;
    }

    public C2959j() {
        this.f42402a = 21;
        this.f42403b = new C5263f(0);
        this.f42406e = new SparseArray();
        this.f42404c = new C5276t((Object) null);
        this.f42405d = new C5263f(0);
    }

    public C2959j(ie.f fVar) {
        le.p pVar;
        le.p d7;
        this.f42402a = 6;
        le.k kVar = fVar.f47155g;
        this.f42403b = new io.flutter.plugin.platform.y(13, kVar);
        this.f42406e = kVar;
        if (fVar.e()) {
            if (fVar.e()) {
                le.c cVar = fVar.f47152d;
                cVar = cVar == null ? le.c.f51389b : cVar;
                le.k kVar2 = fVar.f47155g;
                if (fVar.e()) {
                    pVar = kVar2.c(cVar, fVar.f47151c);
                } else {
                    throw new IllegalArgumentException("Cannot get index start value if start has not been set");
                }
            } else {
                throw new IllegalArgumentException("Cannot get index start name if start has not been set");
            }
        } else {
            pVar = le.p.f51413c;
        }
        this.f42404c = pVar;
        if (fVar.c()) {
            if (fVar.c()) {
                le.c cVar2 = fVar.f47154f;
                cVar2 = cVar2 == null ? le.c.f51390c : cVar2;
                le.k kVar3 = fVar.f47155g;
                if (fVar.c()) {
                    d7 = kVar3.c(cVar2, fVar.f47153e);
                } else {
                    throw new IllegalArgumentException("Cannot get index end value if start has not been set");
                }
            } else {
                throw new IllegalArgumentException("Cannot get index end name if start has not been set");
            }
        } else {
            d7 = fVar.f47155g.d();
        }
        this.f42405d = d7;
    }

    public C2959j(AndroidComposeView androidComposeView, u0.i iVar) {
        this.f42402a = 17;
        this.f42403b = androidComposeView;
        this.f42406e = iVar;
        AutofillManager autofillManager = (AutofillManager) androidComposeView.getContext().getSystemService(AutofillManager.class);
        if (autofillManager != null) {
            this.f42404c = autofillManager;
            androidComposeView.setImportantForAutofill(1);
            AutofillId autofillId = androidComposeView.getAutofillId();
            if (autofillId != null) {
                this.f42405d = autofillId;
                return;
            }
            throw AbstractC4307q.j("Required value was null.");
        }
        throw new IllegalStateException("Autofill service could not be located.");
    }

    public C2959j(Context context) {
        this.f42402a = 3;
        this.f42403b = context;
        C3209a c3209a = new C3209a(context);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.amu_text_bubble, (ViewGroup) null);
        this.f42406e = viewGroup;
        RotationLayout rotationLayout = (RotationLayout) viewGroup.getChildAt(0);
        this.f42404c = rotationLayout;
        this.f42405d = (TextView) rotationLayout.findViewById(R.id.amu_text);
        c3209a.f44080c = -1;
        K(c3209a);
        TextView textView = (TextView) this.f42405d;
        if (textView != null) {
            textView.setTextAppearance(context, R.style.amu_Bubble_TextAppearance_Dark);
        }
    }

    public C2959j(C4745q c4745q, sk.p pVar) {
        this.f42402a = 13;
        this.f42405d = c4745q;
        this.f42402a = 13;
        this.f42404c = c4745q;
        this.f42403b = pVar;
        this.f42406e = new ArrayList();
    }

    public C2959j(Context context, ActionMode.Callback callback) {
        this.f42402a = 11;
        this.f42406e = context;
        this.f42403b = callback;
        this.f42404c = new ArrayList();
        this.f42405d = new U(0);
    }

    public C2959j(A8.a aVar, C5435f c5435f, B9.q qVar) {
        this.f42402a = 15;
        this.f42406e = aVar;
        this.f42404c = c5435f;
        this.f42405d = qVar;
        this.f42403b = new ArrayList();
    }

    public C2959j(B9.q qVar, C2959j c2959j, ArrayList arrayList) {
        this.f42402a = 14;
        this.f42406e = qVar;
        this.f42404c = c2959j;
        this.f42405d = arrayList;
        this.f42403b = qVar;
    }

    public C2959j(p pVar, C2957h c2957h, List list, p pVar2) {
        this.f42402a = 2;
        this.f42404c = pVar;
        this.f42403b = c2957h;
        this.f42406e = list;
        this.f42405d = pVar2;
    }
}
