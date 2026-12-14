package com.braze.storage;

import A.B;
import com.braze.enums.DataStoreKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class l0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataStoreKey f25212a;

    public l0(DataStoreKey dataStoreKey) {
        this.f25212a = dataStoreKey;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return B.m("Key ", this.f25212a.getKey(), " is not a MAP type. Returning empty map.");
    }
}
