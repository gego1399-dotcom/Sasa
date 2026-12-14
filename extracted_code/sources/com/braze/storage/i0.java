package com.braze.storage;

import A.B;
import com.braze.enums.DataStoreKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class i0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataStoreKey f25194a;

    public i0(DataStoreKey dataStoreKey) {
        this.f25194a = dataStoreKey;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return B.m("Key ", this.f25194a.getKey(), " is not a LIST type. Returning empty list.");
    }
}
