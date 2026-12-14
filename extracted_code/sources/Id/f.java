package Id;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements InterfaceC5344b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7885a;

    public /* synthetic */ f(int i10) {
        this.f7885a = i10;
    }

    @Override // ye.InterfaceC5344b
    public final Object get() {
        gb.g lambda$static$0;
        switch (this.f7885a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return null;
            case 2:
                o oVar = ExecutorsRegistrar.f33025a;
                StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                detectNetwork.detectResourceMismatches();
                detectNetwork.detectUnbufferedIo();
                return new Jd.g(Executors.newFixedThreadPool(4, new Jd.a("Firebase Background", 10, detectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f33028d.get());
            case 3:
                o oVar2 = ExecutorsRegistrar.f33025a;
                return new Jd.g(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new Jd.a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.f33028d.get());
            case 4:
                o oVar3 = ExecutorsRegistrar.f33025a;
                return new Jd.g(Executors.newCachedThreadPool(new Jd.a("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.f33028d.get());
            case 5:
                o oVar4 = ExecutorsRegistrar.f33025a;
                return Executors.newSingleThreadScheduledExecutor(new Jd.a("Firebase Scheduler", 0, null));
            default:
                lambda$static$0 = FirebaseMessaging.lambda$static$0();
                return lambda$static$0;
        }
    }
}
