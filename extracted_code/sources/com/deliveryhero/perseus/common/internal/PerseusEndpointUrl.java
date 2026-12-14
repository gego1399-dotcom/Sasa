package com.deliveryhero.perseus.common.internal;

import Gl.s;
import Gl.t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/deliveryhero/perseus/common/internal/PerseusEndpointUrl;", "", "<init>", "()V", "", "endpoint", "LGl/t;", "parse", "(Ljava/lang/String;)LGl/t;", "retrofitBaseUrl", "perseus.common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusEndpointUrl {
    public static final PerseusEndpointUrl INSTANCE = new PerseusEndpointUrl();

    private PerseusEndpointUrl() {
    }

    public final t parse(String endpoint) {
        Intrinsics.d(endpoint, "endpoint");
        String obj = StringsKt.g2(endpoint).toString();
        Intrinsics.d(obj, "<this>");
        s sVar = new s();
        sVar.c(null, obj);
        return sVar.a();
    }

    public final t retrofitBaseUrl(String endpoint) {
        Intrinsics.d(endpoint, "endpoint");
        s f6 = parse(endpoint).f();
        if (!p.m1("/", "/", false)) {
            throw new IllegalArgumentException("unexpected encodedPath: ".concat("/").toString());
        }
        f6.d(0, 1, "/");
        f6.f5978g = null;
        f6.f5979h = null;
        return f6.a();
    }
}
