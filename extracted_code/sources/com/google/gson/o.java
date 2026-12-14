package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Set;

/* loaded from: classes3.dex */
public final class o extends l {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedTreeMap f33343a = new LinkedTreeMap(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof o) && ((o) obj).f33343a.equals(this.f33343a);
        }
        return true;
    }

    public final void f(String str, l lVar) {
        this.f33343a.put(str, lVar);
    }

    public final int hashCode() {
        return this.f33343a.hashCode();
    }

    public final Set n() {
        return this.f33343a.entrySet();
    }
}
