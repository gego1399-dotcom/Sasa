package com.deliveryhero.perseus.data.local.db.entity;

import A.AbstractC0032a;
import Rh.C;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J^\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0005HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceItem;", "", "itemId", "", "itemPosition", "", "itemName", "unitPrice", "", "quantity", "shopId", "customFields", "", "Lcom/deliveryhero/perseus/data/local/db/entity/CustomField;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;FFLjava/lang/String;Ljava/util/List;)V", "getItemId", "()Ljava/lang/String;", "getItemPosition", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getItemName", "getUnitPrice", "()F", "getQuantity", "getShopId", "getCustomFields", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;FFLjava/lang/String;Ljava/util/List;)Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceItem;", "equals", "", "other", "hashCode", "toString", "perseus.types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class EcommerceItem {
    private final List<CustomField> customFields;
    private final String itemId;
    private final String itemName;
    private final Integer itemPosition;
    private final float quantity;
    private final String shopId;
    private final float unitPrice;

    public EcommerceItem(String itemId, Integer num, String itemName, float f6, float f10, String shopId, List<CustomField> list) {
        Intrinsics.d(itemId, "itemId");
        Intrinsics.d(itemName, "itemName");
        Intrinsics.d(shopId, "shopId");
        this.itemId = itemId;
        this.itemPosition = num;
        this.itemName = itemName;
        this.unitPrice = f6;
        this.quantity = f10;
        this.shopId = shopId;
        this.customFields = list;
    }

    public static /* synthetic */ EcommerceItem copy$default(EcommerceItem ecommerceItem, String str, Integer num, String str2, float f6, float f10, String str3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ecommerceItem.itemId;
        }
        if ((i10 & 2) != 0) {
            num = ecommerceItem.itemPosition;
        }
        if ((i10 & 4) != 0) {
            str2 = ecommerceItem.itemName;
        }
        if ((i10 & 8) != 0) {
            f6 = ecommerceItem.unitPrice;
        }
        if ((i10 & 16) != 0) {
            f10 = ecommerceItem.quantity;
        }
        if ((i10 & 32) != 0) {
            str3 = ecommerceItem.shopId;
        }
        if ((i10 & 64) != 0) {
            list = ecommerceItem.customFields;
        }
        String str4 = str3;
        List list2 = list;
        float f11 = f10;
        String str5 = str2;
        return ecommerceItem.copy(str, num, str5, f6, f11, str4, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getItemPosition() {
        return this.itemPosition;
    }

    /* renamed from: component3, reason: from getter */
    public final String getItemName() {
        return this.itemName;
    }

    /* renamed from: component4, reason: from getter */
    public final float getUnitPrice() {
        return this.unitPrice;
    }

    /* renamed from: component5, reason: from getter */
    public final float getQuantity() {
        return this.quantity;
    }

    /* renamed from: component6, reason: from getter */
    public final String getShopId() {
        return this.shopId;
    }

    public final List<CustomField> component7() {
        return this.customFields;
    }

    public final EcommerceItem copy(String itemId, Integer itemPosition, String itemName, float unitPrice, float quantity, String shopId, List<CustomField> customFields) {
        Intrinsics.d(itemId, "itemId");
        Intrinsics.d(itemName, "itemName");
        Intrinsics.d(shopId, "shopId");
        return new EcommerceItem(itemId, itemPosition, itemName, unitPrice, quantity, shopId, customFields);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EcommerceItem)) {
            return false;
        }
        EcommerceItem ecommerceItem = (EcommerceItem) other;
        return Intrinsics.areEqual(this.itemId, ecommerceItem.itemId) && Intrinsics.areEqual(this.itemPosition, ecommerceItem.itemPosition) && Intrinsics.areEqual(this.itemName, ecommerceItem.itemName) && Float.compare(this.unitPrice, ecommerceItem.unitPrice) == 0 && Float.compare(this.quantity, ecommerceItem.quantity) == 0 && Intrinsics.areEqual(this.shopId, ecommerceItem.shopId) && Intrinsics.areEqual(this.customFields, ecommerceItem.customFields);
    }

    public final List<CustomField> getCustomFields() {
        return this.customFields;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemName() {
        return this.itemName;
    }

    public final Integer getItemPosition() {
        return this.itemPosition;
    }

    public final float getQuantity() {
        return this.quantity;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final float getUnitPrice() {
        return this.unitPrice;
    }

    public int hashCode() {
        int hashCode = this.itemId.hashCode() * 31;
        Integer num = this.itemPosition;
        int e10 = C.e(AbstractC0032a.c(this.quantity, AbstractC0032a.c(this.unitPrice, C.e((hashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.itemName), 31), 31), 31, this.shopId);
        List<CustomField> list = this.customFields;
        return e10 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "EcommerceItem(itemId=" + this.itemId + ", itemPosition=" + this.itemPosition + ", itemName=" + this.itemName + ", unitPrice=" + this.unitPrice + ", quantity=" + this.quantity + ", shopId=" + this.shopId + ", customFields=" + this.customFields + ")";
    }
}
