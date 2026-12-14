package com.checkout.components.insight.data.dto;

import Ig.InterfaceC0532s;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/checkout/components/insight/data/dto/Events;", "", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Events {

    /* renamed from: a, reason: collision with root package name */
    public final List f25941a;

    public Events(List list) {
        this.f25941a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Events) && Intrinsics.areEqual(this.f25941a, ((Events) obj).f25941a);
    }

    public final int hashCode() {
        return this.f25941a.hashCode();
    }

    public final String toString() {
        return "Events(data=" + this.f25941a + ")";
    }
}
