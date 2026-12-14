package B9;

import A.B;
import B.C0157q0;
import B5.T;
import Mk.C;
import ak.InterfaceC1191j;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.util.Base64;
import b9.C1485E;
import b9.C1488a;
import b9.C1489b;
import b9.C1490c;
import b9.C1491d;
import b9.C1492e;
import b9.C1493f;
import b9.C1494g;
import b9.C1495h;
import b9.C1496i;
import b9.C1497j;
import b9.C1498k;
import b9.C1499l;
import b9.C1500m;
import b9.C1501n;
import b9.C1502o;
import b9.C1503p;
import b9.C1504q;
import b9.C1505r;
import b9.C1506s;
import b9.C1507t;
import b9.EnumC1486F;
import b9.EnumC1487G;
import b9.u;
import b9.v;
import b9.w;
import b9.x;
import b9.y;
import com.checkout.components.interfaces.Environment;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.checkout.components.interfaces.localisation.Locale;
import com.checkout.components.interfaces.uicustomisation.BorderRadius;
import com.checkout.components.interfaces.uicustomisation.designtoken.ColorTokens;
import com.checkout.components.interfaces.uicustomisation.designtoken.DefaultFonts;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontName;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.recaptcha.internal.C2378a4;
import com.google.android.recaptcha.internal.C2386b3;
import com.google.android.recaptcha.internal.C2387b4;
import com.google.android.recaptcha.internal.C2446i0;
import com.google.android.recaptcha.internal.C2449i3;
import com.google.android.recaptcha.internal.C2477l4;
import com.google.android.recaptcha.internal.C2538s3;
import com.google.android.recaptcha.internal.C2574w3;
import com.google.android.recaptcha.internal.D2;
import com.google.android.recaptcha.internal.D3;
import com.google.android.recaptcha.internal.E3;
import com.google.android.recaptcha.internal.H3;
import com.google.android.recaptcha.internal.InterfaceC2405d4;
import com.google.android.recaptcha.internal.L6;
import com.google.android.recaptcha.internal.O2;
import com.google.android.recaptcha.internal.P;
import com.google.android.recaptcha.internal.P2;
import com.google.android.recaptcha.internal.Q2;
import com.google.android.recaptcha.internal.R2;
import com.google.android.recaptcha.internal.S2;
import com.google.android.recaptcha.internal.h8;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import ib.C3736o;
import ib.C3737p;
import ib.C3741t;
import ib.C3744w;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import o2.C4479d;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import v7.C5028a;
import vi.C5066c;
import wk.AbstractC5122a;
import wk.C5127f;
import wk.InterfaceC5126e;
import xj.C5218b;

/* loaded from: classes3.dex */
public final class g implements InterfaceC4723b {

    /* renamed from: k, reason: collision with root package name */
    public static String f1726k = "";

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1727a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1728b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1729c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1730d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1731e;

    /* renamed from: f, reason: collision with root package name */
    public Object f1732f;

    /* renamed from: g, reason: collision with root package name */
    public Object f1733g;

    /* renamed from: h, reason: collision with root package name */
    public Object f1734h;

    /* renamed from: i, reason: collision with root package name */
    public Object f1735i;

    /* renamed from: j, reason: collision with root package name */
    public Object f1736j;

    public g(Application application, C2574w3 c2574w3, E3 e32, Zc.l lVar, C2446i0 c2446i0, com.google.android.gms.auth.api.signin.internal.i iVar, Qf.c cVar, C5066c c5066c, V2.r rVar) {
        this.f1727a = 4;
        this.f1728b = application;
        this.f1735i = c2574w3;
        this.f1736j = e32;
        this.f1729c = lVar;
        this.f1730d = c2446i0;
        this.f1731e = iVar;
        this.f1734h = cVar;
        this.f1732f = c5066c;
        this.f1733g = rVar;
    }

    public static void f(Intent intent) {
        if (intent == null || !intent.getAction().equalsIgnoreCase("benefitinapp.foo.mobi.benefitinappsdk.transactionstatus")) {
            return;
        }
        intent.getStringExtra("amount");
        intent.getStringExtra("merchant");
        intent.getStringExtra("referenceNumber");
        intent.getStringExtra("merchantId");
        intent.getStringExtra("terminalId");
        intent.getStringExtra("currency");
        String stringExtra = intent.getStringExtra("appId");
        intent.getStringExtra("cardNumber");
        intent.getStringExtra("message");
        boolean booleanExtra = intent.getBooleanExtra("isSuccess", false);
        if (stringExtra.equals(f1726k)) {
            if (booleanExtra) {
                Og.a aVar = (Og.a) Dl.c.m.f3594l;
                Og.c cVar = aVar.f11425a;
                cVar.f11444f.add(Og.d.f11447c);
                aVar.f11426b.success(cVar.a());
                return;
            }
            Og.a aVar2 = (Og.a) Dl.c.m.f3594l;
            Og.c cVar2 = aVar2.f11425a;
            cVar2.f11444f.add(Og.d.f11448d);
            aVar2.f11426b.error("benefitPayException", "Failed to complete payment", cVar2.a());
        }
    }

    public C3741t a() {
        String str = ((Long) this.f1728b) == null ? " eventTimeMs" : "";
        if (((Long) this.f1731e) == null) {
            str = str.concat(" eventUptimeMs");
        }
        if (((Long) this.f1734h) == null) {
            str = j0.f.h(str, " timezoneOffsetSeconds");
        }
        if (str.isEmpty()) {
            return new C3741t(((Long) this.f1728b).longValue(), (Integer) this.f1729c, (C3736o) this.f1730d, ((Long) this.f1731e).longValue(), (byte[]) this.f1732f, (String) this.f1733g, ((Long) this.f1734h).longValue(), (C3744w) this.f1735i, (C3737p) this.f1736j);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public g b(InterfaceC1191j interfaceC1191j, List typeParameterProtos, InterfaceC5126e nameResolver, I3.k typeTable, C5127f versionRequirementTable, AbstractC5122a metadataVersion) {
        Intrinsics.d(typeParameterProtos, "typeParameterProtos");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(typeTable, "typeTable");
        Intrinsics.d(versionRequirementTable, "versionRequirementTable");
        Intrinsics.d(metadataVersion, "metadataVersion");
        Mk.i iVar = (Mk.i) this.f1728b;
        int i10 = metadataVersion.f57085b;
        return new g(iVar, nameResolver, interfaceC1191j, typeTable, ((i10 != 1 || metadataVersion.f57086c < 4) && i10 <= 1) ? (C5127f) this.f1732f : versionRequirementTable, metadataVersion, (Ok.k) this.f1734h, (C) this.f1735i, typeParameterProtos);
    }

    public InterfaceC5126e d() {
        return (InterfaceC5126e) this.f1729c;
    }

    public I3.k e() {
        return (I3.k) this.f1731e;
    }

    public void g(String str) {
        String str2;
        String str3;
        Activity activity = (Activity) this.f1728b;
        String str4 = (String) this.f1734h;
        String str5 = (String) this.f1731e;
        Intent intent = new Intent();
        Iterator it = ((LinkedHashMap) this.f1736j).entrySet().iterator();
        while (true) {
            str2 = "";
            if (!it.hasNext()) {
                str3 = "";
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (str.equals(entry.getValue())) {
                str3 = (String) entry.getKey();
                break;
            }
        }
        intent.setClassName(str3, "mobi.foo.walletbase.base.BenefitInAppHandlingActivity");
        intent.setAction("mobi.foo.benefitpay.pay");
        intent.setFlags(32);
        intent.putExtra("isFromInApp", true);
        intent.putExtra("appId", f1726k);
        intent.putExtra("merchantId", str5);
        intent.putExtra("qrString", (String) this.f1730d);
        intent.putExtra("amount", str4);
        String str6 = (String) this.f1735i;
        Dl.e eVar = Dl.f.f3597a;
        String string = eVar.containsKey(str6) ? activity.getString(((Al.a) eVar.get(str6)).f953a) : null;
        StringBuilder sb2 = new StringBuilder("appId=\"");
        B.z(sb2, f1726k, "\",merchantId=\"", str5, "\",referenceNumber=\"");
        B.z(sb2, (String) this.f1733g, "\",transactionAmount=\"", str4, "\",transactionCurrency=\"");
        String q5 = B.q(sb2, string, "\"");
        Charset forName = Charset.forName("US-ASCII");
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(forName.encode((String) this.f1732f).array(), "HmacSHA256"));
            str2 = Base64.encodeToString(mac.doFinal(forName.encode(q5).array()), 2);
        } catch (InvalidKeyException e10) {
            e10.printStackTrace();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
        }
        intent.putExtra("hashedString", str2);
        intent.putExtra("type", "inapp");
        activity.startActivityForResult(intent, 238);
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        Map map;
        y c1489b;
        EnumC1486F enumC1486F;
        EnumC1487G enumC1487G;
        switch (this.f1727a) {
            case 0:
                Map map2 = (Map) ((C4724c) this.f1728b).f54621a;
                Locale locale = (Locale) ((C4724c) this.f1729c).f54621a;
                P9.j jVar = (P9.j) ((P9.k) this.f1734h).get();
                Environment environment = (Environment) ((C4724c) this.f1730d).f54621a;
                DesignTokens designTokens = (DesignTokens) ((C4724c) this.f1731e).f54621a;
                String publicKey = (String) ((C4724c) this.f1732f).f54621a;
                PrimitiveStateFlowRepository jwtTokenRepository = (PrimitiveStateFlowRepository) ((InterfaceC4725d) this.f1735i).get();
                Y8.b rememberMeLogger = (Y8.b) ((InterfaceC4725d) this.f1736j).get();
                F9.c cVar = (F9.c) ((C4724c) this.f1733g).f54621a;
                Intrinsics.d(locale, "locale");
                Intrinsics.d(environment, "environment");
                Intrinsics.d(publicKey, "publicKey");
                Intrinsics.d(jwtTokenRepository, "jwtTokenRepository");
                Intrinsics.d(rememberMeLogger, "rememberMeLogger");
                jVar.f12414c = new T(16);
                c9.c cVar2 = null;
                if (map2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : map2.entrySet()) {
                        ComponentTranslationKey componentTranslationKey = (ComponentTranslationKey) entry.getKey();
                        Intrinsics.d(componentTranslationKey, "<this>");
                        switch (P9.h.f12407a[componentTranslationKey.ordinal()]) {
                            case 1:
                                enumC1487G = EnumC1487G.f22908a;
                                break;
                            case 2:
                                enumC1487G = EnumC1487G.f22911d;
                                break;
                            case 3:
                                enumC1487G = EnumC1487G.f22912e;
                                break;
                            case 4:
                                enumC1487G = EnumC1487G.f22913f;
                                break;
                            case 5:
                                enumC1487G = EnumC1487G.f22914g;
                                break;
                            case 6:
                                enumC1487G = EnumC1487G.f22915h;
                                break;
                            case 7:
                                enumC1487G = EnumC1487G.f22916i;
                                break;
                            case 8:
                                enumC1487G = EnumC1487G.f22917j;
                                break;
                            case 9:
                                enumC1487G = EnumC1487G.f22918k;
                                break;
                            case 10:
                                enumC1487G = EnumC1487G.f22919l;
                                break;
                            case 11:
                                enumC1487G = EnumC1487G.m;
                                break;
                            case 12:
                                enumC1487G = EnumC1487G.n;
                                break;
                            case 13:
                                enumC1487G = EnumC1487G.f22920o;
                                break;
                            case 14:
                                enumC1487G = EnumC1487G.f22921p;
                                break;
                            case 15:
                                enumC1487G = EnumC1487G.f22922q;
                                break;
                            case 16:
                                enumC1487G = EnumC1487G.f22923r;
                                break;
                            case 17:
                                enumC1487G = EnumC1487G.f22924s;
                                break;
                            case 18:
                                enumC1487G = EnumC1487G.f22925t;
                                break;
                            case 19:
                                enumC1487G = EnumC1487G.u;
                                break;
                            case 20:
                                enumC1487G = EnumC1487G.f22926v;
                                break;
                            case 21:
                                enumC1487G = EnumC1487G.f22927w;
                                break;
                            case 22:
                                enumC1487G = EnumC1487G.f22928x;
                                break;
                            case 23:
                                enumC1487G = EnumC1487G.f22929y;
                                break;
                            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                                enumC1487G = EnumC1487G.f22930z;
                                break;
                            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                                enumC1487G = EnumC1487G.f22903A;
                                break;
                            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                                enumC1487G = EnumC1487G.f22904B;
                                break;
                            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                                enumC1487G = EnumC1487G.f22905C;
                                break;
                            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                                enumC1487G = EnumC1487G.f22906D;
                                break;
                            default:
                                enumC1487G = null;
                                break;
                        }
                        Pair pair = enumC1487G != null ? new Pair(enumC1487G, entry.getValue()) : null;
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    map = kotlin.collections.y.x(arrayList);
                } else {
                    map = null;
                }
                if (Intrinsics.areEqual(locale, Locale.Ar.INSTANCE)) {
                    c1489b = C1488a.f22931c;
                } else if (Intrinsics.areEqual(locale, Locale.Zh.INSTANCE)) {
                    c1489b = v.f22952c;
                } else if (Intrinsics.areEqual(locale, Locale.ZhHk.INSTANCE)) {
                    c1489b = w.f22953c;
                } else if (Intrinsics.areEqual(locale, Locale.ZhTw.INSTANCE)) {
                    c1489b = x.f22954c;
                } else if (Intrinsics.areEqual(locale, Locale.Da.INSTANCE)) {
                    c1489b = C1490c.f22933c;
                } else if (Intrinsics.areEqual(locale, Locale.Nl.INSTANCE)) {
                    c1489b = C1504q.f22947c;
                } else if (Intrinsics.areEqual(locale, Locale.En.INSTANCE)) {
                    c1489b = C1493f.f22936c;
                } else if (Intrinsics.areEqual(locale, Locale.Fil.INSTANCE)) {
                    c1489b = C1496i.f22939c;
                } else if (Intrinsics.areEqual(locale, Locale.Fi.INSTANCE)) {
                    c1489b = C1495h.f22938c;
                } else if (Intrinsics.areEqual(locale, Locale.Fr.INSTANCE)) {
                    c1489b = C1497j.f22940c;
                } else if (Intrinsics.areEqual(locale, Locale.De.INSTANCE)) {
                    c1489b = C1491d.f22934c;
                } else if (Intrinsics.areEqual(locale, Locale.El.INSTANCE)) {
                    c1489b = C1492e.f22935c;
                } else if (Intrinsics.areEqual(locale, Locale.Hi.INSTANCE)) {
                    c1489b = C1498k.f22941c;
                } else if (Intrinsics.areEqual(locale, Locale.Id.INSTANCE)) {
                    c1489b = C1499l.f22942c;
                } else if (Intrinsics.areEqual(locale, Locale.It.INSTANCE)) {
                    c1489b = C1500m.f22943c;
                } else if (Intrinsics.areEqual(locale, Locale.Ja.INSTANCE)) {
                    c1489b = C1501n.f22944c;
                } else if (Intrinsics.areEqual(locale, Locale.Ms.INSTANCE)) {
                    c1489b = C1502o.f22945c;
                } else if (Intrinsics.areEqual(locale, Locale.Nb.INSTANCE)) {
                    c1489b = C1503p.f22946c;
                } else if (Intrinsics.areEqual(locale, Locale.Pt.INSTANCE)) {
                    c1489b = C1505r.f22948c;
                } else if (Intrinsics.areEqual(locale, Locale.Es.INSTANCE)) {
                    c1489b = C1494g.f22937c;
                } else if (Intrinsics.areEqual(locale, Locale.Sv.INSTANCE)) {
                    c1489b = C1506s.f22949c;
                } else if (Intrinsics.areEqual(locale, Locale.Th.INSTANCE)) {
                    c1489b = C1507t.f22950c;
                } else if (Intrinsics.areEqual(locale, Locale.Vi.INSTANCE)) {
                    c1489b = u.f22951c;
                } else {
                    if (!(locale instanceof Locale.Customised)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c1489b = new C1489b(((Locale.Customised) locale).getLocale());
                }
                y yVar = c1489b;
                if (designTokens != null) {
                    BorderRadius borderButtonRadius = designTokens.getBorderButtonRadius();
                    c9.a aVar = new c9.a(borderButtonRadius.getBottomStart(), borderButtonRadius.getBottomEnd(), borderButtonRadius.getTopStart(), borderButtonRadius.getTopEnd());
                    BorderRadius borderFormRadius = designTokens.getBorderFormRadius();
                    c9.a aVar2 = new c9.a(borderFormRadius.getBottomStart(), borderFormRadius.getBottomEnd(), borderFormRadius.getTopStart(), borderFormRadius.getTopEnd());
                    ColorTokens colorTokens = designTokens.getColorTokens();
                    c9.b bVar = new c9.b(colorTokens.getColorDisabled(), colorTokens.getColorError(), colorTokens.getColorInverse(), colorTokens.getColorAction(), colorTokens.getColorSuccess(), colorTokens.getColorPrimary(), colorTokens.getColorSecondary(), colorTokens.getColorFormBorder(), colorTokens.getColorBorder(), colorTokens.getColorOutline(), colorTokens.getColorFormBackground(), colorTokens.getColorBackground(), colorTokens.getColorScrolledContainer());
                    Map<FontName, Font> fonts = designTokens.getFonts();
                    Font font = fonts.get(FontName.Heading);
                    if (font == null) {
                        font = DefaultFonts.INSTANCE.getHEADING();
                    }
                    c9.d C9 = AbstractC2083t.C(font);
                    Font font2 = fonts.get(FontName.Subheading);
                    if (font2 == null) {
                        font2 = DefaultFonts.INSTANCE.getSUBHEADING();
                    }
                    c9.d C10 = AbstractC2083t.C(font2);
                    Font font3 = fonts.get(FontName.Footnote);
                    if (font3 == null) {
                        font3 = DefaultFonts.INSTANCE.getFOOTNOTE();
                    }
                    c9.d C11 = AbstractC2083t.C(font3);
                    Font font4 = fonts.get(FontName.Button);
                    if (font4 == null) {
                        font4 = DefaultFonts.INSTANCE.getBUTTON();
                    }
                    c9.d C12 = AbstractC2083t.C(font4);
                    Font font5 = fonts.get(FontName.Input);
                    if (font5 == null) {
                        font5 = DefaultFonts.INSTANCE.getINPUT();
                    }
                    c9.d C13 = AbstractC2083t.C(font5);
                    Font font6 = fonts.get(FontName.Label);
                    if (font6 == null) {
                        font6 = DefaultFonts.INSTANCE.getLABEL();
                    }
                    cVar2 = new c9.c(bVar, new c9.m(C9, C10, C11, C12, C13, AbstractC2083t.C(font6)), aVar2, aVar);
                }
                c9.c cVar3 = cVar2;
                int i10 = f.f1725a[environment.ordinal()];
                if (i10 == 1) {
                    enumC1486F = EnumC1486F.f22900a;
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    enumC1486F = EnumC1486F.f22901b;
                }
                return new CheckoutKMPRememberMe(new C1485E(enumC1486F, new C0157q0(21), publicKey, new e(0, jwtTokenRepository), cVar3, yVar, map, rememberMeLogger, cVar != null ? cVar.f5011h : false));
            default:
                K8.a logDetails = (K8.a) ((C4724c) this.f1728b).f54621a;
                C5028a apiClientImpl = (C5028a) ((InterfaceC4725d) this.f1735i).get();
                C5028a cagApiClient = (C5028a) ((InterfaceC4725d) this.f1736j).get();
                K8.c logger = (K8.c) ((C4724c) this.f1729c).f54621a;
                Function2 onResult = (Function2) ((C4724c) this.f1730d).f54621a;
                Function1 function1 = (Function1) ((C4724c) this.f1731e).f54621a;
                Function2 function2 = (Function2) ((C4724c) this.f1732f).f54621a;
                L8.a aVar3 = (L8.a) ((C4479d) this.f1733g).get();
                O7.g paymentStateManager = (O7.g) ((InterfaceC4725d) this.f1734h).get();
                Intrinsics.d(logDetails, "logDetails");
                Intrinsics.d(apiClientImpl, "apiClientImpl");
                Intrinsics.d(cagApiClient, "cagApiClient");
                Intrinsics.d(logger, "logger");
                Intrinsics.d(onResult, "onResult");
                Intrinsics.d(paymentStateManager, "paymentStateManager");
                return new B7.a(apiClientImpl, cagApiClient, onResult, logger, logDetails, function1, function2, aVar3, paymentStateManager);
        }
    }

    public void h(C3736o c3736o) {
        this.f1730d = c3736o;
    }

    public void i(Integer num) {
        this.f1729c = num;
    }

    public void j(long j10) {
        this.f1728b = Long.valueOf(j10);
    }

    public void k(long j10) {
        this.f1731e = Long.valueOf(j10);
    }

    public void l(C3737p c3737p) {
        this.f1736j = c3737p;
    }

    public void m(C3744w c3744w) {
        this.f1735i = c3744w;
    }

    public void n(byte[] bArr) {
        this.f1732f = bArr;
    }

    public void o(String str) {
        this.f1733g = str;
    }

    public void p(long j10) {
        this.f1734h = Long.valueOf(j10);
    }

    public C2446i0 q(boolean z5) {
        C5218b g8 = kotlin.collections.o.g();
        g8.add(r(z5));
        P p10 = new P(24);
        h8.a();
        C2446i0 c2446i0 = (C2446i0) this.f1730d;
        Qf.c cVar = (Qf.c) this.f1734h;
        g8.add(new C2538s3((Application) this.f1728b, (E3) this.f1736j, p10, (C2574w3) this.f1735i, c2446i0, cVar));
        V2.r rVar = (V2.r) this.f1733g;
        g8.add(new O2((Application) rVar.f16520b, (Qf.c) rVar.f16521c));
        return new C2446i0(new D2(kotlin.collections.o.a(g8)));
    }

    public O2 r(boolean z5) {
        Application application = (Application) this.f1728b;
        E3 e32 = (E3) this.f1736j;
        application.getContentResolver();
        Zc.l lVar = (Zc.l) this.f1729c;
        Qf.c cVar = (Qf.c) this.f1734h;
        C5218b g8 = kotlin.collections.o.g();
        g8.add(new R2(1));
        S2 s22 = new S2();
        s22.f31991a = true;
        g8.add(s22);
        g8.add(new P2(application.getContentResolver()));
        g8.add(new R2(0));
        g8.add(new Q2(application, cVar));
        if (z5) {
            g8.add(new C2386b3(cVar, new C2449i3(e32, lVar)));
        }
        return new O2(kotlin.collections.o.a(g8));
    }

    public InterfaceC2405d4 s(P p10) {
        H3 h32 = (H3) this.f1734h;
        D3 d32 = (D3) this.f1733g;
        L6 l62 = (L6) this.f1732f;
        com.google.android.gms.auth.api.signin.internal.i iVar = (com.google.android.gms.auth.api.signin.internal.i) this.f1731e;
        g gVar = (g) this.f1728b;
        E3 e32 = (E3) this.f1736j;
        return Intrinsics.areEqual(p10, P.f31901g) ? new C2387b4(new q(e32, gVar, iVar, l62, d32, h32)) : new C2378a4(e32, new q(e32, gVar, iVar, l62, d32, h32));
    }

    public g(Application application, E3 e32, g gVar, P p10, C2477l4 c2477l4, P p11, C2574w3 c2574w3, com.google.android.gms.auth.api.signin.internal.i iVar, L6 l62, D3 d32, H3 h32) {
        this.f1727a = 3;
        this.f1736j = e32;
        this.f1728b = gVar;
        this.f1729c = c2477l4;
        this.f1730d = p11;
        this.f1735i = c2574w3;
        this.f1731e = iVar;
        this.f1732f = l62;
        this.f1733g = d32;
        this.f1734h = h32;
    }

    public g(Tc.e eVar, C4724c c4724c, C4724c c4724c2, P9.k kVar, C4724c c4724c3, C4724c c4724c4, C4724c c4724c5, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, C4724c c4724c6) {
        this.f1727a = 0;
        this.f1728b = c4724c;
        this.f1729c = c4724c2;
        this.f1734h = kVar;
        this.f1730d = c4724c3;
        this.f1731e = c4724c4;
        this.f1732f = c4724c5;
        this.f1735i = interfaceC4725d;
        this.f1736j = interfaceC4725d2;
        this.f1733g = c4724c6;
    }

    public g(C4430a c4430a, C4724c c4724c, InterfaceC4725d interfaceC4725d, InterfaceC4725d interfaceC4725d2, C4724c c4724c2, C4724c c4724c3, C4724c c4724c4, C4724c c4724c5, C4479d c4479d, InterfaceC4725d interfaceC4725d3) {
        this.f1727a = 6;
        this.f1728b = c4724c;
        this.f1735i = interfaceC4725d;
        this.f1736j = interfaceC4725d2;
        this.f1729c = c4724c2;
        this.f1730d = c4724c3;
        this.f1731e = c4724c4;
        this.f1732f = c4724c5;
        this.f1733g = c4479d;
        this.f1734h = interfaceC4725d3;
    }

    public g() {
        this.f1727a = 5;
    }

    public g(Activity activity, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f1727a = 1;
        this.f1730d = "";
        this.f1731e = "";
        this.f1732f = "";
        this.f1733g = "";
        this.f1734h = "";
        this.f1735i = "";
        this.f1736j = new LinkedHashMap();
        this.f1728b = activity;
        f1726k = str;
        this.f1731e = str2;
        this.f1732f = str3;
        this.f1733g = str4;
        this.f1734h = str5;
        this.f1735i = str6;
    }

    public g(Mk.i iVar, InterfaceC5126e nameResolver, InterfaceC1191j containingDeclaration, I3.k typeTable, C5127f versionRequirementTable, AbstractC5122a metadataVersion, Ok.k kVar, C c2, List typeParameters) {
        String f6;
        this.f1727a = 2;
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(containingDeclaration, "containingDeclaration");
        Intrinsics.d(typeTable, "typeTable");
        Intrinsics.d(versionRequirementTable, "versionRequirementTable");
        Intrinsics.d(metadataVersion, "metadataVersion");
        Intrinsics.d(typeParameters, "typeParameters");
        this.f1728b = iVar;
        this.f1729c = nameResolver;
        this.f1730d = containingDeclaration;
        this.f1731e = typeTable;
        this.f1732f = versionRequirementTable;
        this.f1733g = metadataVersion;
        this.f1734h = kVar;
        this.f1735i = new C(this, c2, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (kVar == null || (f6 = kVar.f()) == null) ? "[container not found]" : f6);
        this.f1736j = new Mk.s(this);
    }
}
