package r9;

import I.C0473p;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResult;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import s9.C4792a;

/* renamed from: r9.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4713k implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54560a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4715m f54561b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4792a f54562c;

    public /* synthetic */ C4713k(C4715m c4715m, C4792a c4792a, int i10) {
        this.f54560a = i10;
        this.f54561b = c4715m;
        this.f54562c = c4792a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f54560a) {
            case 0:
                C4715m c4715m = this.f54561b;
                C4792a c4792a = this.f54562c;
                InterfaceC4706d outcome = (InterfaceC4706d) obj;
                Intrinsics.d(outcome, "outcome");
                C4711i c4711i = c4715m.f54571g;
                if (c4711i != null) {
                    c4711i.f54549f = null;
                }
                if (outcome instanceof C4705c) {
                    ActivityResult result = ((C4705c) outcome).f54536a;
                    I9.h hVar = c4792a.f54858b;
                    C4712j c4712j = c4715m.f54572h;
                    C0473p c0473p = c4715m.f54567c;
                    Intrinsics.d(result, "result");
                    Intent intent = result.f20207b;
                    Uri data = intent != null ? intent.getData() : null;
                    int i10 = result.f20206a;
                    if (i10 == -1 && data != null) {
                        String uri = data.toString();
                        Intrinsics.c(uri, "toString(...)");
                        c4715m.d(uri, hVar);
                    } else if (i10 == 0) {
                        c0473p.invoke(c4712j.a("dismissed", "user_cancelled", null));
                    } else {
                        c0473p.invoke(c4712j.a(UiComponentContainer.RESULT_ERROR, null, null));
                    }
                } else {
                    if (!(outcome instanceof C4704b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c4715m.b(((C4704b) outcome).f54535a, c4792a.f54857a, new o6.a(14));
                }
                return Unit.INSTANCE;
            default:
                C4715m c4715m2 = this.f54561b;
                C4792a c4792a2 = this.f54562c;
                String url = (String) obj;
                Intrinsics.d(url, "url");
                C4708f c4708f = c4715m2.f54576l;
                if (c4708f != null) {
                    c4708f.f54538a.getApplication().unregisterActivityLifecycleCallbacks(c4708f);
                }
                c4715m2.f54576l = null;
                c4715m2.d(url, c4792a2.f54858b);
                return Unit.INSTANCE;
        }
    }
}
