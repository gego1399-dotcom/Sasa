package com.braze.storage;

import A.B;
import B5.C0180f;
import B5.C0182h;
import Rh.C;
import android.content.Context;
import androidx.room.I;
import b6.C1479c;
import com.braze.enums.CardKey;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DataStoreValueType;
import com.braze.events.ContentCardsUpdatedEvent;
import com.braze.models.cards.Card;
import com.braze.support.BrazeLogger;
import com.braze.support.DataStoreUtils;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wl.C5146e;
import xl.AbstractC5236d;
import xl.C5235c;

/* loaded from: classes.dex */
public final class p implements ICardStorageProvider {

    /* renamed from: k, reason: collision with root package name */
    public static final Set f25237k = ArraysKt.o0(new String[]{CardKey.VIEWED.getKey(), CardKey.DISMISSED.getKey()});

    /* renamed from: a, reason: collision with root package name */
    public final String f25238a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.managers.r f25239b;

    /* renamed from: c, reason: collision with root package name */
    public final m f25240c;

    /* renamed from: d, reason: collision with root package name */
    public long f25241d;

    /* renamed from: e, reason: collision with root package name */
    public long f25242e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f25243f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedHashSet f25244g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedHashSet f25245h;

    /* renamed from: i, reason: collision with root package name */
    public Map f25246i;

    /* renamed from: j, reason: collision with root package name */
    public final com.braze.analytics.a f25247j;

    public p(Context context, String userId, String apiKey, com.braze.managers.r brazeManager, String currentSdkVersion) {
        ArrayList arrayList;
        List emptyList;
        ArrayList arrayList2;
        List emptyList2;
        ArrayList arrayList3;
        List emptyList3;
        Intrinsics.d(context, "context");
        Intrinsics.d(userId, "userId");
        Intrinsics.d(apiKey, "apiKey");
        Intrinsics.d(brazeManager, "brazeManager");
        Intrinsics.d(currentSdkVersion, "currentSdkVersion");
        this.f25238a = userId;
        this.f25239b = brazeManager;
        m mVar = new m(context, userId, apiKey);
        this.f25240c = mVar;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f25243f = linkedHashSet;
        this.f25244g = new LinkedHashSet();
        this.f25245h = new LinkedHashSet();
        this.f25246i = new LinkedHashMap();
        this.f25247j = new com.braze.analytics.a();
        c();
        DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new i0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object readData = mVar.readData(dataStoreKey, "");
                Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.String");
                String str = (String) readData;
                if (StringsKt.G1(str)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (StringsKt.G1(str)) {
                        emptyList = CollectionsKt.emptyList();
                    } else if (Intrinsics.areEqual(StringsKt.g2(str).toString(), "null")) {
                        emptyList = CollectionsKt.emptyList();
                    } else {
                        try {
                            C5235c c5235c = AbstractC5236d.f57785d;
                            c5235c.getClass();
                            emptyList = (List) c5235c.a(str, new C5146e(wl.y0.f57262a));
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new com.braze.support.f(str), 4, (Object) null);
                            emptyList = CollectionsKt.emptyList();
                        }
                    }
                    arrayList = CollectionsKt.I0(emptyList);
                }
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new j0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        linkedHashSet.addAll(arrayList);
        LinkedHashSet linkedHashSet2 = this.f25245h;
        m mVar2 = this.f25240c;
        DataStoreKey dataStoreKey2 = DataStoreKey.EXPIRED_CARDS;
        if (dataStoreKey2.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new i0(dataStoreKey2), 12, (Object) null);
            arrayList2 = new ArrayList();
        } else {
            try {
                Object readData2 = mVar2.readData(dataStoreKey2, "");
                Intrinsics.b(readData2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) readData2;
                if (StringsKt.G1(str2)) {
                    arrayList2 = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    if (StringsKt.G1(str2)) {
                        emptyList2 = CollectionsKt.emptyList();
                    } else if (Intrinsics.areEqual(StringsKt.g2(str2).toString(), "null")) {
                        emptyList2 = CollectionsKt.emptyList();
                    } else {
                        try {
                            C5235c c5235c2 = AbstractC5236d.f57785d;
                            c5235c2.getClass();
                            emptyList2 = (List) c5235c2.a(str2, new C5146e(wl.y0.f57262a));
                        } catch (Exception e12) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) new com.braze.support.f(str2), 4, (Object) null);
                            emptyList2 = CollectionsKt.emptyList();
                        }
                    }
                    arrayList2 = CollectionsKt.I0(emptyList2);
                }
            } catch (Exception e13) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e13, false, (Function0) new j0(dataStoreKey2), 8, (Object) null);
                arrayList2 = new ArrayList();
            }
        }
        linkedHashSet2.addAll(arrayList2);
        LinkedHashSet linkedHashSet3 = this.f25244g;
        m mVar3 = this.f25240c;
        DataStoreKey dataStoreKey3 = DataStoreKey.TEST_CARDS;
        if (dataStoreKey3.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new i0(dataStoreKey3), 12, (Object) null);
            arrayList3 = new ArrayList();
        } else {
            try {
                Object readData3 = mVar3.readData(dataStoreKey3, "");
                Intrinsics.b(readData3, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) readData3;
                if (StringsKt.G1(str3)) {
                    arrayList3 = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils3 = DataStoreUtils.INSTANCE;
                    if (StringsKt.G1(str3)) {
                        emptyList3 = CollectionsKt.emptyList();
                    } else if (Intrinsics.areEqual(StringsKt.g2(str3).toString(), "null")) {
                        emptyList3 = CollectionsKt.emptyList();
                    } else {
                        try {
                            C5235c c5235c3 = AbstractC5236d.f57785d;
                            c5235c3.getClass();
                            emptyList3 = (List) c5235c3.a(str3, new C5146e(wl.y0.f57262a));
                        } catch (Exception e14) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils3, BrazeLogger.Priority.f25326E, (Throwable) e14, false, (Function0) new com.braze.support.f(str3), 4, (Object) null);
                            emptyList3 = CollectionsKt.emptyList();
                        }
                    }
                    arrayList3 = CollectionsKt.I0(emptyList3);
                }
            } catch (Exception e15) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e15, false, (Function0) new j0(dataStoreKey3), 8, (Object) null);
                arrayList3 = new ArrayList();
            }
        }
        linkedHashSet3.addAll(arrayList3);
        m mVar4 = this.f25240c;
        DataStoreKey dataStoreKey4 = DataStoreKey.LAST_ACCESSED_SDK_VERSION;
        Object readData4 = mVar4.readData(dataStoreKey4, "");
        Intrinsics.b(readData4, "null cannot be cast to non-null type kotlin.String");
        String str4 = (String) readData4;
        if (!Intrinsics.areEqual(currentSdkVersion, str4)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new S5.a(str4, currentSdkVersion, 2), 6, (Object) null);
            this.f25240c.writeData(DataStoreKey.LAST_FULL_CARD_SYNC_AT, 0L);
            this.f25240c.writeData(dataStoreKey4, currentSdkVersion);
        }
        Object readData5 = this.f25240c.readData(DataStoreKey.LAST_CARD_UPDATED_AT, 0L);
        Intrinsics.b(readData5, "null cannot be cast to non-null type kotlin.Long");
        this.f25241d = ((Long) readData5).longValue();
        Object readData6 = this.f25240c.readData(DataStoreKey.LAST_FULL_CARD_SYNC_AT, 0L);
        Intrinsics.b(readData6, "null cannot be cast to non-null type kotlin.Long");
        this.f25242e = ((Long) readData6).longValue();
    }

    public static final String a(String str, String str2) {
        return B.o("Detected SDK update from '", str, "' -> '", str2, "'. Clearing config update time.");
    }

    public static final String b(JSONObject jSONObject) {
        return "Server card json: " + jSONObject;
    }

    public static final String c(JSONObject jSONObject) {
        return "Cached card json: " + jSONObject;
    }

    public static final String d() {
        return "The server card received is older than the cached card. Not updating the cached card.";
    }

    public static final String e(JSONObject jSONObject) {
        return "Server card has expired already. Not adding card to storage. Server card: " + jSONObject;
    }

    public static final String g(String str) {
        return C.p("Card not present in storage for id: ", str);
    }

    public static final String h(String str) {
        return C.p("Failed to read card json from storage. Json: ", str);
    }

    public static final String j(String str) {
        return C.p("Removing card from test cache: ", str);
    }

    public static final String k(String str) {
        return C.p("Removing card from storage with id: ", str);
    }

    public static final String l(String str) {
        return C.p("Server card is marked as removed. Removing from card storage with id: ", str);
    }

    public static final String m(String str) {
        return C.p("Server card is marked as dismissed. Adding to dismissed cached and removing from card storage with id: ", str);
    }

    public static final String n(String str) {
        return C.p("Can't update card field. Json cannot be parsed from disk or is not present. Id: ", str);
    }

    public static final String o(String str) {
        return C.p("Removing card from storage with id: ", str);
    }

    public static final String p(String str) {
        return C.p("Writing card to storage with id: ", str);
    }

    public final JSONObject f(String cardId) {
        Intrinsics.d(cardId, "cardId");
        String str = (String) this.f25246i.get(cardId);
        if (str == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new V5.b(cardId, 29), 7, (Object) null);
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new b6.m(str, 0), 4, (Object) null);
            return null;
        }
    }

    public final void i(String cardId) {
        String str;
        Intrinsics.d(cardId, "cardId");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.m(cardId, 5), 6, (Object) null);
        LinkedHashSet linkedHashSet = this.f25244g;
        linkedHashSet.remove(cardId);
        m mVar = this.f25240c;
        DataStoreKey dataStoreKey = DataStoreKey.TEST_CARDS;
        List G02 = CollectionsKt.G0(linkedHashSet);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(G02, new C5146e(wl.y0.f57262a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
            }
            mVar.writeData(dataStoreKey, str);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new q0(dataStoreKey), 8, (Object) null);
        }
    }

    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsClicked(String cardId) {
        Intrinsics.d(cardId, "cardId");
        a(cardId, CardKey.CLICKED);
    }

    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsDismissed(String cardId) {
        Intrinsics.d(cardId, "cardId");
        a(cardId);
        a(cardId, (JSONObject) null);
    }

    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsViewed(String cardId) {
        Intrinsics.d(cardId, "cardId");
        a(cardId, CardKey.VIEWED);
    }

    @Override // com.braze.storage.ICardStorageProvider
    public final void markCardAsVisuallyRead(String cardId) {
        Intrinsics.d(cardId, "cardId");
        a(cardId, CardKey.READ);
    }

    public static final String c(String str) {
        return C.p("Adding card to test cache: ", str);
    }

    public static final String d(JSONObject jSONObject) {
        return "Server card was locally dismissed already. Not adding card to storage. Server card: " + jSONObject;
    }

    public static final String e() {
        return "Input user id was null. Defaulting to the empty user id";
    }

    public final void b(String cardId) {
        String str;
        Intrinsics.d(cardId, "cardId");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.m(cardId, 4), 6, (Object) null);
        LinkedHashSet linkedHashSet = this.f25244g;
        linkedHashSet.add(cardId);
        m mVar = this.f25240c;
        DataStoreKey dataStoreKey = DataStoreKey.TEST_CARDS;
        List G02 = CollectionsKt.G0(linkedHashSet);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(G02, new C5146e(wl.y0.f57262a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
            }
            mVar.writeData(dataStoreKey, str);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new q0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String d(String str) {
        return C.p("Failed to parse card JSON, skipping: ", str);
    }

    public static final String e(String str) {
        return C.p("Deleting expired card from storage with id: ", str);
    }

    public final void c() {
        ArrayList<String> arrayList;
        List emptyList;
        Pair pair;
        m mVar = this.f25240c;
        DataStoreKey dataStoreKey = DataStoreKey.CONTENT_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new i0(dataStoreKey), 12, (Object) null);
            arrayList = new ArrayList();
        } else {
            try {
                Object readData = mVar.readData(dataStoreKey, "");
                Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.String");
                String str = (String) readData;
                if (StringsKt.G1(str)) {
                    arrayList = new ArrayList();
                } else {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    if (StringsKt.G1(str)) {
                        emptyList = CollectionsKt.emptyList();
                    } else if (Intrinsics.areEqual(StringsKt.g2(str).toString(), "null")) {
                        emptyList = CollectionsKt.emptyList();
                    } else {
                        try {
                            C5235c c5235c = AbstractC5236d.f57785d;
                            c5235c.getClass();
                            emptyList = (List) c5235c.a(str, new C5146e(wl.y0.f57262a));
                        } catch (Exception e10) {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new com.braze.support.f(str), 4, (Object) null);
                            emptyList = CollectionsKt.emptyList();
                        }
                    }
                    arrayList = CollectionsKt.I0(emptyList);
                }
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new j0(dataStoreKey), 8, (Object) null);
                arrayList = new ArrayList();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : arrayList) {
            try {
                pair = new Pair(new JSONObject(str2).getString(CardKey.ID.getKey()), str2);
            } catch (JSONException e12) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) new C0182h(str2, 22), 4, (Object) null);
                pair = null;
            }
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        this.f25246i = kotlin.collections.y.A(kotlin.collections.y.x(arrayList2));
    }

    public final void a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String str;
        Set K02 = CollectionsKt.K0(this.f25243f);
        Set K03 = CollectionsKt.K0(this.f25245h);
        String cardId = jSONObject.getString(CardKey.ID.getKey());
        Intrinsics.checkNotNull(cardId);
        JSONObject f6 = f(cardId);
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0180f(jSONObject, 6), 7, (Object) null);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0180f(f6, 7), 7, (Object) null);
        if (f6 != null) {
            String key = CardKey.CREATED.getKey();
            if (f6.has(key) && jSONObject.has(key) && f6.getLong(key) > jSONObject.getLong(key)) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new b6.n(0), 6, (Object) null);
                return;
            }
        }
        CardKey cardKey = CardKey.REMOVED;
        Intrinsics.d(cardKey, "cardKey");
        String key2 = cardKey.getKey();
        if (jSONObject.has(key2) ? jSONObject.getBoolean(key2) : false) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.m(cardId, 2), 7, (Object) null);
            Intrinsics.d(cardId, "cardId");
            this.f25243f.remove(cardId);
            m mVar = this.f25240c;
            DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
            List G02 = CollectionsKt.G0(this.f25243f);
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    try {
                        C5235c c5235c = AbstractC5236d.f57785d;
                        c5235c.getClass();
                        str = c5235c.b(G02, new C5146e(wl.y0.f57262a));
                    } catch (Exception e10) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                        str = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
                    }
                    mVar.writeData(dataStoreKey, str);
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new q0(dataStoreKey), 8, (Object) null);
                }
            }
            i(cardId);
            a(cardId, (JSONObject) null);
            return;
        }
        if (K02.contains(cardId)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0180f(jSONObject, 8), 7, (Object) null);
            return;
        }
        if (K03.contains(cardId)) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0180f(jSONObject, 9), 7, (Object) null);
            return;
        }
        CardKey cardKey2 = CardKey.DISMISSED;
        Intrinsics.d(cardKey2, "cardKey");
        String key3 = cardKey2.getKey();
        if (jSONObject.has(key3) ? jSONObject.getBoolean(key3) : false) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.m(cardId, 3), 7, (Object) null);
            a(cardId);
            a(cardId, (JSONObject) null);
            return;
        }
        if (f6 == null) {
            jSONObject2 = jSONObject;
        } else {
            jSONObject2 = new JSONObject();
            Iterator<String> keys = f6.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject2.put(next, f6.get(next));
            }
            Iterator<String> keys2 = jSONObject.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                if (f25237k.contains(next2)) {
                    jSONObject2.put(next2, f6.getBoolean(next2) || jSONObject.getBoolean(next2));
                } else {
                    jSONObject2.put(next2, jSONObject.get(next2));
                }
            }
        }
        a(cardId, jSONObject2);
        CardKey cardKey3 = CardKey.IS_TEST;
        Intrinsics.d(cardKey3, "cardKey");
        String key4 = cardKey3.getKey();
        if (jSONObject.has(key4) ? jSONObject.getBoolean(key4) : false) {
            b(cardId);
        }
    }

    public static final String b() {
        return "Clearing content card storage.";
    }

    public final ContentCardsUpdatedEvent a(com.braze.models.response.c contentCardsResponse, String str) {
        p pVar;
        String str2;
        Intrinsics.d(contentCardsResponse, "contentCardsResponse");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f50892a = str;
        if (str == null) {
            pVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.n(1), 7, (Object) null);
            objectRef.f50892a = "";
        } else {
            pVar = this;
        }
        if (!Intrinsics.areEqual(pVar.f25238a, objectRef.f50892a)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new U.l(13, objectRef, pVar), 6, (Object) null);
            return null;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new E5.b(objectRef, 4), 6, (Object) null);
        long j10 = contentCardsResponse.f24893a;
        if (j10 != -1) {
            this.f25241d = j10;
            this.f25240c.writeData(DataStoreKey.LAST_CARD_UPDATED_AT, Long.valueOf(j10));
        }
        long j11 = contentCardsResponse.f24894b;
        if (j11 != -1) {
            this.f25242e = j11;
            this.f25240c.writeData(DataStoreKey.LAST_FULL_CARD_SYNC_AT, Long.valueOf(j11));
        }
        this.f25240c.writeData(DataStoreKey.LAST_CARD_STORAGE_UPDATE_TIMESTAMP, Long.valueOf(DateTimeUtils.nowInSeconds()));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        JSONArray jSONArray = contentCardsResponse.f24896d;
        if (jSONArray != null && jSONArray.length() != 0) {
            al.x n22 = al.m.n2(al.m.e2(CollectionsKt.A(I.U1(0, jSONArray.length())), new n(jSONArray)), new o(jSONArray));
            Iterator it = n22.f20104a.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = (JSONObject) n22.f20105b.invoke(it.next());
                a(jSONObject);
                String string = jSONObject.getString(CardKey.ID.getKey());
                Intrinsics.c(string, "getString(...)");
                linkedHashSet.add(string);
            }
        }
        if (contentCardsResponse.f24895c) {
            this.f25243f.retainAll(linkedHashSet);
            m mVar = this.f25240c;
            DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
            List G02 = CollectionsKt.G0(this.f25243f);
            String str3 = "[]";
            if (dataStoreKey.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                    try {
                        C5235c c5235c = AbstractC5236d.f57785d;
                        c5235c.getClass();
                        str2 = c5235c.b(G02, new C5146e(wl.y0.f57262a));
                    } catch (Exception e10) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                        str2 = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
                    }
                    mVar.writeData(dataStoreKey, str2);
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new q0(dataStoreKey), 8, (Object) null);
                }
            }
            LinkedHashSet linkedHashSet2 = this.f25245h;
            linkedHashSet2.retainAll(linkedHashSet);
            m mVar2 = this.f25240c;
            DataStoreKey dataStoreKey2 = DataStoreKey.EXPIRED_CARDS;
            List G03 = CollectionsKt.G0(linkedHashSet2);
            if (dataStoreKey2.getType() != DataStoreValueType.LIST) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey2), 12, (Object) null);
            } else {
                try {
                    DataStoreUtils dataStoreUtils2 = DataStoreUtils.INSTANCE;
                    try {
                        C5235c c5235c2 = AbstractC5236d.f57785d;
                        c5235c2.getClass();
                        str3 = c5235c2.b(G03, new C5146e(wl.y0.f57262a));
                    } catch (Exception e12) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils2, BrazeLogger.Priority.f25326E, (Throwable) e12, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                        if ((G03 instanceof Map) || !(G03 instanceof List)) {
                            str3 = "{}";
                        }
                    }
                    mVar2.writeData(dataStoreKey2, str3);
                } catch (Exception e13) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e13, false, (Function0) new q0(dataStoreKey2), 8, (Object) null);
                }
            }
            linkedHashSet.addAll(this.f25244g);
            a(linkedHashSet);
        }
        return a(false);
    }

    public static final String a(Ref.ObjectRef objectRef, p pVar) {
        return "The received cards are for user " + objectRef.f50892a + " and the current user is " + pVar.f25238a + " , the cards will be discarded and no changes will be made.";
    }

    public static final String a(Ref.ObjectRef objectRef) {
        return C.m(objectRef.f50892a, "Updating offline Content Cards for user with id: ");
    }

    public final ContentCardsUpdatedEvent a(boolean z5) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f25246i.values().iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        List a2 = com.braze.models.h.a(jSONArray, this.f25239b, this, this.f25247j);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : a2) {
            if (((Card) obj).isExpired()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a((Card) it2.next());
        }
        String str = this.f25238a;
        Object readData = this.f25240c.readData(DataStoreKey.LAST_CARD_STORAGE_UPDATE_TIMESTAMP, 0L);
        Intrinsics.b(readData, "null cannot be cast to non-null type kotlin.Long");
        return new ContentCardsUpdatedEvent(arrayList3, str, ((Long) readData).longValue(), z5);
    }

    public final void a(Card card) {
        String str;
        Intrinsics.d(card, "card");
        String cardId = card.getId();
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new V5.b(cardId, 28), 7, (Object) null);
        a(cardId, (JSONObject) null);
        Intrinsics.d(cardId, "cardId");
        this.f25245h.add(cardId);
        m mVar = this.f25240c;
        DataStoreKey dataStoreKey = DataStoreKey.EXPIRED_CARDS;
        List G02 = CollectionsKt.G0(this.f25245h);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(brazeLogger, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey), 12, (Object) null);
        } else {
            try {
                DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
                try {
                    C5235c c5235c = AbstractC5236d.f57785d;
                    c5235c.getClass();
                    str = c5235c.b(G02, new C5146e(wl.y0.f57262a));
                } catch (Exception e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                    str = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
                }
                mVar.writeData(dataStoreKey, str);
            } catch (Exception e11) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new q0(dataStoreKey), 8, (Object) null);
            }
        }
        i(cardId);
    }

    public final void a(String cardId, CardKey cardKey) {
        Boolean bool = Boolean.TRUE;
        Intrinsics.d(cardId, "cardId");
        Intrinsics.d(cardKey, "cardKey");
        JSONObject f6 = f(cardId);
        if (f6 == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.m(cardId, 8), 7, (Object) null);
            return;
        }
        try {
            f6.put(cardKey.getKey(), bool);
            a(cardId, f6);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new U.m(27, cardKey), 4, (Object) null);
        }
    }

    public static final String a(Object obj, CardKey cardKey) {
        return "Failed to update card json field to " + obj + " with key: " + cardKey;
    }

    public final void a(String cardId, JSONObject jSONObject) {
        p pVar;
        String str;
        Intrinsics.d(cardId, "cardId");
        if (jSONObject == null) {
            pVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.m(cardId, 6), 7, (Object) null);
            pVar.f25246i.remove(cardId);
        } else {
            pVar = this;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) pVar, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.m(cardId, 7), 7, (Object) null);
            pVar.f25246i.put(cardId, jSONObject.toString());
        }
        List G02 = CollectionsKt.G0(pVar.f25246i.values());
        m mVar = pVar.f25240c;
        DataStoreKey dataStoreKey = DataStoreKey.CONTENT_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(G02, new C5146e(wl.y0.f57262a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
            }
            mVar.writeData(dataStoreKey, str);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new q0(dataStoreKey), 8, (Object) null);
        }
    }

    public final void a(String cardId) {
        String str;
        Intrinsics.d(cardId, "cardId");
        this.f25243f.add(cardId);
        m mVar = this.f25240c;
        DataStoreKey dataStoreKey = DataStoreKey.DISMISSED_CARDS;
        List G02 = CollectionsKt.G0(this.f25243f);
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(G02, new C5146e(wl.y0.f57262a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
            }
            mVar.writeData(dataStoreKey, str);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new q0(dataStoreKey), 8, (Object) null);
        }
    }

    public final void a(LinkedHashSet cardIdsToRetain) {
        String str;
        Intrinsics.d(cardIdsToRetain, "cardIdsToRetain");
        Set keySet = this.f25246i.keySet();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new U.l(12, cardIdsToRetain, keySet), 7, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (!cardIdsToRetain.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new b6.m(str2, 1), 7, (Object) null);
            this.f25246i.remove(str2);
        }
        List G02 = CollectionsKt.G0(this.f25246i.values());
        m mVar = this.f25240c;
        DataStoreKey dataStoreKey = DataStoreKey.CONTENT_CARDS;
        if (dataStoreKey.getType() != DataStoreValueType.LIST) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new p0(dataStoreKey), 12, (Object) null);
            return;
        }
        try {
            DataStoreUtils dataStoreUtils = DataStoreUtils.INSTANCE;
            try {
                C5235c c5235c = AbstractC5236d.f57785d;
                c5235c.getClass();
                str = c5235c.b(G02, new C5146e(wl.y0.f57262a));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dataStoreUtils, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) com.braze.support.e.f25337a, 4, (Object) null);
                str = (!(G02 instanceof Map) && (G02 instanceof List)) ? "[]" : "{}";
            }
            mVar.writeData(dataStoreKey, str);
        } catch (Exception e11) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new q0(dataStoreKey), 8, (Object) null);
        }
    }

    public static final String a(Set set, Set set2) {
        return "Retaining card ids: " + set + " among cached card ids: " + set2;
    }

    public final void a() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1479c(29), 7, (Object) null);
        this.f25246i.clear();
        this.f25245h.clear();
        this.f25240c.clearAllData();
    }
}
