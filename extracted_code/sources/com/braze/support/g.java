package com.braze.support;

import A.B;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class g implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25339a;

    public g(String str) {
        this.f25339a = str;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return B.m("Failed to parse JSON map: '", this.f25339a, "'");
    }
}
