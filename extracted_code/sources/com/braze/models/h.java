package com.braze.models;

import B.C0132e;
import al.w;
import androidx.room.I;
import com.braze.enums.CardKey;
import com.braze.enums.CardType;
import com.braze.managers.m0;
import com.braze.managers.r;
import com.braze.models.cards.CaptionedImageCard;
import com.braze.models.cards.Card;
import com.braze.models.cards.ControlCard;
import com.braze.models.cards.ImageOnlyCard;
import com.braze.models.cards.ShortNewsCard;
import com.braze.models.cards.TextAnnouncementCard;
import com.braze.storage.ICardStorageProvider;
import com.braze.support.BrazeLogger;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f24833a = new h();

    public static final Card a(m0 m0Var, ICardStorageProvider iCardStorageProvider, com.braze.analytics.b bVar, JSONArray jSONArray, Object it) {
        Intrinsics.d(it, "it");
        try {
            return a(new JSONObject(it.toString()), m0Var, iCardStorageProvider, bVar);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24833a, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C0132e(it, jSONArray), 4, (Object) null);
            return null;
        }
    }

    public static final String a(Object obj, JSONArray jSONArray) {
        return "Unable to create Card JSON in array. Ignoring. Was on element: " + obj + " of json array: " + jSONArray;
    }

    public static final Card a(JSONObject jsonObject, m0 brazeManager, ICardStorageProvider cardStorageProvider, com.braze.analytics.b cardAnalyticsProvider) {
        Intrinsics.d(jsonObject, "jsonObject");
        Intrinsics.d(brazeManager, "brazeManager");
        Intrinsics.d(cardStorageProvider, "cardStorageProvider");
        Intrinsics.d(cardAnalyticsProvider, "cardAnalyticsProvider");
        CardType cardTypeFromJson = CardKey.INSTANCE.getCardTypeFromJson(jsonObject);
        int i10 = cardTypeFromJson == null ? -1 : e.f24830a[cardTypeFromJson.ordinal()];
        if (i10 == 1) {
            return new ImageOnlyCard(jsonObject, brazeManager, cardStorageProvider, cardAnalyticsProvider);
        }
        if (i10 == 2) {
            return new CaptionedImageCard(jsonObject, brazeManager, cardStorageProvider, cardAnalyticsProvider);
        }
        if (i10 == 3) {
            return new ShortNewsCard(jsonObject, brazeManager, cardStorageProvider, cardAnalyticsProvider);
        }
        if (i10 == 4) {
            return new TextAnnouncementCard(jsonObject, brazeManager, cardStorageProvider, cardAnalyticsProvider);
        }
        if (i10 != 5) {
            return null;
        }
        return new ControlCard(jsonObject, brazeManager, cardStorageProvider, cardAnalyticsProvider);
    }

    public static final List a(JSONArray cardJsonStringArray, r brazeManager, com.braze.storage.p cardStorageProvider, com.braze.analytics.a cardAnalyticsProvider) {
        Intrinsics.d(cardJsonStringArray, "cardJsonStringArray");
        Intrinsics.d(brazeManager, "brazeManager");
        Intrinsics.d(cardStorageProvider, "cardStorageProvider");
        Intrinsics.d(cardAnalyticsProvider, "cardAnalyticsProvider");
        return al.m.p2(al.m.o2(al.m.a2(new w(al.m.n2(al.m.e2(CollectionsKt.A(I.U1(0, cardJsonStringArray.length())), new f(cardJsonStringArray)), new g(cardJsonStringArray)))), new C5.n(brazeManager, cardStorageProvider, cardAnalyticsProvider, cardJsonStringArray, 1)));
    }
}
