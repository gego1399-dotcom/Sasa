package com.braze.ui.inappmessage.utils;

import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25470a;

    public /* synthetic */ a(int i10) {
        this.f25470a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String invokeSuspend$lambda$0;
        String invokeSuspend$lambda$02;
        String invokeSuspend$lambda$1;
        switch (this.f25470a) {
            case 0:
                invokeSuspend$lambda$0 = BackgroundInAppMessagePreparer$displayPreparedInAppMessage$2.invokeSuspend$lambda$0();
                return invokeSuspend$lambda$0;
            case 1:
                invokeSuspend$lambda$02 = BackgroundInAppMessagePreparer$prepareInAppMessageForDisplay$1.invokeSuspend$lambda$0();
                return invokeSuspend$lambda$02;
            default:
                invokeSuspend$lambda$1 = BackgroundInAppMessagePreparer$prepareInAppMessageForDisplay$1.invokeSuspend$lambda$1();
                return invokeSuspend$lambda$1;
        }
    }
}
