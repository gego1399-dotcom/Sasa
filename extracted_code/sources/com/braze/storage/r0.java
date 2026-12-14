package com.braze.storage;

import A.B;
import com.braze.enums.DataStoreKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class r0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataStoreKey f25263a;

    public r0(DataStoreKey dataStoreKey) {
        this.f25263a = dataStoreKey;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return B.B("Key ", this.f25263a.getKey(), " is not a MAP type. Cannot write key:", this.f25263a.getKey());
    }
}
