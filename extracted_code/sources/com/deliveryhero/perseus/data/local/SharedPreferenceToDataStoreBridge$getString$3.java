package com.deliveryhero.perseus.data.local;

import Bj.h;
import Cj.e;
import Cj.i;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$3", f = "SharedPreferenceToDataStoreBridge.kt", l = {BuildConfig.TARGET_SDK_VERSION}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class SharedPreferenceToDataStoreBridge$getString$3 extends i implements Function1<Continuation<? super String>, Object> {
    final /* synthetic */ String $key;
    final /* synthetic */ String $spValue;
    int label;
    final /* synthetic */ SharedPreferenceToDataStoreBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferenceToDataStoreBridge$getString$3(SharedPreferenceToDataStoreBridge sharedPreferenceToDataStoreBridge, String str, String str2, Continuation<? super SharedPreferenceToDataStoreBridge$getString$3> continuation) {
        super(1, continuation);
        this.this$0 = sharedPreferenceToDataStoreBridge;
        this.$key = str;
        this.$spValue = str2;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SharedPreferenceToDataStoreBridge$getString$3(this.this$0, this.$key, this.$spValue, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        UnencryptedSharedPreferencesLocalStorage unencryptedSharedPreferencesLocalStorage;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        unencryptedSharedPreferencesLocalStorage = this.this$0.dataStore;
        String str = this.$key;
        String str2 = this.$spValue;
        this.label = 1;
        Object stringOrPut = unencryptedSharedPreferencesLocalStorage.getStringOrPut(str, str2, this);
        return stringOrPut == coroutine_suspended ? coroutine_suspended : stringOrPut;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super String> continuation) {
        return ((SharedPreferenceToDataStoreBridge$getString$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
