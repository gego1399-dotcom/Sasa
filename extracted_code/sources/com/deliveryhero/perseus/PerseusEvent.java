package com.deliveryhero.perseus;

import Rh.C;
import com.deliveryhero.perseus.data.local.db.entity.CustomField;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceComponent;
import com.deliveryhero.perseus.data.local.db.entity.EcommerceItem;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u00012B]\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005J\u001c\u0010\u001f\u001a\u00020 2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\bJ\u0006\u0010$\u001a\u00020\u0000J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u0017\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\bHÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nHÆ\u0003Jc\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nHÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u00063"}, d2 = {"Lcom/deliveryhero/perseus/PerseusEvent;", "", "hitMatchId", "Lcom/deliveryhero/perseus/PerseusEvent$Identifier;", "eventAction", "", "perseusDataSource", "params", "", "ecommerceItems", "", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceItem;", "ecommerceComponents", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceComponent;", "<init>", "(Lcom/deliveryhero/perseus/PerseusEvent$Identifier;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/List;)V", "getHitMatchId", "()Lcom/deliveryhero/perseus/PerseusEvent$Identifier;", "getEventAction", "()Ljava/lang/String;", "getPerseusDataSource", "getParams", "()Ljava/util/Map;", "setParams", "(Ljava/util/Map;)V", "getEcommerceItems", "()Ljava/util/List;", "setEcommerceItems", "(Ljava/util/List;)V", "getEcommerceComponents", "setEcommerceComponents", "appending", "", "key", AppMeasurementSdk.ConditionalUserProperty.VALUE, "eventVariables", "deepCopy", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Identifier", "perseus.types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class PerseusEvent {
    private List<EcommerceComponent> ecommerceComponents;
    private List<EcommerceItem> ecommerceItems;
    private final String eventAction;
    private final Identifier hitMatchId;
    private Map<String, String> params;
    private final String perseusDataSource;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/deliveryhero/perseus/PerseusEvent$Identifier;", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "<init>", "(Ljava/lang/String;)V", "toString", "perseus.types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Identifier {
        private final String value;

        /* JADX WARN: Multi-variable type inference failed */
        public Identifier() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: toString, reason: from getter */
        public String getValue() {
            return this.value;
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
        
            if (r7 == null) goto L9;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Identifier(java.lang.String r7) {
            /*
                r6 = this;
                r6.<init>()
                if (r7 == 0) goto Lf
                boolean r0 = kotlin.text.StringsKt.G1(r7)
                if (r0 != 0) goto Lc
                goto Ld
            Lc:
                r7 = 0
            Ld:
                if (r7 != 0) goto L3f
            Lf:
                java.util.Calendar r7 = java.util.Calendar.getInstance()
                long r0 = r7.getTimeInMillis()
                java.lang.String r7 = java.lang.String.valueOf(r0)
                com.deliveryhero.perseus.common.PerseusRandomIdGenerator r0 = com.deliveryhero.perseus.common.PerseusRandomIdGenerator.INSTANCE
                long r1 = r0.generateRandomNumber()
                java.lang.Long r1 = java.lang.Long.valueOf(r1)
                java.lang.String r0 = r0.getAlphaNumericString()
                java.lang.Object[] r7 = new java.lang.Object[]{r7, r1, r0}
                java.util.List r7 = kotlin.collections.CollectionsKt.listOf(r7)
                r0 = r7
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                r4 = 0
                r5 = 62
                java.lang.String r1 = "."
                r2 = 0
                r3 = 0
                java.lang.String r7 = kotlin.collections.CollectionsKt.T(r0, r1, r2, r3, r4, r5)
            L3f:
                r6.value = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.PerseusEvent.Identifier.<init>(java.lang.String):void");
        }

        public /* synthetic */ Identifier(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str);
        }
    }

    public PerseusEvent(Identifier hitMatchId, String eventAction, String perseusDataSource, Map<String, String> params, List<EcommerceItem> list, List<EcommerceComponent> list2) {
        Intrinsics.d(hitMatchId, "hitMatchId");
        Intrinsics.d(eventAction, "eventAction");
        Intrinsics.d(perseusDataSource, "perseusDataSource");
        Intrinsics.d(params, "params");
        this.hitMatchId = hitMatchId;
        this.eventAction = eventAction;
        this.perseusDataSource = perseusDataSource;
        this.params = params;
        this.ecommerceItems = list;
        this.ecommerceComponents = list2;
    }

    public static /* synthetic */ PerseusEvent copy$default(PerseusEvent perseusEvent, Identifier identifier, String str, String str2, Map map, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            identifier = perseusEvent.hitMatchId;
        }
        if ((i10 & 2) != 0) {
            str = perseusEvent.eventAction;
        }
        if ((i10 & 4) != 0) {
            str2 = perseusEvent.perseusDataSource;
        }
        if ((i10 & 8) != 0) {
            map = perseusEvent.params;
        }
        if ((i10 & 16) != 0) {
            list = perseusEvent.ecommerceItems;
        }
        if ((i10 & 32) != 0) {
            list2 = perseusEvent.ecommerceComponents;
        }
        List list3 = list;
        List list4 = list2;
        return perseusEvent.copy(identifier, str, str2, map, list3, list4);
    }

    public final void appending(String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        LinkedHashMap A9 = y.A(this.params);
        A9.put(key, value);
        this.params = A9;
    }

    /* renamed from: component1, reason: from getter */
    public final Identifier getHitMatchId() {
        return this.hitMatchId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEventAction() {
        return this.eventAction;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPerseusDataSource() {
        return this.perseusDataSource;
    }

    public final Map<String, String> component4() {
        return this.params;
    }

    public final List<EcommerceItem> component5() {
        return this.ecommerceItems;
    }

    public final List<EcommerceComponent> component6() {
        return this.ecommerceComponents;
    }

    public final PerseusEvent copy(Identifier hitMatchId, String eventAction, String perseusDataSource, Map<String, String> params, List<EcommerceItem> ecommerceItems, List<EcommerceComponent> ecommerceComponents) {
        Intrinsics.d(hitMatchId, "hitMatchId");
        Intrinsics.d(eventAction, "eventAction");
        Intrinsics.d(perseusDataSource, "perseusDataSource");
        Intrinsics.d(params, "params");
        return new PerseusEvent(hitMatchId, eventAction, perseusDataSource, params, ecommerceItems, ecommerceComponents);
    }

    public final PerseusEvent deepCopy() {
        ArrayList arrayList;
        ArrayList arrayList2;
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        Map y6 = y.y(this.params);
        List<EcommerceItem> list = this.ecommerceItems;
        if (list != null) {
            List<EcommerceItem> list2 = list;
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
            ArrayList arrayList3 = new ArrayList(collectionSizeOrDefault2);
            for (EcommerceItem ecommerceItem : list2) {
                List<CustomField> customFields = ecommerceItem.getCustomFields();
                arrayList3.add(EcommerceItem.copy$default(ecommerceItem, null, null, null, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, null, customFields != null ? CollectionsKt.G0(customFields) : null, 63, null));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        List<EcommerceComponent> list3 = this.ecommerceComponents;
        if (list3 != null) {
            List<EcommerceComponent> list4 = list3;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10);
            ArrayList arrayList4 = new ArrayList(collectionSizeOrDefault);
            for (EcommerceComponent ecommerceComponent : list4) {
                List<CustomField> customFields2 = ecommerceComponent.getCustomFields();
                arrayList4.add(EcommerceComponent.copy$default(ecommerceComponent, null, null, null, null, customFields2 != null ? CollectionsKt.G0(customFields2) : null, 15, null));
            }
            arrayList2 = arrayList4;
        } else {
            arrayList2 = null;
        }
        return copy$default(this, null, null, null, y6, arrayList, arrayList2, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PerseusEvent)) {
            return false;
        }
        PerseusEvent perseusEvent = (PerseusEvent) other;
        return Intrinsics.areEqual(this.hitMatchId, perseusEvent.hitMatchId) && Intrinsics.areEqual(this.eventAction, perseusEvent.eventAction) && Intrinsics.areEqual(this.perseusDataSource, perseusEvent.perseusDataSource) && Intrinsics.areEqual(this.params, perseusEvent.params) && Intrinsics.areEqual(this.ecommerceItems, perseusEvent.ecommerceItems) && Intrinsics.areEqual(this.ecommerceComponents, perseusEvent.ecommerceComponents);
    }

    public final List<EcommerceComponent> getEcommerceComponents() {
        return this.ecommerceComponents;
    }

    public final List<EcommerceItem> getEcommerceItems() {
        return this.ecommerceItems;
    }

    public final String getEventAction() {
        return this.eventAction;
    }

    public final Identifier getHitMatchId() {
        return this.hitMatchId;
    }

    public final Map<String, String> getParams() {
        return this.params;
    }

    public final String getPerseusDataSource() {
        return this.perseusDataSource;
    }

    public int hashCode() {
        int j10 = AbstractC3533l.j(C.e(C.e(this.hitMatchId.hashCode() * 31, 31, this.eventAction), 31, this.perseusDataSource), 31, this.params);
        List<EcommerceItem> list = this.ecommerceItems;
        int hashCode = (j10 + (list == null ? 0 : list.hashCode())) * 31;
        List<EcommerceComponent> list2 = this.ecommerceComponents;
        return hashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setEcommerceComponents(List<EcommerceComponent> list) {
        this.ecommerceComponents = list;
    }

    public final void setEcommerceItems(List<EcommerceItem> list) {
        this.ecommerceItems = list;
    }

    public final void setParams(Map<String, String> map) {
        Intrinsics.d(map, "<set-?>");
        this.params = map;
    }

    public String toString() {
        return "PerseusEvent(hitMatchId=" + this.hitMatchId + ", eventAction=" + this.eventAction + ", perseusDataSource=" + this.perseusDataSource + ", params=" + this.params + ", ecommerceItems=" + this.ecommerceItems + ", ecommerceComponents=" + this.ecommerceComponents + ")";
    }

    public final void appending(Map<String, String> eventVariables) {
        Intrinsics.d(eventVariables, "eventVariables");
        LinkedHashMap A9 = y.A(this.params);
        A9.putAll(eventVariables);
        this.params = A9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PerseusEvent(Identifier identifier, String str, String str2, Map map, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new Identifier(null, 1, 0 == true ? 1 : 0) : identifier, str, (i10 & 4) != 0 ? "client" : str2, map, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? null : list2);
    }
}
