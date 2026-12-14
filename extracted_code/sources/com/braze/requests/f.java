package com.braze.requests;

import com.braze.enums.BrazeSdkMetadata;
import com.braze.enums.DeviceKey;
import com.braze.enums.SdkFlavor;
import com.braze.events.internal.c0;
import com.braze.events.internal.d0;
import com.braze.models.outgoing.k;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f extends b {

    /* renamed from: j, reason: collision with root package name */
    public k f25007j;

    /* renamed from: k, reason: collision with root package name */
    public SdkFlavor f25008k;

    /* renamed from: l, reason: collision with root package name */
    public com.braze.models.outgoing.l f25009l;
    public com.braze.models.b m;
    public EnumSet n;

    /* renamed from: o, reason: collision with root package name */
    public String f25010o;

    /* renamed from: p, reason: collision with root package name */
    public String f25011p;

    /* renamed from: q, reason: collision with root package name */
    public final m f25012q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k2 serverConfigStorageProvider, String urlBase, k outboundRespondWith) {
        super(new com.braze.requests.util.d(urlBase.concat("data")), serverConfigStorageProvider);
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(urlBase, "urlBase");
        Intrinsics.d(outboundRespondWith, "outboundRespondWith");
        this.f25007j = outboundRespondWith;
        this.f25012q = m.f25069f;
    }

    public static final String d() {
        return "Remote notifications enabled field set on request, but push token field not set. Not sending remote notifications enabled field.";
    }

    public static final String l() {
        return "Experienced JSONException while retrieving parameters. Returning empty object.";
    }

    public static final String m() {
        return "Trigger dispatch completed. Alerting subscribers.";
    }

    @Override // com.braze.requests.n
    public final boolean a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f24991h);
        arrayList.add(this.f25009l);
        arrayList.add(this.m);
        arrayList.add(this.f25007j);
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                com.braze.models.m mVar = (com.braze.models.m) it.next();
                if (mVar != null && !mVar.isEmpty()) {
                    return false;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.f24991h);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            com.braze.models.m mVar2 = (com.braze.models.m) it2.next();
            if (mVar2 != null && !mVar2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.braze.requests.b, com.braze.requests.n
    public final JSONObject b() {
        int collectionSizeOrDefault;
        String str;
        com.braze.models.outgoing.l lVar;
        com.braze.models.outgoing.h hVar = this.f24991h;
        if (hVar == null || !hVar.getKey().has(DeviceKey.NOTIFICATIONS_ENABLED.getKey()) || ((lVar = this.f25009l) != null && lVar.f24881a.has("push_token"))) {
            com.braze.models.outgoing.h hVar2 = this.f24991h;
            if (hVar2 != null) {
                hVar2.m = true;
            }
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new defpackage.c(4), 7, (Object) null);
            com.braze.models.outgoing.h hVar3 = this.f24991h;
            if (hVar3 != null) {
                hVar3.m = false;
            }
        }
        JSONObject b7 = super.b();
        if (b7 == null) {
            return null;
        }
        try {
            String str2 = this.f25010o;
            if (str2 != null) {
                b7.put("app_version", str2);
            }
            String str3 = this.f25011p;
            if (str3 != null && !StringsKt.G1(str3)) {
                b7.put("app_version_code", this.f25011p);
            }
            com.braze.models.outgoing.l lVar2 = this.f25009l;
            if (lVar2 != null && !lVar2.isEmpty()) {
                JSONArray jsonArrayForJsonPut = lVar2.f24882b;
                Intrinsics.c(jsonArrayForJsonPut, "jsonArrayForJsonPut");
                b7.put("attributes", jsonArrayForJsonPut);
            }
            com.braze.models.b bVar = this.m;
            if (bVar != null && !bVar.f24813b) {
                b7.put("events", JsonUtils.constructJsonArray(bVar.f24812a));
            }
            SdkFlavor sdkFlavor = this.f25008k;
            if (sdkFlavor != null) {
                b7.put("sdk_flavor", sdkFlavor.getKey());
            }
            EnumSet enumSet = this.n;
            if (enumSet != null) {
                BrazeSdkMetadata.Companion.getClass();
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(enumSet, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it = enumSet.iterator();
                while (it.hasNext()) {
                    str = ((BrazeSdkMetadata) it.next()).jsonKey;
                    arrayList.add(str);
                }
                b7.put("sdk_metadata", new JSONArray((Collection) CollectionsKt.v0(arrayList)));
            }
            b7.put("respond_with", this.f25007j.getKey());
            return b7;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new defpackage.c(5), 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.f25012q;
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.d internalPublisher) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        if (this.f25007j.c()) {
            internalPublisher.b(new d0(this), d0.class);
        }
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e internalPublisher) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        if (this.f25007j.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new defpackage.c(6), 7, (Object) null);
            ((com.braze.events.d) internalPublisher).b(new c0(this), c0.class);
        }
    }

    @Override // com.braze.requests.b, com.braze.requests.n
    public final void a(HashMap existingHeaders) {
        Intrinsics.d(existingHeaders, "existingHeaders");
        super.a(existingHeaders);
        if (!this.f25007j.isEmpty() && this.f25007j.c()) {
            existingHeaders.put("X-Braze-TriggersRequest", "true");
            existingHeaders.put("X-Braze-DataRequest", "true");
        }
    }
}
