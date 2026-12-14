package com.deliveryhero.perseus.data.local.db.entity;

import Rh.C;
import io.sentry.protocol.User;
import j0.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JL\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0006HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceComponent;", "", "type", "", User.JsonKeys.ID, "index", "", "name", "customFields", "", "Lcom/deliveryhero/perseus/data/local/db/entity/CustomField;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getId", "getIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getName", "getCustomFields", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceComponent;", "equals", "", "other", "hashCode", "toString", "perseus.types_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class EcommerceComponent {
    private final List<CustomField> customFields;
    private final String id;
    private final Integer index;
    private final String name;
    private final String type;

    public EcommerceComponent(String type, String str, Integer num, String name, List<CustomField> list) {
        Intrinsics.d(type, "type");
        Intrinsics.d(name, "name");
        this.type = type;
        this.id = str;
        this.index = num;
        this.name = name;
        this.customFields = list;
    }

    public static /* synthetic */ EcommerceComponent copy$default(EcommerceComponent ecommerceComponent, String str, String str2, Integer num, String str3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = ecommerceComponent.type;
        }
        if ((i10 & 2) != 0) {
            str2 = ecommerceComponent.id;
        }
        if ((i10 & 4) != 0) {
            num = ecommerceComponent.index;
        }
        if ((i10 & 8) != 0) {
            str3 = ecommerceComponent.name;
        }
        if ((i10 & 16) != 0) {
            list = ecommerceComponent.customFields;
        }
        List list2 = list;
        Integer num2 = num;
        return ecommerceComponent.copy(str, str2, num2, str3, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    /* renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<CustomField> component5() {
        return this.customFields;
    }

    public final EcommerceComponent copy(String type, String id2, Integer index, String name, List<CustomField> customFields) {
        Intrinsics.d(type, "type");
        Intrinsics.d(name, "name");
        return new EcommerceComponent(type, id2, index, name, customFields);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EcommerceComponent)) {
            return false;
        }
        EcommerceComponent ecommerceComponent = (EcommerceComponent) other;
        return Intrinsics.areEqual(this.type, ecommerceComponent.type) && Intrinsics.areEqual(this.id, ecommerceComponent.id) && Intrinsics.areEqual(this.index, ecommerceComponent.index) && Intrinsics.areEqual(this.name, ecommerceComponent.name) && Intrinsics.areEqual(this.customFields, ecommerceComponent.customFields);
    }

    public final List<CustomField> getCustomFields() {
        return this.customFields;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        String str = this.id;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.index;
        int e10 = C.e((hashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.name);
        List<CustomField> list = this.customFields;
        return e10 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.type;
        String str2 = this.id;
        Integer num = this.index;
        String str3 = this.name;
        List<CustomField> list = this.customFields;
        StringBuilder p10 = f.p("EcommerceComponent(type=", str, ", id=", str2, ", index=");
        p10.append(num);
        p10.append(", name=");
        p10.append(str3);
        p10.append(", customFields=");
        p10.append(list);
        p10.append(")");
        return p10.toString();
    }
}
