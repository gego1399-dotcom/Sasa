package com.deliveryhero.perseus.core.config;

import com.deliveryhero.perseus.Consent;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.constants.InfrastructureType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H&¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005H¦@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u001a\u0010\u0018J\u0018\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u001c\u0010\u0018J\u0018\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u001e\u0010\u0018J\u0018\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u0015H¦@¢\u0006\u0004\b \u0010\u0018J\u0018\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u0002H¦@¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010$H¦@¢\u0006\u0004\b&\u0010'J\u0018\u0010(\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H¦@¢\u0006\u0004\b(\u0010)J\u0018\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020*H¦@¢\u0006\u0004\b,\u0010-J\u0018\u0010/\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u0002H¦@¢\u0006\u0004\b/\u0010#J\u0018\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020\bH¦@¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\bH¦@¢\u0006\u0004\b3\u0010\u0014J\u0018\u00105\u001a\u00020\f2\u0006\u00104\u001a\u00020\u0015H¦@¢\u0006\u0004\b5\u0010\u0018J\u0018\u00108\u001a\u00020\f2\u0006\u00107\u001a\u000206H¦@¢\u0006\u0004\b8\u00109¨\u0006:À\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/core/config/PerseusConfigProvider;", "", "", "isConfigurationInitialized", "()Z", "Lcom/deliveryhero/perseus/PerseusParamsConfig;", "getConfigOrNull", "()Lcom/deliveryhero/perseus/PerseusParamsConfig;", "", "getRetentionTimeSync", "()J", "config", "", "updateConfigSync", "(Lcom/deliveryhero/perseus/PerseusParamsConfig;)V", "Lkotlin/Function1;", "update", "mutateConfigSync", "(Lkotlin/jvm/functions/Function1;)V", "getConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "userId", "setUserId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countryCode", "setCountryCode", "adjustId", "setAdjustId", "advertisingId", "setAdvertisingId", "globalEntityId", "setGlobalEntityId", "debounceSessionLocalStorage", "setDebounceSessionLocalStorage", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/perseus/Consent;", "consent", "setConsent", "(Lcom/deliveryhero/perseus/Consent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateConfig", "(Lcom/deliveryhero/perseus/PerseusParamsConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "batchSize", "setBatchSize", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "debuggable", "setDebuggable", "retentionTime", "setRetentionTime", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRetentionTime", "firebaseInstanceId", "setFirebaseInstanceId", "Lcom/deliveryhero/perseus/constants/InfrastructureType;", "infrastructureType", "setInfrastructureType", "(Lcom/deliveryhero/perseus/constants/InfrastructureType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface PerseusConfigProvider {
    Object getConfig(Continuation<? super PerseusParamsConfig> continuation);

    PerseusParamsConfig getConfigOrNull();

    Object getRetentionTime(Continuation<? super Long> continuation);

    long getRetentionTimeSync();

    boolean isConfigurationInitialized();

    void mutateConfigSync(Function1<? super PerseusParamsConfig, Unit> update);

    Object setAdjustId(String str, Continuation<? super Unit> continuation);

    Object setAdvertisingId(String str, Continuation<? super Unit> continuation);

    Object setBatchSize(int i10, Continuation<? super Unit> continuation);

    Object setConsent(Consent consent, Continuation<? super Unit> continuation);

    Object setCountryCode(String str, Continuation<? super Unit> continuation);

    Object setDebounceSessionLocalStorage(boolean z5, Continuation<? super Unit> continuation);

    Object setDebuggable(boolean z5, Continuation<? super Unit> continuation);

    Object setFirebaseInstanceId(String str, Continuation<? super Unit> continuation);

    Object setGlobalEntityId(String str, Continuation<? super Unit> continuation);

    Object setInfrastructureType(InfrastructureType infrastructureType, Continuation<? super Unit> continuation);

    Object setRetentionTime(long j10, Continuation<? super Unit> continuation);

    Object setUserId(String str, Continuation<? super Unit> continuation);

    Object updateConfig(PerseusParamsConfig perseusParamsConfig, Continuation<? super Unit> continuation);

    void updateConfigSync(PerseusParamsConfig config);
}
