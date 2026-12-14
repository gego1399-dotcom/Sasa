package v8;

import com.checkout.components.insight.data.dto.EventData$ProductEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: v8.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5031c implements u8.h {

    /* renamed from: a, reason: collision with root package name */
    public final EventData$ProductEvent f56668a;

    public C5031c(EventData$ProductEvent eventData$ProductEvent) {
        this.f56668a = eventData$ProductEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5031c) && Intrinsics.areEqual(this.f56668a, ((C5031c) obj).f56668a);
    }

    public final int hashCode() {
        return this.f56668a.hashCode();
    }

    public final String toString() {
        return "Submit(event=" + this.f56668a + ")";
    }
}
