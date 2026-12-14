package com.deliveryhero.perseus.logger;

import Cj.c;
import Cj.e;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.button.MaterialButton;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.deliveryhero.perseus.logger.PerseusLogger", f = "PerseusLogger.kt", l = {MaterialButton.ICON_GRAVITY_TEXT_TOP, BuildConfig.TARGET_SDK_VERSION, 34}, m = "refreshMetadata", v = 1)
/* loaded from: classes.dex */
public final class PerseusLogger$refreshMetadata$1 extends c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PerseusLogger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerseusLogger$refreshMetadata$1(PerseusLogger perseusLogger, Continuation<? super PerseusLogger$refreshMetadata$1> continuation) {
        super(continuation);
        this.this$0 = perseusLogger;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object refreshMetadata;
        this.result = obj;
        this.label |= LinearLayoutManager.INVALID_OFFSET;
        refreshMetadata = this.this$0.refreshMetadata(this);
        return refreshMetadata;
    }
}
