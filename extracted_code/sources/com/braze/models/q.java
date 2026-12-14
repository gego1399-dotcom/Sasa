package com.braze.models;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class q implements IPutIntoJson {

    /* renamed from: a, reason: collision with root package name */
    public final UUID f24887a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24888b;

    public q(UUID sessionIdUuid) {
        Intrinsics.d(sessionIdUuid, "sessionIdUuid");
        this.f24887a = sessionIdUuid;
        String uuid = sessionIdUuid.toString();
        Intrinsics.c(uuid, "toString(...)");
        this.f24888b = uuid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && Intrinsics.areEqual(this.f24887a, ((q) obj).f24887a);
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final Object getJsonObject() {
        return this.f24888b;
    }

    public final int hashCode() {
        return this.f24887a.hashCode();
    }

    public final String toString() {
        return this.f24888b;
    }
}
