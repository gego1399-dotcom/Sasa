package com.braze.storage;

import Rh.C;
import com.braze.enums.DataStoreKey;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class j0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DataStoreKey f25201a;

    public j0(DataStoreKey dataStoreKey) {
        this.f25201a = dataStoreKey;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return C.p("Failed to read list from DataStore for key: ", this.f25201a.getKey());
    }
}
