package B7;

import Gl.r;
import K8.c;
import O7.g;
import V7.C0998c;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.wallet.BuildConfig;
import dl.A0;
import dl.C3029F;
import dl.G;
import dl.J;
import dl.W;
import il.d;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import v7.C5028a;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final C5028a f1664a;

    /* renamed from: b, reason: collision with root package name */
    public final C5028a f1665b;

    /* renamed from: c, reason: collision with root package name */
    public final Function2 f1666c;

    /* renamed from: d, reason: collision with root package name */
    public final c f1667d;

    /* renamed from: e, reason: collision with root package name */
    public final K8.a f1668e;

    /* renamed from: f, reason: collision with root package name */
    public final Function1 f1669f;

    /* renamed from: g, reason: collision with root package name */
    public final Function2 f1670g;

    /* renamed from: h, reason: collision with root package name */
    public final L8.a f1671h;

    /* renamed from: i, reason: collision with root package name */
    public final g f1672i;

    /* renamed from: j, reason: collision with root package name */
    public final G f1673j;

    public a(C5028a c5028a, C5028a c5028a2, Function2 function2, c cVar, K8.a aVar, Function1 function1, Function2 function22, L8.a aVar2, g gVar) {
        C3029F c3029f = new C3029F("com.checkout.components.card");
        C4061e c4061e = W.f42970a;
        d b7 = J.b(c3029f.plus(ExecutorC4060d.f50774b).plus(A0.f42924a));
        this.f1664a = c5028a;
        this.f1665b = c5028a2;
        this.f1666c = function2;
        this.f1667d = cVar;
        this.f1668e = aVar;
        this.f1669f = function1;
        this.f1670g = function22;
        this.f1671h = aVar2;
        this.f1672i = gVar;
        this.f1673j = b7;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(B7.a r22, com.checkout.components.interfaces.model.TokenDetailsResponse r23, Gl.r r24, kotlin.jvm.functions.Function0 r25, kotlin.jvm.functions.Function0 r26, boolean r27, Cj.c r28) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B7.a.a(B7.a, com.checkout.components.interfaces.model.TokenDetailsResponse, Gl.r, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, Cj.c):java.lang.Object");
    }

    public final Pair b(String str) {
        if (str != null) {
            String str2 = (StringsKt.G1(str) || Intrinsics.areEqual(str, "save_card_unchecked")) ? null : str;
            if (str2 != null) {
                return new Pair(this.f1665b, Vb.c.M("X-ConsumerAuthorization", str2, "Cko-Service-Name", BuildConfig.SERVICE_NAME, "Cko-Service-Version", BuildConfig.PRODUCT_VERSION));
            }
        }
        return new Pair(this.f1664a, null);
    }

    public final void c(A7.a aVar) {
        if (this.f1670g != null) {
            Pair b7 = b(aVar.f688e);
            J.x(this.f1673j, null, null, new C0998c((C5028a) b7.f50799a, aVar, (r) b7.f50800b, this, false, (Continuation) null), 3);
        } else {
            Function1 function1 = this.f1669f;
            if (function1 != null) {
                CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.CALLBACK_NOT_PROVIDED;
                K8.b bVar = (K8.b) this.f1668e;
                function1.invoke(new CheckoutError.Integration("onTokenized is required for tokenize()", checkoutErrorCode, new CheckoutErrorDetails.Integration(bVar.f9096a, bVar.f9097b, bVar.f9098c)));
            }
        }
    }

    public final void d(A7.a aVar) {
        Pair b7 = b(aVar.f688e);
        J.x(this.f1673j, null, null, new C0998c((C5028a) b7.f50799a, aVar, (r) b7.f50800b, this, true, (Continuation) null), 3);
    }
}
