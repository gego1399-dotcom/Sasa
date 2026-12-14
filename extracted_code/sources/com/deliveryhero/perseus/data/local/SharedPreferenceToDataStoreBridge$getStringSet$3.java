package com.deliveryhero.perseus.data.local;

import Bj.h;
import Cj.e;
import Cj.i;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getStringSet$3", f = "SharedPreferenceToDataStoreBridge.kt", l = {71}, m = "invokeSuspend", v = 1)
/* loaded from: classes3.dex */
public final class SharedPreferenceToDataStoreBridge$getStringSet$3 extends i implements Function1<Continuation<? super Set<? extends String>>, Object> {
    final /* synthetic */ String $key;
    final /* synthetic */ Set<String> $spValue;
    int label;
    final /* synthetic */ SharedPreferenceToDataStoreBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferenceToDataStoreBridge$getStringSet$3(SharedPreferenceToDataStoreBridge sharedPreferenceToDataStoreBridge, String str, Set<String> set, Continuation<? super SharedPreferenceToDataStoreBridge$getStringSet$3> continuation) {
        super(1, continuation);
        this.this$0 = sharedPreferenceToDataStoreBridge;
        this.$key = str;
        this.$spValue = set;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SharedPreferenceToDataStoreBridge$getStringSet$3(this.this$0, this.$key, this.$spValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Set<? extends String>> continuation) {
        return invoke2((Continuation<? super Set<String>>) continuation);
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
        Set<String> set = this.$spValue;
        this.label = 1;
        Object stringSetOrPut = unencryptedSharedPreferencesLocalStorage.getStringSetOrPut(str, set, this);
        return stringSetOrPut == coroutine_suspended ? coroutine_suspended : stringSetOrPut;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super Set<String>> continuation) {
        return ((SharedPreferenceToDataStoreBridge$getStringSet$3) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
