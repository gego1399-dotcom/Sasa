package com.deliveryhero.perseus;

import com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26685a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consent f26686b;

    public /* synthetic */ a(Consent consent, int i10) {
        this.f26685a = i10;
        this.f26686b = consent;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit update$lambda$2;
        Unit consent$lambda$0;
        Unit consent$lambda$02;
        switch (this.f26685a) {
            case 0:
                update$lambda$2 = Perseus.update$lambda$2(this.f26686b, (PerseusParamsConfig) obj);
                return update$lambda$2;
            case 1:
                consent$lambda$0 = PerseusApp.setConsent$lambda$0(this.f26686b, (PerseusParamsConfig) obj);
                return consent$lambda$0;
            default:
                consent$lambda$02 = DefaultPerseusConfigProvider.setConsent$lambda$0(this.f26686b, (PerseusParamsConfig) obj);
                return consent$lambda$02;
        }
    }
}
