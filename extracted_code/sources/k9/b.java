package k9;

import B.C0174z0;
import B.F;
import D.I;
import F.A;
import F.C0358t;
import I.C;
import Rj.InterfaceC0851g;
import T0.C0929t0;
import android.content.Context;
import android.view.View;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.api.TokenizableComponent;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.model.UpdateDetails;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.checkout.components.paymentmethods.core.savedcard.model.SchemeImageStyle;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.talabat.R;
import dl.E0;
import gl.C3434V;
import gl.j0;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.W;
import j6.C3927b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import l9.C4146a;
import m9.C4217c;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import p9.C4574h;
import p9.C4575i;
import p9.InterfaceC4576j;
import q1.t;

/* loaded from: classes3.dex */
public final class b implements PaymentMethodComponent {

    /* renamed from: a, reason: collision with root package name */
    public final j f50554a;

    /* renamed from: b, reason: collision with root package name */
    public final m9.m f50555b;

    /* renamed from: c, reason: collision with root package name */
    public final m9.l f50556c;

    /* renamed from: d, reason: collision with root package name */
    public final DesignTokens f50557d;

    /* renamed from: e, reason: collision with root package name */
    public final C3434V f50558e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f50559f;

    /* renamed from: g, reason: collision with root package name */
    public final t f50560g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f50561h;

    /* renamed from: i, reason: collision with root package name */
    public final PaymentMethodName f50562i;

    /* renamed from: j, reason: collision with root package name */
    public final O9.g f50563j;

    public b(j jVar, m9.m mVar, m9.h hVar, m9.l lVar, DesignTokens designTokens, C3434V c3434v, boolean z5, t tVar, boolean z6) {
        this.f50554a = jVar;
        this.f50555b = mVar;
        this.f50556c = lVar;
        this.f50557d = designTokens;
        this.f50558e = c3434v;
        this.f50559f = z5;
        this.f50560g = tVar;
        this.f50561h = z6;
        jVar.f50598r = hVar.f51725a;
        jVar.f50599s = hVar.f51726b;
        jVar.f50600t = hVar.f51727c;
        Function1 function1 = hVar.f51728d;
        jVar.u = function1;
        C c2 = jVar.f50601v;
        boolean z10 = function1 == null;
        boolean z11 = c2.f6712a;
        c2.f6712a = true;
        if (z11 && !z10) {
            c2.f6713b = true;
            InterfaceC4576j q5 = jVar.f50584b.q();
            C4575i c4575i = q5 instanceof C4575i ? (C4575i) q5 : null;
            if (c4575i != null) {
                jVar.b(true, c4575i.f53946a);
            }
        }
        this.f50562i = PaymentMethodName.INSTANCE.getStoredCard();
        this.f50563j = new O9.g(2, jVar.n);
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final void Render(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.W(-169974167);
        a((i10 << 6) & 896, 3, c3507s, null, false);
        c3507s.p(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r20, int r21, h0.InterfaceC3500o r22, kotlin.jvm.functions.Function2 r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.b.a(int, int, h0.o, kotlin.jvm.functions.Function2, boolean):void");
    }

    public final void b(PaymentState paymentState, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2047192488);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(paymentState) : c3507s.h(paymentState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(this) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            AbstractC2205j0.e(this.f50557d, null, p0.h.d(1561397128, new e(this, paymentState, 0), c3507s), c3507s, DesignTokens.$stable | 384);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(this, paymentState, i10, 13);
        }
    }

    public final void c(PaymentState paymentState, Function0 function0, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1961707462);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(paymentState) : c3507s.h(paymentState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(function0) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(this) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            int i12 = DesignTokens.$stable;
            int i13 = i11 << 6;
            AbstractC2083t.i(this.f50556c, this.f50557d, paymentState, function0, c3507s, (i12 << 3) | 8 | i12 | (PaymentState.$stable << 6) | (i13 & 896) | (i13 & 7168));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h((Object) this, (Object) paymentState, function0, i10, 12);
        }
    }

    public final void d(final k kVar, final Function1 function1, InterfaceC3500o interfaceC3500o, final int i10) {
        C3507s c3507s;
        ArrayList i11;
        List list;
        int collectionSizeOrDefault;
        C4557b c4557b;
        C4557b c4557b2;
        ArrayList arrayList;
        int collectionSizeOrDefault2;
        SavedCardRowItem copy;
        SavedCardRowItem copy2;
        C4557b d7;
        m9.l lVar;
        W w6;
        m9.m mVar = this.f50555b;
        m9.k kVar2 = mVar.f51741c;
        m9.k kVar3 = mVar.f51740b;
        j jVar = this.f50554a;
        C4146a c4146a = jVar.f50603x;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1016464812);
        int i12 = (i10 & 6) == 0 ? (c3507s2.h(kVar) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i12 |= c3507s2.h(function1) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c3507s2.h(this) ? 256 : 128;
        }
        if (!c3507s2.N(i12 & 1, (i12 & 147) != 146)) {
            c3507s = c3507s2;
            c3507s.Q();
        } else {
            if (kVar.f50608d) {
                c3507s2.W(-1983597225);
                b((PaymentState) function1.invoke("stored_card_new_card"), c3507s2, PaymentState.$stable | ((i12 >> 3) & 112));
                c3507s2.p(false);
                C3497m0 r5 = c3507s2.r();
                if (r5 != null) {
                    final int i13 = 1;
                    r5.f45846d = new Function2(this) { // from class: k9.d

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ b f50567b;

                        {
                            this.f50567b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i14 = i13;
                            InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                            ((Integer) obj2).intValue();
                            switch (i14) {
                                case 0:
                                    this.f50567b.d(kVar, function1, interfaceC3500o2, C3474b.t(i10 | 1));
                                    break;
                                default:
                                    this.f50567b.d(kVar, function1, interfaceC3500o2, C3474b.t(i10 | 1));
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            c3507s2.W(-1992158898);
            c3507s2.p(false);
            StoredCardInstrument f6 = jVar.f();
            SavedCardRowItem a2 = f6 != null ? c4146a.a(f6) : null;
            h hVar = kVar.f50605a;
            h hVar2 = h.f50578a;
            m9.l lVar2 = this.f50556c;
            if (hVar != hVar2 || a2 == null) {
                c3507s = c3507s2;
                c3507s.W(-1982004786);
                if (kVar2 != null) {
                    Function2 function2 = kVar2.f51733a;
                    ArrayList i14 = jVar.i();
                    collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(i14, 10);
                    i11 = new ArrayList(collectionSizeOrDefault2);
                    int size = i14.size();
                    int i15 = 0;
                    while (i15 < size) {
                        Object obj = i14.get(i15);
                        i15++;
                        Function2 function22 = function2;
                        copy = r27.copy((r29 & 1) != 0 ? r27.id : null, (r29 & 2) != 0 ? r27.bin : null, (r29 & 4) != 0 ? r27.cardImageStyles : null, (r29 & 8) != 0 ? r27.isDefault : false, (r29 & 16) != 0 ? r27.isSupported : false, (r29 & 32) != 0 ? r27.isExpired : false, (r29 & 64) != 0 ? r27.expiredLabelViewItem : null, (r29 & 128) != 0 ? r27.defaultLabelViewItem : null, (r29 & 256) != 0 ? r27.textLabelItem : null, (r29 & 512) != 0 ? r27.infoImageStyle : null, (r29 & 1024) != 0 ? r27.infoLabelItem : null, (r29 & 2048) != 0 ? r27.onClick : null, (r29 & 4096) != 0 ? r27.showCvvInputField : false, (r29 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? ((SavedCardRowItem) obj).content : function22);
                        i11.add(copy);
                        function2 = function22;
                    }
                } else {
                    i11 = jVar.i();
                }
                String g8 = jVar.g();
                C3434V c3434v = jVar.n;
                j0 j0Var = c3434v.f45566a;
                j0 j0Var2 = c3434v.f45566a;
                if (((k) j0Var.getValue()).f50608d) {
                    list = CollectionsKt.emptyList();
                } else {
                    List list2 = ((k) j0Var2.getValue()).f50606b;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list2) {
                        String instrumentReference = ((StoredCardInstrument) obj2).getInstrumentReference();
                        if (instrumentReference != null && !StringsKt.G1(instrumentReference)) {
                            arrayList2.add(obj2);
                        }
                    }
                    list = arrayList2;
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    StoredCardInstrument storedCardInstrument = (StoredCardInstrument) next;
                    Map map = ((k) j0Var2.getValue()).f50607c;
                    j0 j0Var3 = j0Var2;
                    C4217c c4217c = (C4217c) jVar.f50594l.get(storedCardInstrument);
                    if (c4217c == null) {
                        c4217c = jVar.f50588f.a(storedCardInstrument);
                    }
                    Iterator it2 = it;
                    boolean z5 = c4217c.f51708a;
                    String instrumentReference2 = storedCardInstrument.getInstrumentReference();
                    if (instrumentReference2 != null && map.containsKey(instrumentReference2)) {
                        arrayList = i11;
                        if (c4217c.f51709b == null && !z5) {
                            c4217c = new C4217c(z5, new m9.n((String) map.get(instrumentReference2)));
                        }
                    } else {
                        arrayList = i11;
                    }
                    if (!c4217c.a()) {
                        arrayList3.add(next);
                    }
                    j0Var2 = j0Var3;
                    it = it2;
                    i11 = arrayList;
                }
                ArrayList arrayList4 = i11;
                List w02 = CollectionsKt.w0(arrayList3, new Ec.d(5, jVar));
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(w02, 10);
                ArrayList arrayList5 = new ArrayList(collectionSizeOrDefault);
                Iterator it3 = w02.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(c4146a.a((StoredCardInstrument) it3.next()));
                }
                if (this.f50561h) {
                    c3507s.W(-1981458566);
                    c4557b = p0.h.d(-1176875494, new A(7, this, function1), c3507s);
                    c3507s.p(false);
                } else {
                    c3507s.W(-1981186014);
                    c3507s.p(false);
                    c4557b = null;
                }
                String a10 = lVar2.f51735a.a(R.string.cko_stored_card_saved_cards);
                Utils utils = Utils.INSTANCE;
                DesignTokens designTokens = lVar2.f51736b;
                W9.p a11 = lVar2.a(a10, utils.primaryColor(designTokens), utils.labelFont(designTokens));
                Function2 function23 = kVar2 != null ? kVar2.f51734b : null;
                if (function23 == null) {
                    c3507s.W(-1980567224);
                    c3507s.p(false);
                    c4557b2 = null;
                } else {
                    c3507s.W(-1980567223);
                    C4557b d8 = p0.h.d(-62128937, new c(0, function23), c3507s);
                    c3507s.p(false);
                    c4557b2 = d8;
                }
                im.c.d(arrayList4, g8, arrayList5, this.f50557d, "stored_card_saved_row_", c4557b, a11, p0.h.d(-439580486, new C0358t(12, this), c3507s), p0.h.d(1276911436, new Aj.b(19, this, function1), c3507s), null, mVar.f51743e, c4557b2, c3507s, (DesignTokens.$stable << 9) | 113270784, 0, 512);
                c3507s.p(false);
            } else {
                c3507s2.W(-1865083671);
                copy2 = a2.copy((r29 & 1) != 0 ? a2.id : null, (r29 & 2) != 0 ? a2.bin : null, (r29 & 4) != 0 ? a2.cardImageStyles : null, (r29 & 8) != 0 ? a2.isDefault : false, (r29 & 16) != 0 ? a2.isSupported : false, (r29 & 32) != 0 ? a2.isExpired : false, (r29 & 64) != 0 ? a2.expiredLabelViewItem : null, (r29 & 128) != 0 ? a2.defaultLabelViewItem : null, (r29 & 256) != 0 ? a2.textLabelItem : null, (r29 & 512) != 0 ? a2.infoImageStyle : null, (r29 & 1024) != 0 ? a2.infoLabelItem : null, (r29 & 2048) != 0 ? a2.onClick : null, (r29 & 4096) != 0 ? a2.showCvvInputField : false, (r29 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? a2.content : kVar3 != null ? kVar3.f51733a : null);
                SavedCardRowItem savedCardRowItem = a2;
                PaymentState paymentState = (PaymentState) function1.invoke(savedCardRowItem.getId());
                TokenizableComponent k10 = com.bumptech.glide.c.k(jVar, savedCardRowItem.getId());
                if (k10 == null) {
                    c3507s2.W(-1982570878);
                    c3507s2.p(false);
                    d7 = null;
                } else {
                    c3507s2.W(-1982570877);
                    d7 = p0.h.d(1658988963, new F(29, k10), c3507s2);
                    c3507s2.p(false);
                }
                Function2 function24 = kVar3 != null ? kVar3.f51734b : null;
                boolean h6 = c3507s2.h(jVar);
                Object K5 = c3507s2.K();
                W w10 = C3498n.f45850a;
                if (h6 || K5 == w10) {
                    lVar = lVar2;
                    w6 = w10;
                    I i16 = new I(0, jVar, j.class, "expand", "expand()V", 0, 19);
                    c3507s2.g0(i16);
                    K5 = i16;
                } else {
                    w6 = w10;
                    lVar = lVar2;
                }
                Function0 function0 = (Function0) ((InterfaceC0851g) K5);
                boolean h10 = c3507s2.h(this) | c3507s2.h(savedCardRowItem);
                Object K9 = c3507s2.K();
                if (h10 || K9 == w6) {
                    K9 = new C3927b(3, this, savedCardRowItem);
                    c3507s2.g0(K9);
                }
                int i17 = SavedCardRowItem.$stable;
                int i18 = DesignTokens.$stable;
                com.bumptech.glide.d.f(this.f50561h, this.f50557d, copy2, d7, function24, lVar, paymentState, function0, (Function0) K9, c3507s2, i17 | ((8 | i18) << 3) | (i18 << 6) | (PaymentState.$stable << 9));
                c3507s = c3507s2;
                c3507s.p(false);
            }
        }
        C3497m0 r6 = c3507s.r();
        if (r6 != null) {
            final int i19 = 0;
            r6.f45846d = new Function2(this) { // from class: k9.d

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f50567b;

                {
                    this.f50567b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj22) {
                    int i142 = i19;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj3;
                    ((Integer) obj22).intValue();
                    switch (i142) {
                        case 0:
                            this.f50567b.d(kVar, function1, interfaceC3500o2, C3474b.t(i10 | 1));
                            break;
                        default:
                            this.f50567b.d(kVar, function1, interfaceC3500o2, C3474b.t(i10 | 1));
                            break;
                    }
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public final void e(boolean z5, PaymentState paymentState, InterfaceC3500o interfaceC3500o, int i10) {
        boolean z6;
        int i11;
        C3507s c3507s;
        C4557b c4557b;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1757243666);
        if ((i10 & 6) == 0) {
            z6 = z5;
            i11 = (c3507s2.g(z6) ? 4 : 2) | i10;
        } else {
            z6 = z5;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s2.f(paymentState) : c3507s2.h(paymentState) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.h(this) ? 256 : 128;
        }
        if (c3507s2.N(i11 & 1, (i11 & 147) != 146)) {
            j jVar = this.f50554a;
            boolean h6 = c3507s2.h(jVar);
            Object K5 = c3507s2.K();
            if (h6 || K5 == C3498n.f45850a) {
                I i12 = new I(0, jVar, j.class, "selectNewCard", "selectNewCard()V", 0, 18);
                c3507s2.g0(i12);
                K5 = i12;
            }
            Function0 function0 = (Function0) ((InterfaceC0851g) K5);
            C4557b d7 = p0.h.d(-1370171865, new f(this, 0), c3507s2);
            m9.l lVar = this.f50556c;
            SchemeImageStyle schemeImageStyle = new SchemeImageStyle(lVar.f51738d, null, 2, null);
            W9.p c2 = lVar.c();
            W9.p b7 = lVar.b();
            String a2 = lVar.f51735a.a(R.string.cko_stored_card_use_a_new_card);
            Utils utils = Utils.INSTANCE;
            DesignTokens designTokens = lVar.f51736b;
            SavedCardRowItem savedCardRowItem = new SavedCardRowItem("stored_card_new_card", null, schemeImageStyle, false, true, false, c2, b7, lVar.a(a2, utils.primaryColor(designTokens), Font.copy$default(utils.subheadingFont(designTokens), null, null, FontWeight.SemiBold, 0, null, null, 59, null)), lVar.f51737c, lVar.d(null), function0, false, d7, 2, null);
            if (this.f50561h) {
                c3507s2.W(1311074284);
                C4557b d8 = p0.h.d(-1311313623, new e(this, paymentState, 1), c3507s2);
                c3507s2.p(false);
                c4557b = d8;
            } else {
                c3507s2.W(1311181296);
                c3507s2.p(false);
                c4557b = null;
            }
            m9.k kVar = this.f50555b.f51742d;
            c3507s = c3507s2;
            kc.d.l(this.f50557d, savedCardRowItem, z6, null, null, false, null, null, "stored_card_new_card_row", c4557b, kVar != null ? kVar.f51734b : null, false, false, null, c3507s, DesignTokens.$stable | 100663296 | (SavedCardRowItem.$stable << 3) | ((i11 << 6) & 896), 0, 14584);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new I9.o(this, z5, paymentState, i10, 3);
        }
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final ComponentName getName() {
        return this.f50562i;
    }

    @Override // com.checkout.components.interfaces.api.AvailabilityAware
    public final Object isAvailable(Continuation continuation) {
        return Boolean.TRUE;
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public final boolean isPayButtonRequired() {
        return !this.f50561h;
    }

    @Override // com.checkout.components.interfaces.api.Validatable
    public final Object isValid(Continuation continuation) {
        return this.f50554a.h(continuation);
    }

    @Override // com.checkout.components.interfaces.api.BaseComponent
    public final View provideView(View container) {
        Intrinsics.d(container, "container");
        Context context = container.getContext();
        Intrinsics.c(context, "getContext(...)");
        C0929t0 c0929t0 = new C0929t0(context);
        c0929t0.setContent(new C4557b(true, -1398764401, new f(this, 1)));
        return c0929t0;
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public final Object submit(Continuation continuation) {
        Object obj;
        j jVar = this.f50554a;
        String g8 = jVar.g();
        E0 e02 = null;
        if (g8 != null) {
            e02 = jVar.a(g8, new U.f(jVar, g8, e02, 8));
        } else if (jVar.f50584b.q() instanceof C4574h) {
            e02 = jVar.a("stored_card_new_card", new a(jVar, e02, 1));
        }
        if (e02 != null) {
            obj = e02.p(continuation);
            if (obj != Bj.h.getCOROUTINE_SUSPENDED()) {
                obj = Unit.INSTANCE;
            }
        } else {
            obj = Unit.INSTANCE;
        }
        return obj == Bj.h.getCOROUTINE_SUSPENDED() ? obj : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.checkout.components.interfaces.api.Tokenizable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tokenize(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof k9.o
            if (r0 == 0) goto L13
            r0 = r6
            k9.o r0 = (k9.o) r0
            int r1 = r0.f50624l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50624l = r1
            goto L18
        L13:
            k9.o r0 = new k9.o
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f50622j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f50624l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r6)
            goto L73
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.a(r6)
            r0.f50624l = r3
            k9.j r6 = r5.f50554a
            o2.d r2 = r6.f50584b
            p9.j r2 = r2.q()
            boolean r2 = r2 instanceof p9.C4574h
            if (r2 == 0) goto L5f
            k9.a r2 = new k9.a
            r3 = 0
            r4 = 0
            r2.<init>(r6, r3, r4)
            java.lang.String r3 = "stored_card_new_card"
            dl.E0 r6 = r6.a(r3, r2)
            if (r6 == 0) goto L6e
            java.lang.Object r6 = r6.p(r0)
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            if (r6 != r0) goto L5c
            goto L70
        L5c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            goto L70
        L5f:
            K8.b r0 = r6.f50589g
            if (r0 == 0) goto L6e
            W7.g r6 = r6.f50600t
            if (r6 == 0) goto L6e
            com.checkout.components.interfaces.error.CheckoutError$Integration r0 = com.checkout.components.interfaces.error.a.d(r0)
            r6.invoke(r0)
        L6e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L70:
            if (r6 != r1) goto L73
            return r1
        L73:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.b.tokenize(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.checkout.components.interfaces.api.PaymentMethodComponent
    public final void update(UpdateDetails updateDetails) {
        Intrinsics.d(updateDetails, "updateDetails");
    }
}
