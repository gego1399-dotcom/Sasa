package t6;

import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.braze.ui.inappmessage.InAppMessageManagerBase;
import com.deliveryhero.perseus.internal.DiskIoGuard;
import kotlin.jvm.functions.Function0;

/* renamed from: t6.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C4860c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55125a;

    public /* synthetic */ C4860c(int i10) {
        this.f55125a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String ensureSubscribedToInAppMessageEvents$lambda$1;
        String ensureSubscribedToInAppMessageEvents$lambda$3;
        String ensureSubscribedToInAppMessageEvents$lambda$4;
        String ensureSubscribedToInAppMessageEvents$lambda$7;
        String pauseWebviewIfNecessary$lambda$62;
        String registerInAppMessageManager$lambda$9;
        String registerInAppMessageManager$lambda$11;
        String registerInAppMessageManager$lambda$14$lambda$13;
        String registerInAppMessageManager$lambda$16$lambda$15;
        String customInAppMessageManagerListener$lambda$4;
        String customInAppMessageViewFactory$lambda$8;
        long mainThreadId_delegate$lambda$0;
        switch (this.f55125a) {
            case 0:
                ensureSubscribedToInAppMessageEvents$lambda$1 = BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$1();
                return ensureSubscribedToInAppMessageEvents$lambda$1;
            case 1:
                ensureSubscribedToInAppMessageEvents$lambda$3 = BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$3();
                return ensureSubscribedToInAppMessageEvents$lambda$3;
            case 2:
                ensureSubscribedToInAppMessageEvents$lambda$4 = BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$4();
                return ensureSubscribedToInAppMessageEvents$lambda$4;
            case 3:
                ensureSubscribedToInAppMessageEvents$lambda$7 = BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$7();
                return ensureSubscribedToInAppMessageEvents$lambda$7;
            case 4:
                pauseWebviewIfNecessary$lambda$62 = BrazeInAppMessageManager.pauseWebviewIfNecessary$lambda$62();
                return pauseWebviewIfNecessary$lambda$62;
            case 5:
                registerInAppMessageManager$lambda$9 = BrazeInAppMessageManager.registerInAppMessageManager$lambda$9();
                return registerInAppMessageManager$lambda$9;
            case 6:
                registerInAppMessageManager$lambda$11 = BrazeInAppMessageManager.registerInAppMessageManager$lambda$11();
                return registerInAppMessageManager$lambda$11;
            case 7:
                registerInAppMessageManager$lambda$14$lambda$13 = BrazeInAppMessageManager.registerInAppMessageManager$lambda$14$lambda$13();
                return registerInAppMessageManager$lambda$14$lambda$13;
            case 8:
                registerInAppMessageManager$lambda$16$lambda$15 = BrazeInAppMessageManager.registerInAppMessageManager$lambda$16$lambda$15();
                return registerInAppMessageManager$lambda$16$lambda$15;
            case 9:
                customInAppMessageManagerListener$lambda$4 = InAppMessageManagerBase.setCustomInAppMessageManagerListener$lambda$4();
                return customInAppMessageManagerListener$lambda$4;
            case 10:
                customInAppMessageViewFactory$lambda$8 = InAppMessageManagerBase.setCustomInAppMessageViewFactory$lambda$8();
                return customInAppMessageViewFactory$lambda$8;
            case 11:
                return new defpackage.g(10);
            case 12:
                return new defpackage.g(10);
            case 13:
                return new defpackage.g(10);
            case 14:
                return new defpackage.g(10);
            case 15:
                return new defpackage.g(10);
            case 16:
                mainThreadId_delegate$lambda$0 = DiskIoGuard.mainThreadId_delegate$lambda$0();
                return Long.valueOf(mainThreadId_delegate$lambda$0);
            default:
                return 33554432;
        }
    }
}
