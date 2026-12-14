package com.deliveryhero.perseus.data.local;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage", f = "UnencryptedSharedPreferencesLocalStorage.kt", l = {116}, m = "getFloat", v = 1)
/* loaded from: classes3.dex */
public final class UnencryptedSharedPreferencesLocalStorage$getFloat$1 extends c {
    float F$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UnencryptedSharedPreferencesLocalStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnencryptedSharedPreferencesLocalStorage$getFloat$1(UnencryptedSharedPreferencesLocalStorage unencryptedSharedPreferencesLocalStorage, Continuation<? super UnencryptedSharedPreferencesLocalStorage$getFloat$1> continuation) {
        super(continuation);
        this.this$0 = unencryptedSharedPreferencesLocalStorage;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        return this.this$0.getFloat(null, BitmapDescriptorFactory.HUE_RED, this);
    }
}
