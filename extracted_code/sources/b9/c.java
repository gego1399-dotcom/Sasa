package B9;

import P.Y;
import aa.C1135a;
import aa.C1136b;
import aa.C1138d;
import ca.C1599a;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.ui.utils.extensions.Utils;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import com.talabat.R;
import d1.M;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: A, reason: collision with root package name */
    public final Lazy f1683A;

    /* renamed from: B, reason: collision with root package name */
    public final Lazy f1684B;

    /* renamed from: C, reason: collision with root package name */
    public final Lazy f1685C;

    /* renamed from: D, reason: collision with root package name */
    public final Lazy f1686D;

    /* renamed from: E, reason: collision with root package name */
    public final Lazy f1687E;

    /* renamed from: F, reason: collision with root package name */
    public final Lazy f1688F;

    /* renamed from: G, reason: collision with root package name */
    public final Lazy f1689G;

    /* renamed from: H, reason: collision with root package name */
    public final Lazy f1690H;

    /* renamed from: I, reason: collision with root package name */
    public final Lazy f1691I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f1692J;

    /* renamed from: K, reason: collision with root package name */
    public final Lazy f1693K;

    /* renamed from: L, reason: collision with root package name */
    public final Lazy f1694L;

    /* renamed from: M, reason: collision with root package name */
    public final Lazy f1695M;

    /* renamed from: a, reason: collision with root package name */
    public final O8.a f1696a;

    /* renamed from: b, reason: collision with root package name */
    public final L8.a f1697b;

    /* renamed from: c, reason: collision with root package name */
    public final L8.a f1698c;

    /* renamed from: d, reason: collision with root package name */
    public final L8.a f1699d;

    /* renamed from: e, reason: collision with root package name */
    public final V9.h f1700e;

    /* renamed from: f, reason: collision with root package name */
    public final DesignTokens f1701f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1702g;

    /* renamed from: h, reason: collision with root package name */
    public final Lazy f1703h;

    /* renamed from: i, reason: collision with root package name */
    public final Lazy f1704i;

    /* renamed from: j, reason: collision with root package name */
    public final Lazy f1705j;

    /* renamed from: k, reason: collision with root package name */
    public final Lazy f1706k;

    /* renamed from: l, reason: collision with root package name */
    public final Lazy f1707l;
    public final Lazy m;
    public final Lazy n;

    /* renamed from: o, reason: collision with root package name */
    public final Lazy f1708o;

    /* renamed from: p, reason: collision with root package name */
    public final Lazy f1709p;

    /* renamed from: q, reason: collision with root package name */
    public final Lazy f1710q;

    /* renamed from: r, reason: collision with root package name */
    public final Lazy f1711r;

    /* renamed from: s, reason: collision with root package name */
    public final Lazy f1712s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f1713t;
    public final Lazy u;

    /* renamed from: v, reason: collision with root package name */
    public final Lazy f1714v;

    /* renamed from: w, reason: collision with root package name */
    public final Lazy f1715w;

    /* renamed from: x, reason: collision with root package name */
    public final Lazy f1716x;

    /* renamed from: y, reason: collision with root package name */
    public final Lazy f1717y;

    /* renamed from: z, reason: collision with root package name */
    public final Lazy f1718z;

    public c(O8.a aVar, L8.a aVar2, L8.a aVar3, L8.a aVar4, V9.h hVar, DesignTokens designTokens, boolean z5) {
        this.f1696a = aVar;
        this.f1697b = aVar2;
        this.f1698c = aVar3;
        this.f1699d = aVar4;
        this.f1700e = hVar;
        this.f1701f = designTokens;
        this.f1702g = z5;
        final int i10 = 0;
        this.f1703h = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                c cVar = this.f1680b;
                switch (i11) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i11 = 2;
        this.f1704i = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i11;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i12 = 14;
        this.f1705j = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i12;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i13 = 17;
        this.f1706k = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i13;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i14 = 18;
        this.f1707l = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i14;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i15 = 19;
        this.m = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i15;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i16 = 20;
        this.n = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i16;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i17 = 21;
        this.f1708o = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i17;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i18 = 23;
        this.f1709p = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i18;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i19 = 24;
        this.f1710q = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i19;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i20 = 11;
        this.f1711r = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i20;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i21 = 22;
        this.f1712s = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i21;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i22 = 25;
        this.f1713t = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i22;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i23 = 26;
        this.u = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i23;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i24 = 27;
        this.f1714v = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i24;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i25 = 28;
        this.f1715w = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i25;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i26 = 29;
        this.f1716x = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i26;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i27 = 0;
        this.f1717y = LazyKt.lazy(new Function0(this) { // from class: B9.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1682b;

            {
                this.f1682b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i28 = i27;
                c cVar = this.f1682b;
                switch (i28) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        long actionColor = utils.actionColor(designTokens2);
                        long disabledColor = utils.disabledColor(designTokens2);
                        long successColor = utils.successColor(designTokens2);
                        long inverseColor = utils.inverseColor(designTokens2);
                        long inverseColor2 = utils.inverseColor(designTokens2);
                        W9.n nVar = W9.n.f17841a;
                        return new Z9.a(actionColor, disabledColor, successColor, inverseColor, inverseColor2, utils.borderButtonRadius(designTokens2), C1599a.h(cVar.f1696a.a(R.string.cko_pay_button), utils.inverseColor(designTokens2), utils.buttonFont(designTokens2), null, null, null, 242), 256);
                    default:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_overflow), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                }
            }
        });
        final int i28 = 1;
        this.f1718z = LazyKt.lazy(new Function0(this) { // from class: B9.b

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1682b;

            {
                this.f1682b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i282 = i28;
                c cVar = this.f1682b;
                switch (i282) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        long actionColor = utils.actionColor(designTokens2);
                        long disabledColor = utils.disabledColor(designTokens2);
                        long successColor = utils.successColor(designTokens2);
                        long inverseColor = utils.inverseColor(designTokens2);
                        long inverseColor2 = utils.inverseColor(designTokens2);
                        W9.n nVar = W9.n.f17841a;
                        return new Z9.a(actionColor, disabledColor, successColor, inverseColor, inverseColor2, utils.borderButtonRadius(designTokens2), C1599a.h(cVar.f1696a.a(R.string.cko_pay_button), utils.inverseColor(designTokens2), utils.buttonFont(designTokens2), null, null, null, 242), 256);
                    default:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_overflow), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                }
            }
        });
        this.f1683A = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i28;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i29 = 3;
        this.f1684B = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i29;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i30 = 4;
        this.f1685C = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i30;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i31 = 5;
        this.f1686D = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i31;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i32 = 6;
        this.f1687E = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i32;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i33 = 7;
        this.f1688F = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i33;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i34 = 8;
        this.f1689G = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i34;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i35 = 9;
        this.f1690H = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i35;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i36 = 10;
        this.f1691I = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i36;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i37 = 12;
        this.f1692J = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i37;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i38 = 13;
        this.f1693K = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i38;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i39 = 15;
        this.f1694L = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i39;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
        final int i40 = 16;
        this.f1695M = LazyKt.lazy(new Function0(this) { // from class: B9.a

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c f1680b;

            {
                this.f1680b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i112 = i40;
                c cVar = this.f1680b;
                switch (i112) {
                    case 0:
                        Utils utils = Utils.INSTANCE;
                        DesignTokens designTokens2 = cVar.f1701f;
                        return C1599a.h(null, utils.primaryColor(designTokens2), utils.inputFont(designTokens2), null, null, null, 243);
                    case 1:
                        String a2 = cVar.f1696a.a(R.string.cko_tag_expired);
                        Utils utils2 = Utils.INSTANCE;
                        DesignTokens designTokens3 = cVar.f1701f;
                        return C1599a.h(a2, utils2.inverseColor(designTokens3), utils2.subheadingFont(designTokens3), null, null, null, 242);
                    case 2:
                        Utils utils3 = Utils.INSTANCE;
                        DesignTokens designTokens4 = cVar.f1701f;
                        return C1599a.h(null, utils3.secondaryColor(designTokens4), utils3.labelFont(designTokens4), null, null, null, 243);
                    case 3:
                        String a10 = cVar.f1696a.a(R.string.cko_tag_default);
                        Utils utils4 = Utils.INSTANCE;
                        DesignTokens designTokens5 = cVar.f1701f;
                        return C1599a.h(a10, utils4.primaryColor(designTokens5), utils4.subheadingFont(designTokens5), null, null, null, 242);
                    case 4:
                        Utils utils5 = Utils.INSTANCE;
                        DesignTokens designTokens6 = cVar.f1701f;
                        return C1599a.h(null, utils5.primaryColor(designTokens6), utils5.subheadingFont(designTokens6), null, null, null, 243);
                    case 5:
                        Utils utils6 = Utils.INSTANCE;
                        DesignTokens designTokens7 = cVar.f1701f;
                        return C1599a.h(null, utils6.actionColor(designTokens7), utils6.subheadingFont(designTokens7), null, null, null, 243);
                    case 6:
                        Utils utils7 = Utils.INSTANCE;
                        DesignTokens designTokens8 = cVar.f1701f;
                        return C1599a.h(null, utils7.secondaryColor(designTokens8), utils7.footnoteFont(designTokens8), null, null, null, 243);
                    case 7:
                        Utils utils8 = Utils.INSTANCE;
                        DesignTokens designTokens9 = cVar.f1701f;
                        return C1599a.h(null, utils8.errorColor(designTokens9), utils8.footnoteFont(designTokens9), null, null, null, 243);
                    case 8:
                        return new Z9.c(Integer.valueOf(R.drawable.cko_ic_info), Long.valueOf(Utils.INSTANCE.secondaryColor(cVar.f1701f)), null, null, null, 252);
                    case 9:
                        String a11 = cVar.f1696a.a(R.string.cko_remember_me_use_saved_details);
                        Utils utils9 = Utils.INSTANCE;
                        DesignTokens designTokens10 = cVar.f1701f;
                        return C1599a.h(a11, utils9.primaryColor(designTokens10), utils9.headingFont(designTokens10), null, null, null, 242);
                    case 10:
                        Utils utils10 = Utils.INSTANCE;
                        DesignTokens designTokens11 = cVar.f1701f;
                        return C1599a.h(null, utils10.secondaryColor(designTokens11), utils10.subheadingFont(designTokens11), null, null, null, 243);
                    case 11:
                        L8.a aVar5 = cVar.f1697b;
                        Lazy lazy = cVar.n;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy.getValue()), (C1135a) aVar5.a((Z9.d) lazy.getValue()));
                    case 12:
                        Utils utils11 = Utils.INSTANCE;
                        DesignTokens designTokens12 = cVar.f1701f;
                        return C1599a.h(null, utils11.inverseColor(designTokens12), utils11.buttonFont(designTokens12), null, null, null, 243);
                    case 13:
                        Utils utils12 = Utils.INSTANCE;
                        DesignTokens designTokens13 = cVar.f1701f;
                        return C1599a.h(null, utils12.actionColor(designTokens13), utils12.labelFont(designTokens13), null, null, null, 243);
                    case 14:
                        Utils utils13 = Utils.INSTANCE;
                        DesignTokens designTokens14 = cVar.f1701f;
                        return C1599a.h(null, utils13.errorColor(designTokens14), utils13.labelFont(designTokens14), null, null, null, 243);
                    case 15:
                        Utils utils14 = Utils.INSTANCE;
                        DesignTokens designTokens15 = cVar.f1701f;
                        return C1599a.h(null, utils14.primaryColor(designTokens15), utils14.headingFont(designTokens15), null, null, null, 243);
                    case 16:
                        String a12 = cVar.f1696a.a(R.string.cko_remember_me_modal_close_cta);
                        Utils utils15 = Utils.INSTANCE;
                        DesignTokens designTokens16 = cVar.f1701f;
                        return C1599a.h(a12, utils15.inverseColor(designTokens16), utils15.labelFont(designTokens16), null, null, null, 242);
                    case 17:
                        Utils utils16 = Utils.INSTANCE;
                        DesignTokens designTokens17 = cVar.f1701f;
                        long secondaryColor = utils16.secondaryColor(designTokens17);
                        Font labelFont = utils16.labelFont(designTokens17);
                        W9.o oVar = W9.o.f17844a;
                        return C1599a.h(null, secondaryColor, labelFont, null, null, null, 115);
                    case 18:
                        return C1599a.a(cVar.f1696a.a(cVar.f1702g ? R.string.cko_card_store_for_remember_me_cta_discreet : R.string.cko_card_store_for_remember_me_cta), cVar.f1701f);
                    case 19:
                        return C1599a.a(cVar.f1696a.a(R.string.cko_remember_me_set_default), cVar.f1701f);
                    case 20:
                        return C1599a.f23651a.b(cVar.f1696a.a(R.string.cko_form_phone_number), cVar.f1701f, new W9.h(0, 4, 0, 11, 0), Y.a(Y.f11744d, 4, 7, 115), C1599a.e());
                    case 21:
                        return C1599a.c(C1599a.f23651a, cVar.f1696a.a(R.string.cko_form_email), cVar.f1701f, null, Y.a(Y.f11744d, 6, 7, 115), C1599a.e(), 4);
                    case 22:
                        L8.a aVar6 = cVar.f1697b;
                        Lazy lazy2 = cVar.f1708o;
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy2.getValue()), (C1135a) aVar6.a((Z9.d) lazy2.getValue()));
                    case 23:
                        return C1599a.f23651a.d(new W9.h(0, 0, 0, 15, 0), cVar.f1696a.a(R.string.cko_address_country_select), cVar.f1701f);
                    case BuildConfig.MIN_SDK_VERSION /* 24 */:
                        L8.a aVar7 = cVar.f1699d;
                        Lazy lazy3 = cVar.f1707l;
                        return new W9.p((C1138d) aVar7.a((Z9.g) lazy3.getValue()), V9.h.b((Z9.g) lazy3.getValue()));
                    case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                        Z9.g a13 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_email), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a13), V9.h.b(a13));
                    case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                        Z9.g a14 = Z9.g.a((Z9.g) cVar.f1704i.getValue(), cVar.f1696a.a(R.string.cko_form_phone_number), null, 14);
                        return new W9.p((C1138d) cVar.f1699d.a(a14), V9.h.b(a14));
                    case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                        L8.a aVar8 = cVar.f1699d;
                        Lazy lazy4 = cVar.f1706k;
                        return new W9.p((C1138d) aVar8.a((Z9.g) lazy4.getValue()), V9.h.b((Z9.g) lazy4.getValue()));
                    case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                        L8.a aVar9 = cVar.f1697b;
                        Lazy lazy5 = cVar.f1709p;
                        C1135a c1135a = (C1135a) aVar9.a((Z9.d) lazy5.getValue());
                        return new W9.e((Y9.a) cVar.f1698c.a((Z9.d) lazy5.getValue()), C1135a.a(c1135a, C1136b.a(c1135a.f19861a, null, null, null, null, 29183)));
                    default:
                        String a15 = cVar.f1696a.a(R.string.cko_remember_me_logout);
                        Utils utils17 = Utils.INSTANCE;
                        DesignTokens designTokens18 = cVar.f1701f;
                        long primaryColor = utils17.primaryColor(designTokens18);
                        Font labelFont2 = utils17.labelFont(designTokens18);
                        W9.o oVar2 = W9.o.f17844a;
                        return C1599a.h(a15, primaryColor, labelFont2, null, null, null, 114);
                }
            }
        });
    }

    public final W9.p a(String str) {
        Z9.g a2 = Z9.g.a((Z9.g) this.f1693K.getValue(), str, null, 14);
        return new W9.p((C1138d) this.f1699d.a(a2), V9.h.b(a2));
    }

    public final W9.p b(String str) {
        Lazy lazy = this.f1714v;
        W9.p pVar = (W9.p) lazy.getValue();
        Y9.d a2 = Y9.d.a(((W9.p) lazy.getValue()).f17849b, androidx.compose.runtime.d.j(str));
        C1138d c1138d = ((W9.p) lazy.getValue()).f17848a;
        M m = ((W9.p) lazy.getValue()).f17848a.f19889f;
        C1138d a10 = C1138d.a(c1138d, null, M.a(m == null ? new M(0L, 0L, null, null, null, 0L, 0, 0L, 0, 16777215) : m, 0L, 0L, null, null, 0L, 3, 0L, null, null, 16740351), 95);
        pVar.getClass();
        return new W9.p(a10, a2);
    }

    public final W9.p c(String str) {
        Z9.g a2 = Z9.g.a((Z9.g) this.f1692J.getValue(), str, null, 14);
        return new W9.p((C1138d) this.f1699d.a(a2), V9.h.b(a2));
    }

    public final W9.p d() {
        Lazy lazy = this.f1685C;
        return new W9.p((C1138d) this.f1699d.a((Z9.g) lazy.getValue()), V9.h.b((Z9.g) lazy.getValue()));
    }

    public final W9.p e() {
        Lazy lazy = this.f1687E;
        Z9.g a2 = Z9.g.a((Z9.g) lazy.getValue(), this.f1696a.a(R.string.cko_remember_me_modal_cta), Z9.h.a(((Z9.g) lazy.getValue()).f19220c, W9.o.f17846c), 10);
        C1138d c1138d = (C1138d) this.f1699d.a(a2);
        M m = c1138d.f19889f;
        return new W9.p(C1138d.a(c1138d, null, M.a(m == null ? new M(0L, 0L, null, null, null, 0L, 0, 0L, 0, 16777215) : m, 0L, 0L, null, null, 0L, 0, 0L, null, null, 16773119), 95), V9.h.b(a2));
    }

    public final W9.p f(String str) {
        Z9.g a2 = Z9.g.a((Z9.g) this.f1691I.getValue(), str, null, 14);
        return new W9.p((C1138d) this.f1699d.a(a2), V9.h.b(a2));
    }

    public final W9.p g() {
        Lazy lazy = this.f1690H;
        return new W9.p((C1138d) this.f1699d.a((Z9.g) lazy.getValue()), V9.h.b((Z9.g) lazy.getValue()));
    }
}
