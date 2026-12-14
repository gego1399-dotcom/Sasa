package com.braze.events.internal;

import A.B;
import Rh.C;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f24521a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24522b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24523c;

    public h(String mite, String host, String auth) {
        Intrinsics.d(mite, "mite");
        Intrinsics.d(host, "host");
        Intrinsics.d(auth, "auth");
        this.f24521a = mite;
        this.f24522b = host;
        this.f24523c = auth;
    }

    public final String a() {
        return this.f24522b;
    }

    public final String b() {
        return this.f24521a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f24521a, hVar.f24521a) && Intrinsics.areEqual(this.f24522b, hVar.f24522b) && Intrinsics.areEqual(this.f24523c, hVar.f24523c);
    }

    public final int hashCode() {
        return this.f24523c.hashCode() + C.e(this.f24521a.hashCode() * 31, 31, this.f24522b);
    }

    public final String toString() {
        String str = this.f24521a;
        String str2 = this.f24522b;
        return B.q(j0.f.p("DustConfigReceivedEvent(mite=", str, ", host=", str2, ", auth="), this.f24523c, ")");
    }
}
