package com.checkout.risk;

import com.huawei.hms.flutter.map.constants.Param;
import g0.AbstractC3328c;
import h1.AbstractC3533l;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f26614a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f26615b;

    /* renamed from: c, reason: collision with root package name */
    public final Date f26616c;

    /* renamed from: d, reason: collision with root package name */
    public final String f26617d;

    public l(int i10, String typeIdentifier, LinkedHashMap linkedHashMap) {
        Date date = new Date();
        AbstractC3533l.p(i10, "monitoringLevel");
        Intrinsics.d(typeIdentifier, "typeIdentifier");
        this.f26614a = i10;
        this.f26615b = linkedHashMap;
        this.f26616c = date;
        this.f26617d = typeIdentifier;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f26614a == lVar.f26614a && Intrinsics.areEqual(this.f26615b, lVar.f26615b) && Intrinsics.areEqual(this.f26616c, lVar.f26616c) && Intrinsics.areEqual(this.f26617d, lVar.f26617d);
    }

    public final int hashCode() {
        return this.f26617d.hashCode() + ((this.f26616c.hashCode() + AbstractC3533l.j(AbstractC3328c.d(this.f26614a) * 31, 31, this.f26615b)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LoggingEvent(monitoringLevel=");
        int i10 = this.f26614a;
        sb2.append(i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "null" : "DEBUG" : "INFO" : "WARN" : Param.ERROR);
        sb2.append(", properties=");
        sb2.append(this.f26615b);
        sb2.append(", time=");
        sb2.append(this.f26616c);
        sb2.append(", typeIdentifier=");
        return Rh.C.s(sb2, this.f26617d, ')');
    }
}
