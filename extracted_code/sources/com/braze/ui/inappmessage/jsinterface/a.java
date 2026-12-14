package com.braze.ui.inappmessage.jsinterface;

import com.braze.ui.inappmessage.jsinterface.InAppMessageJavascriptInterface$requestPushPermission$1;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25469a;

    public /* synthetic */ a(int i10) {
        this.f25469a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String invokeSuspend$lambda$0;
        String invokeSuspend$lambda$02;
        switch (this.f25469a) {
            case 0:
                invokeSuspend$lambda$0 = InAppMessageJavascriptInterface$requestPushPermission$1.invokeSuspend$lambda$0();
                return invokeSuspend$lambda$0;
            default:
                invokeSuspend$lambda$02 = InAppMessageJavascriptInterface$requestPushPermission$1.AnonymousClass1.invokeSuspend$lambda$0();
                return invokeSuspend$lambda$02;
        }
    }
}
