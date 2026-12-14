package com.deliveryhero.perseus.data.local;

import Bj.h;
import Cj.e;
import Cj.i;
import com.google.android.gms.location.LocationRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getFloat$3", f = "SharedPreferenceToDataStoreBridge.kt", l = {LocationRequest.PRIORITY_NO_POWER}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class SharedPreferenceToDataStoreBridge$getFloat$3 extends i implements Function1<Continuation<? super Float>, Object> {
    final /* synthetic */ float $defaultValue;
    final /* synthetic */ String $key;
    float F$0;
    int label;
    final /* synthetic */ SharedPreferenceToDataStoreBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferenceToDataStoreBridge$getFloat$3(SharedPreferenceToDataStoreBridge sharedPreferenceToDataStoreBridge, String str, float f6, Continuation<? super SharedPreferenceToDataStoreBridge$getFloat$3> continuation) {
        super(1, continuation);
        this.this$0 = sharedPreferenceToDataStoreBridge;
        this.$key = str;
        this.$defaultValue = f6;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SharedPreferenceToDataStoreBridge$getFloat$3(this.this$0, this.$key, this.$defaultValue, continuation);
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
        float f6 = sharedPreferencesLocalStorage.getFloat(this.$key, this.$defaultValue);
        unencryptedSharedPreferencesLocalStorage = this.this$0.dataStore;
        String str = this.$key;
        this.F$0 = f6;
        this.label = 1;
        Object floatOrPut = unencryptedSharedPreferencesLocalStorage.getFloatOrPut(str, f6, this);
        return floatOrPut == coroutine_suspended ? coroutine_suspended : floatOrPut;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Float> continuation) {
        return ((SharedPreferenceToDataStoreBridge$getFloat$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
