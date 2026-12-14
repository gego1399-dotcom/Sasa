package t1;

import Q0.InterfaceC0716w;
import R1.H0;
import R1.W;
import S0.u0;
import T0.C0917n;
import android.view.WindowInsets;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import q1.r;

/* loaded from: classes3.dex */
public final class c extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55019c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f55020d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LayoutNode f55021e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(q qVar, LayoutNode layoutNode, int i10) {
        super(1);
        this.f55019c = i10;
        this.f55020d = qVar;
        this.f55021e = layoutNode;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WindowInsets f6;
        switch (this.f55019c) {
            case 0:
                u0 u0Var = (u0) obj;
                AndroidComposeView androidComposeView = u0Var instanceof AndroidComposeView ? (AndroidComposeView) u0Var : null;
                q qVar = this.f55020d;
                if (androidComposeView != null) {
                    HashMap<h, LayoutNode> holderToLayoutNode = androidComposeView.getAndroidViewsHandler$ui_release().getHolderToLayoutNode();
                    LayoutNode layoutNode = this.f55021e;
                    holderToLayoutNode.put(qVar, layoutNode);
                    androidComposeView.getAndroidViewsHandler$ui_release().addView(qVar);
                    androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(layoutNode, qVar);
                    qVar.setImportantForAccessibility(1);
                    W.l(qVar, new C0917n(androidComposeView, layoutNode, androidComposeView));
                }
                if (qVar.getView().getParent() != qVar) {
                    qVar.addView(qVar.getView());
                }
                break;
            case 1:
                j.d(this.f55020d, this.f55021e);
                break;
            default:
                LayoutNode layoutNode2 = this.f55021e;
                q qVar2 = this.f55020d;
                j.d(qVar2, layoutNode2);
                ((AndroidComposeView) qVar2.f55036c).f21020A = true;
                int[] iArr = qVar2.n;
                int i10 = iArr[0];
                int i11 = iArr[1];
                qVar2.getView().getLocationOnScreen(iArr);
                long j10 = qVar2.f55046o;
                long g8 = ((InterfaceC0716w) obj).g();
                qVar2.f55046o = g8;
                H0 h02 = qVar2.f55047p;
                if (h02 != null && ((i10 != iArr[0] || i11 != iArr[1] || !r.a(j10, g8)) && (f6 = qVar2.f(h02).f()) != null)) {
                    qVar2.getView().dispatchApplyWindowInsets(f6);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
