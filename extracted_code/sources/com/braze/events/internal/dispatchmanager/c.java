package com.braze.events.internal.dispatchmanager;

import A.B;
import com.braze.models.q;
import com.braze.requests.n;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final a f24509e = new a();

    /* renamed from: a, reason: collision with root package name */
    public final b f24510a;

    /* renamed from: b, reason: collision with root package name */
    public final List f24511b;

    /* renamed from: c, reason: collision with root package name */
    public final q f24512c;

    /* renamed from: d, reason: collision with root package name */
    public final n f24513d;

    public c(b commandType, List brazeEvents, q qVar, com.braze.requests.b bVar, int i10) {
        brazeEvents = (i10 & 2) != 0 ? CollectionsKt.emptyList() : brazeEvents;
        qVar = (i10 & 4) != 0 ? null : qVar;
        bVar = (i10 & 8) != 0 ? null : bVar;
        Intrinsics.d(commandType, "commandType");
        Intrinsics.d(brazeEvents, "brazeEvents");
        this.f24510a = commandType;
        this.f24511b = brazeEvents;
        this.f24512c = qVar;
        this.f24513d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f24510a == cVar.f24510a && Intrinsics.areEqual(this.f24511b, cVar.f24511b) && Intrinsics.areEqual(this.f24512c, cVar.f24512c) && Intrinsics.areEqual(this.f24513d, cVar.f24513d);
    }

    public final int hashCode() {
        int g8 = B.g(this.f24510a.hashCode() * 31, 31, this.f24511b);
        q qVar = this.f24512c;
        int hashCode = (g8 + (qVar == null ? 0 : qVar.f24887a.hashCode())) * 31;
        n nVar = this.f24513d;
        return hashCode + (nVar != null ? nVar.hashCode() : 0);
    }

    public final String toString() {
        return "DispatchCommandEvent(commandType=" + this.f24510a + ", brazeEvents=" + this.f24511b + ", sessionId=" + this.f24512c + ", brazeRequest=" + this.f24513d + ")";
    }
}
