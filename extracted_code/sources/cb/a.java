package cb;

import B.V0;
import Km.f;
import S0.C0871h0;
import V2.r;
import com.huawei.hms.flutter.map.constants.Param;
import de.C2959j;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public V0 f23652a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f23653b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f23654c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f23655d;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f23656e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f23657f;

    /* renamed from: g, reason: collision with root package name */
    public Boolean f23658g;

    /* renamed from: h, reason: collision with root package name */
    public Boolean f23659h;

    /* renamed from: i, reason: collision with root package name */
    public r f23660i;

    /* renamed from: j, reason: collision with root package name */
    public V0 f23661j;

    /* renamed from: k, reason: collision with root package name */
    public f f23662k;

    /* renamed from: l, reason: collision with root package name */
    public C0871h0 f23663l;

    public a a() {
        V0 v02 = this.f23652a;
        Boolean bool = this.f23653b;
        Integer num = this.f23654c;
        Boolean bool2 = this.f23655d;
        Boolean bool3 = this.f23656e;
        Boolean bool4 = this.f23657f;
        Boolean bool5 = this.f23658g;
        Boolean bool6 = this.f23659h;
        r rVar = this.f23660i;
        V0 v03 = this.f23661j;
        f fVar = this.f23662k;
        C0871h0 c0871h0 = this.f23663l;
        a aVar = new a();
        aVar.f23652a = v02;
        aVar.f23653b = bool;
        aVar.f23654c = num;
        aVar.f23655d = bool2;
        aVar.f23656e = bool3;
        aVar.f23657f = bool4;
        aVar.f23658g = bool5;
        aVar.f23659h = bool6;
        aVar.f23660i = rVar;
        aVar.f23661j = v03;
        aVar.f23662k = fVar;
        aVar.f23663l = c0871h0;
        return aVar;
    }

    public V0 b() {
        return this.f23661j;
    }

    public Boolean c() {
        return this.f23657f;
    }

    public f d() {
        return this.f23662k;
    }

    public r e() {
        return this.f23660i;
    }

    public V0 f() {
        return this.f23652a;
    }

    public Boolean g() {
        return this.f23658g;
    }

    public Boolean h() {
        return this.f23656e;
    }

    public C0871h0 i() {
        return this.f23663l;
    }

    public Boolean j() {
        return this.f23659h;
    }

    public Integer k() {
        return this.f23654c;
    }

    public Boolean l() {
        return this.f23655d;
    }

    public Boolean m() {
        return this.f23653b;
    }

    public void n(Map map) {
        C2959j f6;
        Integer num;
        C2959j c2959j;
        C2959j c2959j2;
        String str;
        Integer valueOf;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Boolean bool;
        Boolean bool2;
        Set set;
        Map map2;
        Double d7;
        Integer valueOf2;
        Integer num2;
        Double d8;
        Double d10;
        Boolean bool3;
        Integer num3;
        Integer num4;
        Integer num5;
        Boolean bool4;
        if (map == null) {
            return;
        }
        Map map3 = (Map) map.get("colorSchemes");
        if (map3 == null) {
            num = null;
            c2959j = null;
            c2959j2 = null;
            f6 = null;
        } else {
            Long l10 = (Long) map3.get("colorScheme");
            Integer valueOf3 = l10 != null ? Integer.valueOf((int) l10.longValue()) : null;
            C2959j f10 = Qb.a.f((Map) map3.get("lightParams"));
            C2959j f11 = Qb.a.f((Map) map3.get("darkParams"));
            f6 = Qb.a.f((Map) map3.get("defaultParams"));
            num = valueOf3;
            c2959j = f10;
            c2959j2 = f11;
        }
        this.f23652a = new V0(num, c2959j, c2959j2, f6, 25);
        this.f23653b = (Boolean) map.get("urlBarHidingEnabled");
        Long l11 = (Long) map.get("shareState");
        this.f23654c = l11 != null ? Integer.valueOf((int) l11.longValue()) : null;
        this.f23655d = (Boolean) map.get("showTitle");
        this.f23656e = (Boolean) map.get("instantAppsEnabled");
        this.f23657f = (Boolean) map.get("bookmarksButtonEnabled");
        this.f23658g = (Boolean) map.get("downloadButtonEnabled");
        this.f23659h = (Boolean) map.get("shareIdentityEnabled");
        Map map4 = (Map) map.get("closeButton");
        if (map4 == null) {
            valueOf = null;
            str = null;
        } else {
            str = (String) map4.get("icon");
            Long l12 = (Long) map4.get(Param.POSITION);
            valueOf = l12 != null ? Integer.valueOf((int) l12.longValue()) : null;
        }
        this.f23660i = new r(13, str, valueOf);
        Map map5 = (Map) map.get("animations");
        if (map5 == null) {
            str3 = null;
            str4 = null;
            str5 = null;
            str2 = null;
        } else {
            String str7 = (String) map5.get("startEnter");
            String str8 = (String) map5.get("startExit");
            String str9 = (String) map5.get("endEnter");
            str2 = (String) map5.get("endExit");
            str3 = str7;
            str4 = str8;
            str5 = str9;
        }
        this.f23661j = new V0(str3, str4, str5, str2, 24);
        Map map6 = (Map) map.get("browser");
        if (map6 == null) {
            bool = null;
            bool2 = null;
            set = null;
            map2 = null;
            str6 = null;
        } else {
            Boolean bool5 = (Boolean) map6.get("prefersExternalBrowser");
            Boolean bool6 = (Boolean) map6.get("prefersDefaultBrowser");
            List list = (List) map6.get("fallbackCustomTabs");
            Set K02 = list != null ? CollectionsKt.K0(list) : null;
            Map map7 = (Map) map6.get("headers");
            str6 = (String) map6.get("sessionPackageName");
            bool = bool5;
            bool2 = bool6;
            set = K02;
            map2 = map7;
        }
        this.f23662k = new f(bool, bool2, set, map2, str6, 7);
        Map map8 = (Map) map.get("partial");
        if (map8 == null) {
            d7 = null;
            num2 = null;
            d8 = null;
            d10 = null;
            bool3 = null;
            num3 = null;
            num4 = null;
            num5 = null;
            valueOf2 = null;
            bool4 = null;
        } else {
            Double d11 = (Double) map8.get("initialHeight");
            Long l13 = (Long) map8.get("activityHeightResizeBehavior");
            Integer valueOf4 = l13 != null ? Integer.valueOf((int) l13.longValue()) : null;
            Double d12 = (Double) map8.get("initialWidth");
            Double d13 = (Double) map8.get("activitySideSheetBreakpoint");
            Boolean bool7 = (Boolean) map8.get("activitySideSheetMaximizationEnabled");
            Long l14 = (Long) map8.get("activitySideSheetPosition");
            Integer valueOf5 = l14 != null ? Integer.valueOf((int) l14.longValue()) : null;
            Long l15 = (Long) map8.get("activitySideSheetDecorationType");
            Integer valueOf6 = l15 != null ? Integer.valueOf((int) l15.longValue()) : null;
            Long l16 = (Long) map8.get("activitySideSheetRoundedCornersPosition");
            Integer valueOf7 = l16 != null ? Integer.valueOf((int) l16.longValue()) : null;
            Boolean bool8 = (Boolean) map8.get("backgroundInteractionEnabled");
            Long l17 = (Long) map8.get("cornerRadius");
            d7 = d11;
            valueOf2 = l17 != null ? Integer.valueOf((int) l17.longValue()) : null;
            num2 = valueOf4;
            d8 = d12;
            d10 = d13;
            bool3 = bool7;
            num3 = valueOf5;
            num4 = valueOf6;
            num5 = valueOf7;
            bool4 = bool8;
        }
        this.f23663l = new C0871h0(d7, num2, d8, d10, bool3, num3, num4, num5, valueOf2, bool4);
    }
}
