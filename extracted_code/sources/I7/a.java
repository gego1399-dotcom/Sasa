package I7;

import A0.M;
import O7.g;
import aa.C1135a;
import aa.C1136b;
import aa.C1138d;
import android.text.TextUtils;
import androidx.lifecycle.g0;
import com.checkout.components.interfaces.component.CardScanner;
import com.checkout.components.interfaces.model.CardMetadata;
import com.checkout.components.interfaces.uicustomisation.designtoken.ColorTokens;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultColors;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.model.CardScheme;
import com.google.android.gms.auth.api.signin.internal.i;
import com.google.android.recaptcha.internal.C2565v3;
import dl.J;
import gl.C3434V;
import gl.a0;
import gl.l0;
import h0.H0;
import h0.InterfaceC3475b0;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.t;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m7.C4213c;
import s7.C4785b;
import s7.C4786c;
import s7.C4787d;
import s7.C4789f;
import t0.InterfaceC4837r;
import y7.C5324a;

/* loaded from: classes3.dex */
public final class a extends G7.d {

    /* renamed from: H, reason: collision with root package name */
    public final D7.a f7579H;

    /* renamed from: I, reason: collision with root package name */
    public final g f7580I;

    /* renamed from: J, reason: collision with root package name */
    public final O8.a f7581J;

    /* renamed from: K, reason: collision with root package name */
    public final C5324a f7582K;

    /* renamed from: L, reason: collision with root package name */
    public final P8.b f7583L;

    /* renamed from: M, reason: collision with root package name */
    public final Function1 f7584M;

    /* renamed from: N, reason: collision with root package name */
    public final i f7585N;

    /* renamed from: O, reason: collision with root package name */
    public final CardScanner f7586O;

    /* renamed from: P, reason: collision with root package name */
    public final l0 f7587P;

    /* renamed from: Q, reason: collision with root package name */
    public final l0 f7588Q;

    /* renamed from: R, reason: collision with root package name */
    public final C3434V f7589R;

    /* renamed from: S, reason: collision with root package name */
    public final InterfaceC3475b0 f7590S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(L8.a styleMapper, L8.a stateMapper, L8.a labelStyleMapper, L8.a labelStateMapper, L8.a containerMapper, D7.a cardValidator, g paymentStateManager, C4785b cardNumberStyle, O8.a resourceProvider, C5324a cardMetaDataRepository, P8.b schemeChoiceUiVisibilityUseCase, DesignTokens designTokens, Function0 onChangeInvocation, Function1 function1, Locale locale, i cardTypeValidator, CardScanner cardScanner) {
        super(styleMapper, stateMapper, paymentStateManager, resourceProvider, cardNumberStyle.f54813a, onChangeInvocation);
        ColorTokens colorTokens;
        Intrinsics.d(styleMapper, "styleMapper");
        Intrinsics.d(stateMapper, "stateMapper");
        Intrinsics.d(labelStyleMapper, "labelStyleMapper");
        Intrinsics.d(labelStateMapper, "labelStateMapper");
        Intrinsics.d(containerMapper, "containerMapper");
        Intrinsics.d(cardValidator, "cardValidator");
        Intrinsics.d(paymentStateManager, "paymentStateManager");
        Intrinsics.d(cardNumberStyle, "cardNumberStyle");
        C4789f c4789f = cardNumberStyle.f54817e;
        Z9.g gVar = c4789f.f54832b;
        Z9.g gVar2 = c4789f.f54831a;
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(cardMetaDataRepository, "cardMetaDataRepository");
        Intrinsics.d(schemeChoiceUiVisibilityUseCase, "schemeChoiceUiVisibilityUseCase");
        Intrinsics.d(onChangeInvocation, "onChangeInvocation");
        Intrinsics.d(locale, "locale");
        Intrinsics.d(cardTypeValidator, "cardTypeValidator");
        this.f7579H = cardValidator;
        this.f7580I = paymentStateManager;
        this.f7581J = resourceProvider;
        this.f7582K = cardMetaDataRepository;
        this.f7583L = schemeChoiceUiVisibilityUseCase;
        this.f7584M = function1;
        this.f7585N = cardTypeValidator;
        this.f7586O = cardScanner;
        this.f7587P = a0.c(CollectionsKt.emptyList());
        l0 c2 = a0.c(t.f50853a);
        this.f7588Q = c2;
        this.f7589R = new C3434V(c2);
        Z9.g gVar3 = cardNumberStyle.f54814b;
        C1138d c1138d = (C1138d) labelStyleMapper.a(gVar3);
        Z9.c cVar = cardNumberStyle.f54815c;
        InterfaceC4837r interfaceC4837r = (InterfaceC4837r) containerMapper.a(cardNumberStyle.f54816d);
        this.f7590S = androidx.compose.runtime.d.j(new C4786c(c1138d, (Y9.d) labelStateMapper.a(gVar3), cVar, interfaceC4837r, M.d((designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? DefaultColors.ACTION : colorTokens.getColorAction()), new s7.g((C1138d) labelStyleMapper.a(gVar2), (Y9.d) labelStateMapper.a(gVar2), (C1138d) labelStyleMapper.a(gVar), (Y9.d) labelStateMapper.a(gVar), c4789f.f54833c, M.d(c4789f.f54834d))));
        ((H0) this.f5588E).setValue(C1135a.a(y(), C1136b.a(y().f19861a, null, null, new Dc.c(paymentStateManager.f11192f, TextUtils.getLayoutDirectionFromLocale(locale) == 1), null, 32703)));
        Continuation continuation = null;
        J.x(g0.e(this), null, null, new C4213c(this, continuation, 0), 3);
        J.x(g0.e(this), null, null, new C4213c(this, continuation, 3), 3);
        J.x(g0.e(this), null, null, new C4213c(this, continuation, 2), 3);
        J.x(g0.e(this), null, null, new C4213c(this, continuation, 1), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r6 == r8) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object K(I7.a r6, U.f r7, Cj.c r8) {
        /*
            y7.a r0 = r6.f7582K
            boolean r1 = r8 instanceof m7.t
            if (r1 == 0) goto L15
            r1 = r8
            m7.t r1 = (m7.t) r1
            int r2 = r1.n
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.n = r2
            goto L1a
        L15:
            m7.t r1 = new m7.t
            r1.<init>(r6, r8)
        L1a:
            java.lang.Object r6 = r1.f51700l
            java.lang.Object r8 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r1.n
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            s7.h r7 = r1.f51699k
            kotlin.ResultKt.a(r6)
            goto L73
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            U.f r7 = r1.f51698j
            kotlin.ResultKt.a(r6)
            goto L4c
        L3e:
            kotlin.ResultKt.a(r6)
            r1.f51698j = r7
            r1.n = r4
            java.lang.Object r6 = r7.invoke(r1)
            if (r6 != r8) goto L4c
            goto L71
        L4c:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r6 = r6.getValue()
            s7.h r2 = new s7.h
            r5 = 0
            r2.<init>(r5, r5)
            boolean r5 = kotlin.Result.m72isFailureimpl(r6)
            if (r5 == 0) goto L94
            boolean r5 = r0.b()
            if (r5 == 0) goto L94
            r6 = 0
            r1.f51698j = r6
            r1.f51699k = r2
            r1.n = r3
            java.lang.Object r6 = r7.invoke(r1)
            if (r6 != r8) goto L72
        L71:
            return r8
        L72:
            r7 = r2
        L73:
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r6 = r6.getValue()
            boolean r8 = r7.f54842b
            r7.getClass()
            s7.h r2 = new s7.h
            r2.<init>(r4, r8)
            boolean r7 = kotlin.Result.m72isFailureimpl(r6)
            if (r7 == 0) goto L94
            boolean r7 = r0.b()
            if (r7 == 0) goto L94
            s7.h r2 = new s7.h
            r2.<init>(r4, r4)
        L94:
            kotlin.Pair r7 = new kotlin.Pair
            kotlin.Result r6 = kotlin.Result.m65boximpl(r6)
            r7.<init>(r6, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: I7.a.K(I7.a, U.f, Cj.c):java.lang.Object");
    }

    @Override // G7.d
    public final void D(String validInputText) {
        Object value;
        Object value2;
        Intrinsics.d(validInputText, "validInputText");
        int length = validInputText.length();
        Continuation continuation = null;
        g gVar = this.f7580I;
        if (length >= 8 && gVar.f11195i.getValue() == null && ((CharSequence) gVar.f11190d.getValue()).length() == 0) {
            J.x(g0.e(this), null, null, new C2565v3(validInputText, this, continuation, 13), 3);
        } else if (validInputText.length() == 8 && gVar.f11195i.getValue() == null) {
            J.x(g0.e(this), null, null, new C2565v3(validInputText, this, continuation, 13), 3);
        } else if (validInputText.length() < 8) {
            l0 l0Var = gVar.f11195i;
            do {
                value = l0Var.getValue();
            } while (!l0Var.h(value, null));
        }
        x().f18687a.f18689a.setValue(validInputText);
        l0 l0Var2 = gVar.f11190d;
        do {
            value2 = l0Var2.getValue();
        } while (!l0Var2.h(value2, validInputText));
    }

    @Override // G7.d
    public final N8.c G(String inputText) {
        Object value;
        Object value2;
        Object value3;
        Intrinsics.d(inputText, "inputText");
        g gVar = this.f7580I;
        l0 l0Var = gVar.f11206w;
        l0 l0Var2 = gVar.f11192f;
        if (((Boolean) l0Var.getValue()).booleanValue()) {
            J(inputText);
        }
        N8.c I10 = I(inputText, ((Boolean) ((H0) this.f5586C).getValue()).booleanValue(), ((Boolean) gVar.f11203s.getValue()).booleanValue());
        if (!(I10 instanceof N8.b)) {
            if (!(I10 instanceof N8.a)) {
                throw new NoWhenBranchMatchedException();
            }
            l0 l0Var3 = gVar.f11198l;
            do {
                value = l0Var3.getValue();
                ((Boolean) value).getClass();
            } while (!l0Var3.h(value, Boolean.FALSE));
            return H(I10);
        }
        if (inputText.length() < 8) {
            CardScheme cardScheme = (CardScheme) ((N8.b) I10).f10594a;
            do {
                value3 = l0Var2.getValue();
            } while (!l0Var2.h(value3, cardScheme));
            l0 l0Var4 = gVar.f11208y;
            l0Var4.getClass();
            l0Var4.j(null, "");
        } else if (gVar.f11193g.getValue() == CardScheme.UNKNOWN && inputText.length() >= 8 && gVar.f11195i.getValue() != null) {
            CardScheme cardScheme2 = (CardScheme) ((N8.b) I10).f10594a;
            do {
                value2 = l0Var2.getValue();
            } while (!l0Var2.h(value2, cardScheme2));
        }
        x().f18687a.f18690b.setValue(CollectionsKt.a0(((CardScheme) ((N8.b) I10).f10594a).getLengths()));
        return H(new N8.b(Unit.INSTANCE));
    }

    public final N8.c H(N8.c cVar) {
        Object value;
        Object value2;
        g gVar = this.f7580I;
        l0 l0Var = gVar.f11208y;
        l0 l0Var2 = gVar.f11198l;
        if (((CharSequence) l0Var.getValue()).length() == 0) {
            do {
                value2 = l0Var2.getValue();
                ((Boolean) value2).getClass();
            } while (!l0Var2.h(value2, Boolean.valueOf(cVar instanceof N8.b)));
            return cVar;
        }
        do {
            value = l0Var2.getValue();
            ((Boolean) value).getClass();
        } while (!l0Var2.h(value, Boolean.FALSE));
        String message = (String) gVar.f11208y.getValue();
        Intrinsics.d(message, "message");
        return new N8.a(new X9.a("ValidationError:1005", message));
    }

    public final N8.c I(String cardNumber, boolean z5, boolean z6) {
        D7.a aVar = this.f7579H;
        g gVar = this.f7580I;
        if (z5 || z6) {
            CardMetadata cardMetadata = (CardMetadata) gVar.f11195i.getValue();
            String scheme = cardMetadata != null ? cardMetadata.getScheme() : null;
            CardMetadata cardMetadata2 = (CardMetadata) gVar.f11195i.getValue();
            return aVar.a(cardNumber, scheme, cardMetadata2 != null ? cardMetadata2.getSchemeLocal() : null);
        }
        CardMetadata cardMetadata3 = (CardMetadata) gVar.f11195i.getValue();
        String scheme2 = cardMetadata3 != null ? cardMetadata3.getScheme() : null;
        CardMetadata cardMetadata4 = (CardMetadata) gVar.f11195i.getValue();
        String schemeLocal = cardMetadata4 != null ? cardMetadata4.getSchemeLocal() : null;
        aVar.getClass();
        Intrinsics.d(cardNumber, "cardNumber");
        return aVar.f3404c.W0(new C4787d(cardNumber, true, scheme2 != null ? za.i.q0(scheme2) : null, schemeLocal != null ? za.i.q0(schemeLocal) : null));
    }

    public final void J(String str) {
        Object value;
        Object value2;
        g gVar = this.f7580I;
        l0 l0Var = gVar.f11195i;
        l0 l0Var2 = gVar.m;
        CardMetadata cardMetadata = (CardMetadata) l0Var.getValue();
        String scheme = cardMetadata != null ? cardMetadata.getScheme() : null;
        CardMetadata cardMetadata2 = (CardMetadata) gVar.f11195i.getValue();
        N8.c a2 = this.f7579H.a(str, scheme, cardMetadata2 != null ? cardMetadata2.getSchemeLocal() : null);
        if (a2 instanceof N8.b) {
            do {
                value2 = l0Var2.getValue();
                ((Boolean) value2).getClass();
            } while (!l0Var2.h(value2, Boolean.TRUE));
            M();
            return;
        }
        if (!(a2 instanceof N8.a)) {
            throw new NoWhenBranchMatchedException();
        }
        do {
            value = l0Var2.getValue();
            ((Boolean) value).getClass();
        } while (!l0Var2.h(value, Boolean.FALSE));
        M();
        b(false);
    }

    public final C4786c L() {
        return (C4786c) ((H0) this.f7590S).getValue();
    }

    public final void M() {
        Object value;
        g gVar = this.f7580I;
        if (((Boolean) gVar.f11206w.getValue()).booleanValue()) {
            l0 l0Var = gVar.f11206w;
            do {
                value = l0Var.getValue();
                ((Boolean) value).getClass();
            } while (!l0Var.h(value, Boolean.FALSE));
        }
    }

    @Override // G7.d
    public final boolean z(char c2) {
        return Character.isDigit(c2);
    }
}
