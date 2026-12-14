package Ba;

import Na.D;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ya.A;

/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f1843a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f1844b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f1845c;

    static {
        f fVar = new f();
        n nVar = n.f1887a;
        fVar.f1837a = nVar;
        fVar.f1838b = o.ANON_ID;
        Pair pair = new Pair(b.ANON_ID, fVar);
        f fVar2 = new f();
        fVar2.f1837a = nVar;
        fVar2.f1838b = o.FB_LOGIN_ID;
        Pair pair2 = new Pair(b.APP_USER_ID, fVar2);
        f fVar3 = new f();
        fVar3.f1837a = nVar;
        fVar3.f1838b = o.MAD_ID;
        Pair pair3 = new Pair(b.ADVERTISER_ID, fVar3);
        f fVar4 = new f();
        fVar4.f1837a = nVar;
        fVar4.f1838b = o.PAGE_ID;
        Pair pair4 = new Pair(b.PAGE_ID, fVar4);
        f fVar5 = new f();
        fVar5.f1837a = nVar;
        fVar5.f1838b = o.PAGE_SCOPED_USER_ID;
        Pair pair5 = new Pair(b.PAGE_SCOPED_USER_ID, fVar5);
        f fVar6 = new f();
        n nVar2 = n.f1888b;
        fVar6.f1837a = nVar2;
        fVar6.f1838b = o.ADV_TE;
        Pair pair6 = new Pair(b.ADV_TE, fVar6);
        f fVar7 = new f();
        fVar7.f1837a = nVar2;
        fVar7.f1838b = o.APP_TE;
        Pair pair7 = new Pair(b.APP_TE, fVar7);
        f fVar8 = new f();
        fVar8.f1837a = nVar2;
        fVar8.f1838b = o.CONSIDER_VIEWS;
        Pair pair8 = new Pair(b.CONSIDER_VIEWS, fVar8);
        f fVar9 = new f();
        fVar9.f1837a = nVar2;
        fVar9.f1838b = o.DEVICE_TOKEN;
        Pair pair9 = new Pair(b.DEVICE_TOKEN, fVar9);
        f fVar10 = new f();
        fVar10.f1837a = nVar2;
        fVar10.f1838b = o.EXT_INFO;
        Pair pair10 = new Pair(b.EXT_INFO, fVar10);
        f fVar11 = new f();
        fVar11.f1837a = nVar2;
        fVar11.f1838b = o.INCLUDE_DWELL_DATA;
        Pair pair11 = new Pair(b.INCLUDE_DWELL_DATA, fVar11);
        f fVar12 = new f();
        fVar12.f1837a = nVar2;
        fVar12.f1838b = o.INCLUDE_VIDEO_DATA;
        Pair pair12 = new Pair(b.INCLUDE_VIDEO_DATA, fVar12);
        f fVar13 = new f();
        fVar13.f1837a = nVar2;
        fVar13.f1838b = o.INSTALL_REFERRER;
        Pair pair13 = new Pair(b.INSTALL_REFERRER, fVar13);
        f fVar14 = new f();
        fVar14.f1837a = nVar2;
        fVar14.f1838b = o.INSTALLER_PACKAGE;
        Pair pair14 = new Pair(b.INSTALLER_PACKAGE, fVar14);
        f fVar15 = new f();
        fVar15.f1837a = nVar2;
        fVar15.f1838b = o.RECEIPT_DATA;
        Pair pair15 = new Pair(b.RECEIPT_DATA, fVar15);
        f fVar16 = new f();
        fVar16.f1837a = nVar2;
        fVar16.f1838b = o.URL_SCHEMES;
        Pair pair16 = new Pair(b.URL_SCHEMES, fVar16);
        f fVar17 = new f();
        fVar17.f1837a = nVar;
        fVar17.f1838b = null;
        f1843a = y.q(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, new Pair(b.USER_DATA, fVar17));
        Pair pair17 = new Pair(p.EVENT_TIME, new e(null, l.EVENT_TIME));
        Pair pair18 = new Pair(p.EVENT_NAME, new e(null, l.EVENT_NAME));
        l lVar = l.VALUE_TO_SUM;
        n nVar3 = n.f1889c;
        f1844b = y.q(pair17, pair18, new Pair(p.VALUE_TO_SUM, new e(nVar3, lVar)), new Pair(p.CONTENT_IDS, new e(nVar3, l.CONTENT_IDS)), new Pair(p.CONTENTS, new e(nVar3, l.CONTENTS)), new Pair(p.CONTENT_TYPE, new e(nVar3, l.CONTENT_TYPE)), new Pair(p.CURRENCY, new e(nVar3, l.CURRENCY)), new Pair(p.DESCRIPTION, new e(nVar3, l.DESCRIPTION)), new Pair(p.LEVEL, new e(nVar3, l.LEVEL)), new Pair(p.MAX_RATING_VALUE, new e(nVar3, l.MAX_RATING_VALUE)), new Pair(p.NUM_ITEMS, new e(nVar3, l.NUM_ITEMS)), new Pair(p.PAYMENT_INFO_AVAILABLE, new e(nVar3, l.PAYMENT_INFO_AVAILABLE)), new Pair(p.REGISTRATION_METHOD, new e(nVar3, l.REGISTRATION_METHOD)), new Pair(p.SEARCH_STRING, new e(nVar3, l.SEARCH_STRING)), new Pair(p.SUCCESS, new e(nVar3, l.SUCCESS)), new Pair(p.ORDER_ID, new e(nVar3, l.ORDER_ID)), new Pair(p.AD_TYPE, new e(nVar3, l.AD_TYPE)));
        f1845c = y.q(new Pair("fb_mobile_achievement_unlocked", m.UNLOCKED_ACHIEVEMENT), new Pair("fb_mobile_activate_app", m.ACTIVATED_APP), new Pair("fb_mobile_add_payment_info", m.ADDED_PAYMENT_INFO), new Pair("fb_mobile_add_to_cart", m.ADDED_TO_CART), new Pair("fb_mobile_add_to_wishlist", m.ADDED_TO_WISHLIST), new Pair("fb_mobile_complete_registration", m.COMPLETED_REGISTRATION), new Pair("fb_mobile_content_view", m.VIEWED_CONTENT), new Pair("fb_mobile_initiated_checkout", m.INITIATED_CHECKOUT), new Pair("fb_mobile_level_achieved", m.ACHIEVED_LEVEL), new Pair("fb_mobile_purchase", m.PURCHASED), new Pair("fb_mobile_rate", m.RATED), new Pair("fb_mobile_search", m.SEARCHED), new Pair("fb_mobile_spent_credits", m.SPENT_CREDITS), new Pair("fb_mobile_tutorial_completion", m.COMPLETED_TUTORIAL));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.HashMap] */
    public static final Object a(Object obj, String str) {
        boolean areEqual = Intrinsics.areEqual(str, "extInfo");
        g gVar = g.f1839a;
        if (!areEqual && !Intrinsics.areEqual(str, "url_schemes") && !Intrinsics.areEqual(str, "fb_content_id") && !Intrinsics.areEqual(str, "fb_content") && !Intrinsics.areEqual(str, "data_processing_options")) {
            boolean areEqual2 = Intrinsics.areEqual(str, "advertiser_tracking_enabled");
            gVar = g.f1840b;
            if (!areEqual2 && !Intrinsics.areEqual(str, "application_tracking_enabled")) {
                gVar = Intrinsics.areEqual(str, "_logTime") ? g.f1841c : null;
            }
        }
        String str2 = obj instanceof String ? (String) obj : null;
        if (gVar == null || str2 == null) {
            return obj;
        }
        int ordinal = gVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return kotlin.text.p.o1(obj.toString());
                }
                throw new NoWhenBranchMatchedException();
            }
            Integer o12 = kotlin.text.p.o1(str2.toString());
            if (o12 != null) {
                return Boolean.valueOf(o12.intValue() != 0);
            }
            return null;
        }
        try {
            ArrayList F5 = P4.y.F(new JSONArray(str2));
            ArrayList arrayList = new ArrayList();
            Iterator it = F5.iterator();
            while (it.hasNext()) {
                ?? r12 = (String) it.next();
                try {
                    try {
                        r12 = P4.y.G(new JSONObject((String) r12));
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                    r12 = P4.y.F(new JSONArray((String) r12));
                }
                arrayList.add(r12);
            }
            return arrayList;
        } catch (JSONException e10) {
            io.sentry.util.g gVar2 = D.f10601c;
            io.sentry.util.g.m(A.f58366c, "AppEventsConversionsAPITransformer", "\n transformEvents JSONException: \n%s\n%s", obj, e10);
            return Unit.INSTANCE;
        }
    }
}
