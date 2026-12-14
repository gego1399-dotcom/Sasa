package com.deliveryhero.adtechsdk;

import android.view.View;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstruction;
import com.deliveryhero.adtechsdk.domain.model.FriendlyObstructionType;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementSession;
import com.deliveryhero.adtechsdk.domain.repository.LoggingRepository;
import com.deliveryhero.adtechsdk.domain.usecase.GetFriendlyObstructionsUseCase;
import com.deliveryhero.adtechsdk.infrastructure.util.ObservableCollection;
import com.huawei.hms.flutter.map.constants.Param;
import dl.Y;
import io.sentry.SentryEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010\u001fJ\r\u0010!\u001a\u00020\r¢\u0006\u0004\b!\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0011\u0010-\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/deliveryhero/adtechsdk/FriendlyObstructionsHandler;", "Lcom/deliveryhero/adtechsdk/infrastructure/util/ObservableCollection$OnCollectionChangedCallback;", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstruction;", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;", "session", "Lcom/deliveryhero/adtechsdk/domain/usecase/GetFriendlyObstructionsUseCase;", "getFriendlyObstructionsUseCase", "Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;", SentryEvent.JsonKeys.LOGGER, "<init>", "(Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;Lcom/deliveryhero/adtechsdk/domain/usecase/GetFriendlyObstructionsUseCase;Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;)V", "", "friendlyObstructions", "", "addGlobalFriendlyObstructions", "(Ljava/util/List;)V", "addAndListenGlobalFriendlyObstructions", "()V", "Landroid/view/View;", "friendlyObstruction", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", "type", "", Param.REASON, "addFriendlyObstruction", "(Landroid/view/View;Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;Ljava/lang/String;)V", "view", "removeFriendlyObstruction", "(Landroid/view/View;)V", "item", "onItemAdded", "(Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstruction;)V", "onItemRemoved", "dispose", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementSession;", "Lcom/deliveryhero/adtechsdk/domain/usecase/GetFriendlyObstructionsUseCase;", "Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;", "", "isDisposed", "Z", "Ldl/Y;", "friendlyObstructionsObserver", "Ldl/Y;", "getCreativeUuid", "()Ljava/lang/String;", "creativeUuid", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FriendlyObstructionsHandler implements ObservableCollection.OnCollectionChangedCallback<FriendlyObstruction> {
    private Y friendlyObstructionsObserver;
    private final GetFriendlyObstructionsUseCase getFriendlyObstructionsUseCase;
    private boolean isDisposed;
    private final LoggingRepository logger;
    private final OpenMeasurementSession session;

    public FriendlyObstructionsHandler(OpenMeasurementSession session, GetFriendlyObstructionsUseCase getFriendlyObstructionsUseCase, LoggingRepository logger) {
        Intrinsics.d(session, "session");
        Intrinsics.d(getFriendlyObstructionsUseCase, "getFriendlyObstructionsUseCase");
        Intrinsics.d(logger, "logger");
        this.session = session;
        this.getFriendlyObstructionsUseCase = getFriendlyObstructionsUseCase;
        this.logger = logger;
    }

    private final void addGlobalFriendlyObstructions(List<FriendlyObstruction> friendlyObstructions) {
        ArrayList<FriendlyObstruction> arrayList = new ArrayList();
        for (Object obj : friendlyObstructions) {
            if (((FriendlyObstruction) obj).shouldApplyTo$adtechsdk_core_release(getCreativeUuid())) {
                arrayList.add(obj);
            }
        }
        for (FriendlyObstruction friendlyObstruction : arrayList) {
            View view$adtechsdk_core_release = friendlyObstruction.getView$adtechsdk_core_release();
            if (view$adtechsdk_core_release != null) {
                addFriendlyObstruction(view$adtechsdk_core_release, friendlyObstruction.getType(), friendlyObstruction.getReason());
            }
        }
    }

    public final void addAndListenGlobalFriendlyObstructions() {
        if (this.isDisposed) {
            return;
        }
        ObservableCollection<FriendlyObstruction> invoke = this.getFriendlyObstructionsUseCase.invoke();
        addGlobalFriendlyObstructions(invoke);
        this.friendlyObstructionsObserver = invoke.observe(this);
    }

    public final void addFriendlyObstruction(View friendlyObstruction, FriendlyObstructionType type, String reason) {
        Intrinsics.d(friendlyObstruction, "friendlyObstruction");
        Intrinsics.d(type, "type");
        if (this.isDisposed) {
            return;
        }
        try {
            this.session.addFriendlyObstruction(friendlyObstruction, type, reason);
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, "Add Friendly Obstruction Error", new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    public final void dispose() {
        Y y6 = this.friendlyObstructionsObserver;
        if (y6 != null) {
            y6.dispose();
        }
        this.friendlyObstructionsObserver = null;
        this.isDisposed = true;
    }

    public final String getCreativeUuid() {
        return this.session.getCreative().getCreativeUuid();
    }

    public final void removeFriendlyObstruction(View view) {
        Intrinsics.d(view, "view");
        if (this.isDisposed) {
            return;
        }
        this.session.removeFriendlyObstruction(view);
    }

    @Override // com.deliveryhero.adtechsdk.infrastructure.util.ObservableCollection.OnCollectionChangedCallback
    public void onItemAdded(FriendlyObstruction item) {
        View view$adtechsdk_core_release;
        Intrinsics.d(item, "item");
        if (item.shouldApplyTo$adtechsdk_core_release(getCreativeUuid()) && (view$adtechsdk_core_release = item.getView$adtechsdk_core_release()) != null) {
            addFriendlyObstruction(view$adtechsdk_core_release, item.getType(), item.getReason());
        }
    }

    @Override // com.deliveryhero.adtechsdk.infrastructure.util.ObservableCollection.OnCollectionChangedCallback
    public void onItemRemoved(FriendlyObstruction item) {
        View view$adtechsdk_core_release;
        Intrinsics.d(item, "item");
        if (item.shouldApplyTo$adtechsdk_core_release(getCreativeUuid()) && (view$adtechsdk_core_release = item.getView$adtechsdk_core_release()) != null) {
            removeFriendlyObstruction(view$adtechsdk_core_release);
        }
    }
}
