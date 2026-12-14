package P4;

import O4.C0635b;
import O4.C0650q;
import android.view.View;
import android.view.Window;
import androidx.work.impl.WorkDatabase;
import io.sentry.IScopes;
import io.sentry.SentryOptions;
import io.sentry.android.core.EnvelopeFileObserverIntegration;
import io.sentry.android.core.N;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import kb.InterfaceC4031f;
import pb.C4578a;

/* renamed from: P4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0690i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12294a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12295b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12296c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f12298e;

    public /* synthetic */ RunnableC0690i(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f12294a = i10;
        this.f12295b = obj;
        this.f12296c = obj2;
        this.f12297d = obj3;
        this.f12298e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12294a) {
            case 0:
                List list = (List) this.f12295b;
                W4.i iVar = (W4.i) this.f12296c;
                C0635b c0635b = (C0635b) this.f12297d;
                WorkDatabase workDatabase = (WorkDatabase) this.f12298e;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0688g) it.next()).b(iVar.f17570a);
                }
                AbstractC0691j.b(c0635b, workDatabase, list);
                return;
            case 1:
                EnvelopeFileObserverIntegration envelopeFileObserverIntegration = (EnvelopeFileObserverIntegration) this.f12295b;
                IScopes iScopes = (IScopes) this.f12296c;
                SentryOptions sentryOptions = (SentryOptions) this.f12297d;
                String str = (String) this.f12298e;
                AutoClosableReentrantLock autoClosableReentrantLock = envelopeFileObserverIntegration.f48148d;
                autoClosableReentrantLock.a();
                try {
                    if (!envelopeFileObserverIntegration.f48147c) {
                        envelopeFileObserverIntegration.a(iScopes, sentryOptions, str);
                    }
                    autoClosableReentrantLock.close();
                    return;
                } catch (Throwable th2) {
                    try {
                        autoClosableReentrantLock.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            case 2:
                Window window = (Window) this.f12295b;
                Window.Callback callback = (Window.Callback) this.f12296c;
                Runnable runnable = (Runnable) this.f12297d;
                N n = (N) this.f12298e;
                View peekDecorView = window.peekDecorView();
                if (peekDecorView != null) {
                    window.setCallback(callback);
                    io.sentry.android.core.internal.util.j jVar = new io.sentry.android.core.internal.util.j(peekDecorView, runnable);
                    n.getClass();
                    peekDecorView.getViewTreeObserver().addOnDrawListener(jVar);
                    return;
                }
                return;
            default:
                C4578a c4578a = (C4578a) this.f12295b;
                jb.i iVar2 = (jb.i) this.f12296c;
                String str2 = iVar2.f49997a;
                gb.h hVar = (gb.h) this.f12297d;
                jb.h hVar2 = (jb.h) this.f12298e;
                c4578a.getClass();
                Logger logger = C4578a.f53948f;
                try {
                    InterfaceC4031f a2 = c4578a.f53951c.a(str2);
                    if (a2 == null) {
                        String str3 = "Transport backend '" + str2 + "' is not registered";
                        logger.warning(str3);
                        hVar.a(new IllegalArgumentException(str3));
                    } else {
                        ((rb.h) c4578a.f53953e).f(new C0650q(c4578a, iVar2, ((hb.b) a2).a(hVar2), 9));
                        hVar.a(null);
                    }
                    return;
                } catch (Exception e10) {
                    logger.warning("Error scheduling event " + e10.getMessage());
                    hVar.a(e10);
                    return;
                }
        }
    }
}
