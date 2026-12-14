package com.braze.models.response;

import com.braze.support.p;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.communication.d f24889a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f24890b;

    public a(com.braze.requests.n request, com.braze.communication.d connectionResult) {
        Intrinsics.d(request, "request");
        Intrinsics.d(connectionResult, "connectionResult");
        this.f24889a = connectionResult;
        String str = (String) connectionResult.f24314b.get("retry-after");
        this.f24890b = str != null ? p.a(str) : null;
    }
}
