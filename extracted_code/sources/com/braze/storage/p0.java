package com.braze.storage;

import A.B;
import com.braze.enums.DataStoreKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class p0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataStoreKey f25248a;

    public p0(DataStoreKey dataStoreKey) {
        this.f25248a = dataStoreKey;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return B.B("Key ", this.f25248a.getKey(), " is not a LIST type. Cannot write key:", this.f25248a.getKey());
    }
}
