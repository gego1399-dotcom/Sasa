package d4;

import B.C0133e0;
import W3.s;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.InputEvent;
import b4.C1464a;
import b4.b;
import com.google.android.recaptcha.internal.C2565v3;
import com.google.common.util.concurrent.ListenableFuture;
import com.shakebugs.shake.internal.V;
import dl.J;
import dl.W;
import e4.AbstractC3179a;
import e4.C3180b;
import e4.d;
import e4.e;
import e4.f;
import kotlin.jvm.internal.Intrinsics;
import za.i;

/* renamed from: d4.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2862a {

    /* renamed from: a, reason: collision with root package name */
    public final i f41815a;

    public C2862a(i iVar) {
        this.f41815a = iVar;
    }

    public static final C2862a b(Context context) {
        i iVar;
        Object obj;
        Intrinsics.d(context, "context");
        int i10 = Build.VERSION.SDK_INT;
        b bVar = b.f22822a;
        if (i10 >= 33) {
            bVar.a();
        }
        if ((i10 >= 33 ? bVar.a() : 0) >= 5) {
            iVar = new C3180b(context, 1);
        } else {
            C1464a c1464a = C1464a.f22821a;
            if (((i10 == 31 || i10 == 32) ? c1464a.a() : 0) >= 9) {
                try {
                    obj = new s(context, 1).invoke(context);
                } catch (NoClassDefFoundError unused) {
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 == 31 || i11 == 32) {
                        c1464a.a();
                    }
                    obj = null;
                }
                iVar = (i) obj;
            } else {
                iVar = null;
            }
        }
        if (iVar != null) {
            return new C2862a(iVar);
        }
        return null;
    }

    public ListenableFuture a(AbstractC3179a deletionRequest) {
        Intrinsics.d(deletionRequest, "deletionRequest");
        throw null;
    }

    public ListenableFuture c() {
        return Mj.a.q(J.e(J.b(W.f42970a), null, new C0133e0(this, null, 28), 3));
    }

    public ListenableFuture d(Uri attributionSource, InputEvent inputEvent) {
        Intrinsics.d(attributionSource, "attributionSource");
        return Mj.a.q(J.e(J.b(W.f42970a), null, new C2565v3(this, attributionSource, inputEvent, null, 5), 3));
    }

    public ListenableFuture e(d request) {
        Intrinsics.d(request, "request");
        throw null;
    }

    public ListenableFuture f(Uri trigger) {
        Intrinsics.d(trigger, "trigger");
        return Mj.a.q(J.e(J.b(W.f42970a), null, new V(this, trigger, null, 4), 3));
    }

    public ListenableFuture g(e request) {
        Intrinsics.d(request, "request");
        throw null;
    }

    public ListenableFuture h(f request) {
        Intrinsics.d(request, "request");
        throw null;
    }
}
