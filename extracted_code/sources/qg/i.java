package Qg;

import A.F;
import Rd.A0;
import android.content.Context;
import android.view.View;
import com.checkout.components.interfaces.api.CheckoutComponents;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.model.CallbackResult;
import com.checkout.components.interfaces.model.CardMetadata;
import dl.E0;
import dl.G;
import dl.G0;
import dl.J;
import dl.W;
import il.o;
import java.util.HashMap;
import java.util.Map;
import kl.C4061e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.y;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class i implements io.flutter.plugin.common.d, Sh.i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12935a;

    /* renamed from: b, reason: collision with root package name */
    public final G f12936b;

    /* renamed from: c, reason: collision with root package name */
    public Sh.h f12937c;

    /* renamed from: d, reason: collision with root package name */
    public volatile CheckoutComponents f12938d;

    /* renamed from: e, reason: collision with root package name */
    public volatile PaymentMethodComponent f12939e;

    /* renamed from: f, reason: collision with root package name */
    public String f12940f;

    /* renamed from: g, reason: collision with root package name */
    public E0 f12941g;

    /* renamed from: h, reason: collision with root package name */
    public j f12942h;

    /* renamed from: i, reason: collision with root package name */
    public View f12943i;

    public i(Context context) {
        G0 d7 = J.d();
        C4061e c4061e = W.f42970a;
        il.d b7 = J.b(A0.L(d7, o.f47249a));
        Intrinsics.d(context, "context");
        this.f12935a = context;
        this.f12936b = b7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r2.equals("ar-AE") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        return com.checkout.components.interfaces.localisation.Locale.Ar.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        if (r2.equals("ar") == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.checkout.components.interfaces.localisation.Locale b(java.lang.String r2) {
        /*
            int r0 = r2.hashCode()
            r1 = 3121(0xc31, float:4.373E-42)
            if (r0 == r1) goto L3b
            r1 = 3241(0xca9, float:4.542E-42)
            if (r0 == r1) goto L2f
            r1 = 98554(0x180fa, float:1.38104E-40)
            if (r0 == r1) goto L20
            r1 = 93023040(0x58b6b40, float:1.3110895E-35)
            if (r0 == r1) goto L17
            goto L43
        L17:
            java.lang.String r0 = "ar-AE"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L46
            goto L43
        L20:
            java.lang.String r0 = "ckb"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L29
            goto L43
        L29:
            com.checkout.components.interfaces.localisation.Locale$Customised r2 = new com.checkout.components.interfaces.localisation.Locale$Customised
            r2.<init>(r0)
            return r2
        L2f:
            java.lang.String r0 = "en"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L38
            goto L43
        L38:
            com.checkout.components.interfaces.localisation.Locale$En r2 = com.checkout.components.interfaces.localisation.Locale.En.INSTANCE
            return r2
        L3b:
            java.lang.String r0 = "ar"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L46
        L43:
            com.checkout.components.interfaces.localisation.Locale$En r2 = com.checkout.components.interfaces.localisation.Locale.En.INSTANCE
            return r2
        L46:
            com.checkout.components.interfaces.localisation.Locale$Ar r2 = com.checkout.components.interfaces.localisation.Locale.Ar.INSTANCE
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Qg.i.b(java.lang.String):com.checkout.components.interfaces.localisation.Locale");
    }

    public final G8.o a() {
        final int i10 = 0;
        final int i11 = 1;
        return new G8.o(new Mi.c(18), new Function1(this) { // from class: Qg.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f12923b;

            {
                this.f12923b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        PaymentMethodComponent component = (PaymentMethodComponent) obj;
                        Intrinsics.d(component, "component");
                        i iVar = this.f12923b;
                        E0 e02 = iVar.f12941g;
                        Continuation continuation = null;
                        if (e02 != null) {
                            e02.b(null);
                        }
                        iVar.f12941g = J.x(iVar.f12936b, null, null, new F(iVar, component, continuation, 13), 3);
                        return Unit.INSTANCE;
                    default:
                        CardMetadata cardMetadata = (CardMetadata) obj;
                        Intrinsics.d(cardMetadata, "cardMetadata");
                        this.f12923b.c("onCardBinChanged", y.q(new Pair("bin", cardMetadata.getBin()), new Pair("scheme", cardMetadata.getScheme())));
                        return CallbackResult.Accepted.INSTANCE;
                }
            }
        }, null, new B.F(12, this), new e(this, null), new Function1(this) { // from class: Qg.d

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i f12923b;

            {
                this.f12923b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i11) {
                    case 0:
                        PaymentMethodComponent component = (PaymentMethodComponent) obj;
                        Intrinsics.d(component, "component");
                        i iVar = this.f12923b;
                        E0 e02 = iVar.f12941g;
                        Continuation continuation = null;
                        if (e02 != null) {
                            e02.b(null);
                        }
                        iVar.f12941g = J.x(iVar.f12936b, null, null, new F(iVar, component, continuation, 13), 3);
                        return Unit.INSTANCE;
                    default:
                        CardMetadata cardMetadata = (CardMetadata) obj;
                        Intrinsics.d(cardMetadata, "cardMetadata");
                        this.f12923b.c("onCardBinChanged", y.q(new Pair("bin", cardMetadata.getBin()), new Pair("scheme", cardMetadata.getScheme())));
                        return CallbackResult.Accepted.INSTANCE;
                }
            }
        }, null, 396);
    }

    public final void c(String str, Map map) {
        HashMap hashMap = new HashMap(map);
        hashMap.put("type", str);
        J.x(this.f12936b, null, null, new g(this, hashMap, null, 0), 3);
    }

    public final void d() {
        E0 e02 = this.f12941g;
        if (e02 != null) {
            e02.b(null);
        }
        this.f12941g = null;
        this.f12939e = null;
        this.f12940f = null;
        j jVar = this.f12942h;
        if (jVar != null) {
            jVar.a();
        }
        this.f12942h = null;
        this.f12943i = null;
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        this.f12937c = null;
    }

    @Override // Sh.i
    public final void onListen(Object obj, Sh.g gVar) {
        this.f12937c = (Sh.h) gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0345 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0360  */
    @Override // io.flutter.plugin.common.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r74, io.flutter.plugin.common.MethodChannel.Result r75) {
        /*
            Method dump skipped, instructions count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Qg.i.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }
}
