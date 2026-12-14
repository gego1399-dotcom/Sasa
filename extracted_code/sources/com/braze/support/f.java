package com.braze.support;

import A.B;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class f implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25338a;

    public f(String str) {
        this.f25338a = str;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return B.m("Failed to parse JSON list: '", this.f25338a, "'");
    }
}
