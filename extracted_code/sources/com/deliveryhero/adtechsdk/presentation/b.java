package com.deliveryhero.adtechsdk.presentation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26664a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdPlayerTracker f26665b;

    public /* synthetic */ b(AdPlayerTracker adPlayerTracker, int i10) {
        this.f26664a = i10;
        this.f26665b = adPlayerTracker;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit onComplete$lambda$4;
        Unit onProgressUpdate$lambda$1;
        Unit onProgressUpdate$lambda$2;
        Unit onProgressUpdate$lambda$3;
        switch (this.f26664a) {
            case 0:
                onComplete$lambda$4 = AdPlayerTracker.onComplete$lambda$4(this.f26665b);
                return onComplete$lambda$4;
            case 1:
                onProgressUpdate$lambda$1 = AdPlayerTracker.onProgressUpdate$lambda$1(this.f26665b);
                return onProgressUpdate$lambda$1;
            case 2:
                onProgressUpdate$lambda$2 = AdPlayerTracker.onProgressUpdate$lambda$2(this.f26665b);
                return onProgressUpdate$lambda$2;
            default:
                onProgressUpdate$lambda$3 = AdPlayerTracker.onProgressUpdate$lambda$3(this.f26665b);
                return onProgressUpdate$lambda$3;
        }
    }
}
