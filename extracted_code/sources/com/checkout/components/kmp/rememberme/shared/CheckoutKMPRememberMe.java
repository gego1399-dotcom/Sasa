package com.checkout.components.kmp.rememberme.shared;

import B9.e;
import Cm.l;
import I9.n;
import U.m;
import V8.a;
import V8.d;
import a.AbstractC1046a;
import a0.C1053G;
import b9.C1485E;
import b9.z;
import bl.C1543a;
import bl.j;
import bl.k;
import d9.C2876h;
import dc.C2914i0;
import em.C3224a;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h9.AbstractC3561e;
import ie.i;
import im.c;
import io.sentry.util.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import km.C4070a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import t0.C4834o;
import t0.InterfaceC4837r;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\fJ'\u0010\u0010\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR'\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00060!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u001d\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/checkout/components/kmp/rememberme/shared/CheckoutKMPRememberMe;", "", "Lb9/E;", "config", "<init>", "(Lb9/E;)V", "", "AuthenticationView", "(Lh0/o;I)V", "Lt0/r;", "modifier", "SecuredTextView", "(Lt0/r;Lh0/o;II)V", "InfoTextView", "Lkotlin/Function0;", "onButtonClick", "InfoDialogView", "(Lkotlin/jvm/functions/Function0;Lt0/r;Lh0/o;II)V", "", "email", "Lkotlin/Result;", "", "isAccountAvailable-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isAccountAvailable", "cleanup", "()V", "LU8/d;", "createHintUseCase$delegate", "Lkotlin/Lazy;", "getCreateHintUseCase", "()LU8/d;", "createHintUseCase", "Lkotlin/Function1;", "Lb9/z;", "clickHandler$delegate", "getClickHandler", "()Lkotlin/jvm/functions/Function1;", "clickHandler", "Lc9/c;", "designTokens$delegate", "getDesignTokens", "()Lc9/c;", "designTokens", "Ld9/h;", "resourceProvider$delegate", "getResourceProvider", "()Ld9/h;", "resourceProvider", "rememberme_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CheckoutKMPRememberMe {
    public static final int $stable = 8;

    /* renamed from: clickHandler$delegate, reason: from kotlin metadata */
    private final Lazy clickHandler;

    /* renamed from: createHintUseCase$delegate, reason: from kotlin metadata */
    private final Lazy createHintUseCase;

    /* renamed from: designTokens$delegate, reason: from kotlin metadata */
    private final Lazy designTokens;

    /* renamed from: resourceProvider$delegate, reason: from kotlin metadata */
    private final Lazy resourceProvider;

    public CheckoutKMPRememberMe(C1485E config) {
        Intrinsics.d(config, "config");
        this.createHintUseCase = LazyKt.lazy(new C1053G(2));
        this.clickHandler = LazyKt.lazy(new C1053G(3));
        this.designTokens = LazyKt.lazy(new C1053G(4));
        this.resourceProvider = LazyKt.lazy(new C1053G(5));
        a.a();
        C4070a c4070a = d.f16907a;
        e eVar = new e(27, config);
        C4070a c4070a2 = new C4070a();
        eVar.invoke(c4070a2);
        e eVar2 = new e(26, c4070a2);
        C3224a c3224a = new C3224a();
        eVar2.invoke(c3224a);
        A8.a aVar = c3224a.f44247a;
        i iVar = (i) aVar.f691c;
        iVar.l("Create eager instances ...");
        long a2 = j.a();
        C2914i0 c2914i0 = (C2914i0) aVar.f694f;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c2914i0.f42132d;
        im.d[] dVarArr = (im.d[]) concurrentHashMap.values().toArray(new im.d[0]);
        ArrayList z5 = CollectionsKt.z(Arrays.copyOf(dVarArr, dVarArr.length));
        concurrentHashMap.clear();
        A8.a aVar2 = (A8.a) c2914i0.f42131c;
        A8.a aVar3 = new A8.a((i) aVar2.f691c, ((nm.a) aVar2.f693e).f53315d, w.f50902a.b(c.class), null, null);
        Iterator it = z5.iterator();
        while (it.hasNext()) {
            ((im.d) it.next()).c(aVar3);
        }
        long a10 = k.a(a2);
        StringBuilder sb2 = new StringBuilder("Created eager instances in ");
        g gVar = C1543a.f23213b;
        sb2.append(C1543a.h(a10, bl.c.f23220c) / 1000.0d);
        sb2.append(" ms");
        iVar.l(sb2.toString());
        a.f16904e = c3224a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthenticationView$lambda$4(CheckoutKMPRememberMe checkoutKMPRememberMe, int i10, InterfaceC3500o interfaceC3500o, int i11) {
        checkoutKMPRememberMe.AuthenticationView(interfaceC3500o, C3474b.t(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoDialogView$lambda$9(CheckoutKMPRememberMe checkoutKMPRememberMe, Function0 function0, InterfaceC4837r interfaceC4837r, int i10, int i11, InterfaceC3500o interfaceC3500o, int i12) {
        checkoutKMPRememberMe.InfoDialogView(function0, interfaceC4837r, interfaceC3500o, C3474b.t(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoTextView$lambda$7$lambda$6(CheckoutKMPRememberMe checkoutKMPRememberMe) {
        checkoutKMPRememberMe.getClickHandler().invoke(z.f22957a);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoTextView$lambda$8(CheckoutKMPRememberMe checkoutKMPRememberMe, InterfaceC4837r interfaceC4837r, int i10, int i11, InterfaceC3500o interfaceC3500o, int i12) {
        checkoutKMPRememberMe.InfoTextView(interfaceC4837r, interfaceC3500o, C3474b.t(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecuredTextView$lambda$5(CheckoutKMPRememberMe checkoutKMPRememberMe, InterfaceC4837r interfaceC4837r, int i10, int i11, InterfaceC3500o interfaceC3500o, int i12) {
        checkoutKMPRememberMe.SecuredTextView(interfaceC4837r, interfaceC3500o, C3474b.t(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 clickHandler_delegate$lambda$1() {
        C3224a c3224a = a.f16904e;
        A8.a aVar = c3224a != null ? c3224a.f44247a : null;
        if (aVar == null) {
            throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
        }
        try {
            return (Function1) ((nm.a) aVar.f693e).f53315d.a(w.f50902a.b(Function1.class), null);
        } catch (Exception e10) {
            throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(Function1.class).v(), ": ", e10.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final U8.d createHintUseCase_delegate$lambda$0() {
        C3224a c3224a = a.f16904e;
        A8.a aVar = c3224a != null ? c3224a.f44247a : null;
        if (aVar == null) {
            throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
        }
        try {
            return (U8.d) ((nm.a) aVar.f693e).f53315d.a(w.f50902a.b(U8.d.class), null);
        } catch (Exception e10) {
            throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(U8.d.class).v(), ": ", e10.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c9.c designTokens_delegate$lambda$2() {
        C3224a c3224a = a.f16904e;
        A8.a aVar = c3224a != null ? c3224a.f44247a : null;
        if (aVar == null) {
            throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
        }
        try {
            return (c9.c) ((nm.a) aVar.f693e).f53315d.a(w.f50902a.b(c9.c.class), null);
        } catch (Exception e10) {
            throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(c9.c.class).v(), ": ", e10.getMessage()));
        }
    }

    private final Function1<z, Unit> getClickHandler() {
        return (Function1) this.clickHandler.getValue();
    }

    private final U8.d getCreateHintUseCase() {
        return (U8.d) this.createHintUseCase.getValue();
    }

    private final c9.c getDesignTokens() {
        return (c9.c) this.designTokens.getValue();
    }

    private final C2876h getResourceProvider() {
        return (C2876h) this.resourceProvider.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2876h resourceProvider_delegate$lambda$3() {
        C3224a c3224a = a.f16904e;
        A8.a aVar = c3224a != null ? c3224a.f44247a : null;
        if (aVar == null) {
            throw new IllegalStateException("RememberMe Koin context not initialized. Make sure CheckoutKMPRememberMe is instantiated first.");
        }
        try {
            return (C2876h) ((nm.a) aVar.f693e).f53315d.a(w.f50902a.b(C2876h.class), null);
        } catch (Exception e10) {
            throw new IllegalStateException(Re.j.p("Failed to resolve dependency ", w.f50902a.b(C2876h.class).v(), ": ", e10.getMessage()));
        }
    }

    public final void AuthenticationView(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(448904134);
        int i11 = i10 & 1;
        if (c3507s.N(i11, i11 != 0)) {
            l.c(c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.g(i10, 4, this);
        }
    }

    public final void InfoDialogView(Function0<Unit> onButtonClick, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        InterfaceC4837r interfaceC4837r2;
        Intrinsics.d(onButtonClick, "onButtonClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-389316711);
        if ((i10 & 6) == 0) {
            i12 = (c3507s.h(onButtonClick) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c3507s.f(interfaceC4837r) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c3507s.h(this) ? 256 : 128;
        }
        if (c3507s.N(i12 & 1, (i12 & 147) != 146)) {
            InterfaceC4837r interfaceC4837r3 = i13 != 0 ? C4834o.f54997a : interfaceC4837r;
            AbstractC3561e.a(((i12 << 9) & 7168) | ((i12 >> 3) & 14), getDesignTokens(), getResourceProvider(), c3507s, onButtonClick, interfaceC4837r3);
            interfaceC4837r2 = interfaceC4837r3;
        } else {
            c3507s.Q();
            interfaceC4837r2 = interfaceC4837r;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new n(this, onButtonClick, interfaceC4837r2, i10, i11);
        }
    }

    public final void InfoTextView(InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        InterfaceC4837r interfaceC4837r2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-166721934);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s.h(this) ? 32 : 16;
        }
        if (c3507s.N(i12 & 1, (i12 & 19) != 18)) {
            InterfaceC4837r interfaceC4837r3 = i13 != 0 ? C4834o.f54997a : interfaceC4837r;
            C2876h resourceProvider = getResourceProvider();
            int i14 = i12;
            c9.c designTokens = getDesignTokens();
            boolean h6 = c3507s.h(this);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new m(25, this);
                c3507s.g0(K5);
            }
            AbstractC1046a.a((i14 << 6) & 896, designTokens, resourceProvider, c3507s, (Function0) K5, interfaceC4837r3);
            interfaceC4837r2 = interfaceC4837r3;
        } else {
            c3507s.Q();
            interfaceC4837r2 = interfaceC4837r;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new a9.a(this, interfaceC4837r2, i10, i11, 1);
        }
    }

    public final void SecuredTextView(InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(469027509);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s.h(this) ? 32 : 16;
        }
        if (c3507s.N(i12 & 1, (i12 & 19) != 18)) {
            if (i13 != 0) {
                interfaceC4837r = C4834o.f54997a;
            }
            android.support.v4.media.session.a.c(getDesignTokens(), interfaceC4837r, c3507s, (i12 << 3) & 112, 0);
        } else {
            c3507s.Q();
        }
        InterfaceC4837r interfaceC4837r2 = interfaceC4837r;
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new a9.a(this, interfaceC4837r2, i10, i11, 0);
        }
    }

    public final void cleanup() {
        a.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: isAccountAvailable-gIAlu-s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m14isAccountAvailablegIAlus(java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Boolean>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof a9.b
            if (r0 == 0) goto L13
            r0 = r6
            a9.b r0 = (a9.b) r0
            int r1 = r0.f19860l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19860l = r1
            goto L18
        L13:
            a9.b r0 = new a9.b
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f19858j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f19860l
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.a(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r5 = r6.getValue()
            return r5
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.a(r6)
            U8.d r6 = r4.getCreateHintUseCase()
            r0.f19860l = r3
            java.lang.Object r5 = r6.a(r5, r0)
            if (r5 != r1) goto L47
            return r1
        L47:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe.m14isAccountAvailablegIAlus(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
