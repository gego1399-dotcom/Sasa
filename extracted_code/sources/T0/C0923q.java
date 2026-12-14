package T0;

import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import q1.C4634f;
import z0.C5367e;

/* renamed from: T0.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0923q extends kotlin.jvm.internal.i implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15439a = 1;

    public C0923q(fl.i iVar) {
        super(3, 0, fl.i.class, iVar, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V");
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f15439a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                AndroidComposeView androidComposeView = (AndroidComposeView) this.receiver;
                Class cls = AndroidComposeView.f21016w1;
                Resources resources = androidComposeView.getContext().getResources();
                return Boolean.valueOf(I.f15255a.a(androidComposeView, null, new w0.b(new C4634f(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), ((C5367e) obj2).f58672a, (Function1) obj3)));
            default:
                Object obj4 = ((fl.p) obj2).f44841a;
                Function1 function1 = ((fl.i) this.receiver).f44816b;
                Intrinsics.checkNotNull(function1);
                Object a2 = fl.p.a(obj4);
                Intrinsics.checkNotNull(a2);
                Hf.c.r(function1, a2, (Aj.k) obj3);
                return Unit.INSTANCE;
        }
    }
}
