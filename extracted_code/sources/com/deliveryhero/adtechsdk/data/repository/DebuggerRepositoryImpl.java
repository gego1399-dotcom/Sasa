package com.deliveryhero.adtechsdk.data.repository;

import com.deliveryhero.adtechsdk.data.data_source.DebuggerDataSource;
import com.deliveryhero.adtechsdk.data.extension.ResultExtensionsKt;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.DebuggerMessage;
import com.deliveryhero.adtechsdk.domain.repository.DebuggerRepository;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/repository/DebuggerRepositoryImpl;", "Lcom/deliveryhero/adtechsdk/domain/repository/DebuggerRepository;", "debuggerDataSource", "Lcom/deliveryhero/adtechsdk/data/data_source/DebuggerDataSource;", "<init>", "(Lcom/deliveryhero/adtechsdk/data/data_source/DebuggerDataSource;)V", "sendMessage", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "", "message", "Lcom/deliveryhero/adtechsdk/domain/model/DebuggerMessage;", "settings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "(Lcom/deliveryhero/adtechsdk/domain/model/DebuggerMessage;Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DebuggerRepositoryImpl implements DebuggerRepository {
    private final DebuggerDataSource debuggerDataSource;

    public DebuggerRepositoryImpl(DebuggerDataSource debuggerDataSource) {
        Intrinsics.d(debuggerDataSource, "debuggerDataSource");
        this.debuggerDataSource = debuggerDataSource;
    }

    @Override // com.deliveryhero.adtechsdk.domain.repository.DebuggerRepository
    public Object sendMessage(DebuggerMessage debuggerMessage, AdtechSDKSettings adtechSDKSettings, Continuation<? super AdtechResult<Unit>> continuation) {
        return !adtechSDKSettings.isDebuggerEnabled() ? new AdtechResult.Success(Unit.INSTANCE) : ResultExtensionsKt.awaitResult(new DebuggerRepositoryImpl$sendMessage$2(this, adtechSDKSettings, debuggerMessage, null), continuation);
    }
}
