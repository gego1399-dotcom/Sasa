package V3;

import com.talabat.secure_payment_redirection.SecurePaymentRedirectionWebViewActivity;
import e.C3080a;
import f.C3227c;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: V3.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0988s extends e.y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16704b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16705c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0988s(int i10, Object obj) {
        super(false);
        this.f16704b = i10;
        this.f16705c = obj;
    }

    @Override // e.y
    public void handleOnBackCancelled() {
        switch (this.f16704b) {
            case 2:
                ((C3227c) this.f16705c).b();
                break;
            default:
                super.handleOnBackCancelled();
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // e.y
    public final void handleOnBackPressed() {
        int i10 = this.f16704b;
        Object obj = this.f16705c;
        switch (i10) {
            case 0:
                ((AbstractC0990u) obj).l();
                break;
            case 1:
                ((Lambda) obj).invoke(this);
                break;
            case 2:
                ((C3227c) obj).c();
                break;
            default:
                SecurePaymentRedirectionWebViewActivity securePaymentRedirectionWebViewActivity = (SecurePaymentRedirectionWebViewActivity) obj;
                if (!securePaymentRedirectionWebViewActivity.f41530v) {
                    securePaymentRedirectionWebViewActivity.f41530v = true;
                    Lazy lazy = gh.b.f45357d;
                    gh.c cVar = Zl.b.x().f45360c;
                    if (cVar != null) {
                        cVar.invoke(securePaymentRedirectionWebViewActivity.u);
                    }
                    securePaymentRedirectionWebViewActivity.finish();
                    break;
                }
                break;
        }
    }

    @Override // e.y
    public void handleOnBackProgressed(C3080a c3080a) {
        switch (this.f16704b) {
            case 2:
                fl.i iVar = ((C3227c) this.f16705c).f44257e;
                if (iVar != null) {
                    iVar.n(c3080a);
                    break;
                }
                break;
            default:
                super.handleOnBackProgressed(c3080a);
                break;
        }
    }

    @Override // e.y
    public void handleOnBackStarted(C3080a c3080a) {
        switch (this.f16704b) {
            case 2:
                ((C3227c) this.f16705c).d();
                break;
            default:
                super.handleOnBackStarted(c3080a);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0988s(SecurePaymentRedirectionWebViewActivity securePaymentRedirectionWebViewActivity) {
        super(true);
        this.f16704b = 3;
        this.f16705c = securePaymentRedirectionWebViewActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0988s(Function1 function1) {
        super(true);
        this.f16704b = 1;
        this.f16705c = (Lambda) function1;
    }
}
