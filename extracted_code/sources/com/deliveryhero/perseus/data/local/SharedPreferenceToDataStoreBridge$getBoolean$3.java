package com.deliveryhero.perseus.data.local;

import Bj.h;
import Cj.e;
import Cj.i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$3", f = "SharedPreferenceToDataStoreBridge.kt", l = {52}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class SharedPreferenceToDataStoreBridge$getBoolean$3 extends i implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $key;
    boolean Z$0;
    int label;
    final /* synthetic */ SharedPreferenceToDataStoreBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferenceToDataStoreBridge$getBoolean$3(SharedPreferenceToDataStoreBridge sharedPreferenceToDataStoreBridge, String str, Continuation<? super SharedPreferenceToDataStoreBridge$getBoolean$3> continuation) {
        super(1, continuation);
        this.this$0 = sharedPreferenceToDataStoreBridge;
        this.$key = str;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SharedPreferenceToDataStoreBridge$getBoolean$3(this.this$0, this.$key, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        SharedPreferencesLocalStorage sharedPreferencesLocalStorage;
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
        sharedPreferencesLocalStorage = this.this$0.sharedPreference;
        boolean z5 = sharedPreferencesLocalStorage.getBoolean(this.$key);
        unencryptedSharedPreferencesLocalStorage = this.this$0.dataStore;
        String str = this.$key;
        this.Z$0 = z5;
        this.label = 1;
        Object booleanOrPut = unencryptedSharedPreferencesLocalStorage.getBooleanOrPut(str, z5, this);
        return booleanOrPut == coroutine_suspended ? coroutine_suspended : booleanOrPut;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((SharedPreferenceToDataStoreBridge$getBoolean$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
