package com.deliveryhero.perseus.data.local;

import Bj.h;
import Cj.e;
import Cj.i;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getInt$3", f = "SharedPreferenceToDataStoreBridge.kt", l = {81}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class SharedPreferenceToDataStoreBridge$getInt$3 extends i implements Function1<Continuation<? super Integer>, Object> {
    final /* synthetic */ int $defaultValue;
    final /* synthetic */ String $key;
    int I$0;
    int label;
    final /* synthetic */ SharedPreferenceToDataStoreBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferenceToDataStoreBridge$getInt$3(SharedPreferenceToDataStoreBridge sharedPreferenceToDataStoreBridge, String str, int i10, Continuation<? super SharedPreferenceToDataStoreBridge$getInt$3> continuation) {
        super(1, continuation);
        this.this$0 = sharedPreferenceToDataStoreBridge;
        this.$key = str;
        this.$defaultValue = i10;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SharedPreferenceToDataStoreBridge$getInt$3(this.this$0, this.$key, this.$defaultValue, continuation);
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
        int i11 = sharedPreferencesLocalStorage.getInt(this.$key, this.$defaultValue);
        unencryptedSharedPreferencesLocalStorage = this.this$0.dataStore;
        String str = this.$key;
        this.I$0 = i11;
        this.label = 1;
        Object intOrPut = unencryptedSharedPreferencesLocalStorage.getIntOrPut(str, i11, this);
        return intOrPut == coroutine_suspended ? coroutine_suspended : intOrPut;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Integer> continuation) {
        return ((SharedPreferenceToDataStoreBridge$getInt$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
