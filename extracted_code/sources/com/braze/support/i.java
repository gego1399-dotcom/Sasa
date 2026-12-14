package com.braze.support;

import Rh.C;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class i implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25340a;

    public i(String str) {
        this.f25340a = str;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return C.p("Failed to create valid enum from string: ", this.f25340a);
    }
}
