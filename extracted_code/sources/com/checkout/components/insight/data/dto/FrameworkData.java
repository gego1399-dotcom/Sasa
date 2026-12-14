package com.checkout.components.insight.data.dto;

import Ig.InterfaceC0532s;
import j0.f;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4630b;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/checkout/components/insight/data/dto/FrameworkData;", "", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FrameworkData {

    /* renamed from: a, reason: collision with root package name */
    public final String f25943a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25944b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f25945c;

    public FrameworkData(String name, String version, Map map) {
        Intrinsics.d(name, "name");
        Intrinsics.d(version, "version");
        this.f25943a = name;
        this.f25944b = version;
        this.f25945c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameworkData)) {
            return false;
        }
        FrameworkData frameworkData = (FrameworkData) obj;
        return Intrinsics.areEqual(this.f25943a, frameworkData.f25943a) && Intrinsics.areEqual(this.f25944b, frameworkData.f25944b) && Intrinsics.areEqual(this.f25945c, frameworkData.f25945c);
    }

    public final int hashCode() {
        int c2 = AbstractC4630b.c(this.f25944b, this.f25943a.hashCode() * 31);
        Map map = this.f25945c;
        return c2 + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder p10 = f.p("FrameworkData(name=", this.f25943a, ", version=", this.f25944b, ", details=");
        p10.append(this.f25945c);
        p10.append(")");
        return p10.toString();
    }

    public /* synthetic */ FrameworkData(String str, String str2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : map);
    }
}
