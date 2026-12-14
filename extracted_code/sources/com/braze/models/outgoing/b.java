package com.braze.models.outgoing;

import com.braze.models.IPutIntoJson;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b implements IPutIntoJson {

    /* renamed from: a, reason: collision with root package name */
    public final String f24848a;

    public b(String apiKey) {
        Intrinsics.d(apiKey, "apiKey");
        this.f24848a = apiKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.areEqual(this.f24848a, ((b) obj).f24848a);
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final Object getJsonObject() {
        return this.f24848a;
    }

    public final int hashCode() {
        return this.f24848a.hashCode();
    }

    public final String toString() {
        return this.f24848a;
    }
}
