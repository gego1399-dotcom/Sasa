package com.google.firebase.installations;

import B5.K;
import Gd.a;
import Gd.b;
import Id.c;
import Id.j;
import Id.t;
import Jd.k;
import androidx.room.I;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import xe.C5200d;
import xe.InterfaceC5201e;
import ya.n;
import ze.d;

/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static d lambda$getComponents$0(c cVar) {
        return new ze.c((FirebaseApp) cVar.a(FirebaseApp.class), cVar.f(InterfaceC5201e.class), (ExecutorService) cVar.c(new t(a.class, ExecutorService.class)), new k((Executor) cVar.c(new t(b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Id.b> getComponents() {
        Id.a b7 = Id.b.b(d.class);
        b7.f7871c = LIBRARY_NAME;
        b7.a(j.b(FirebaseApp.class));
        b7.a(new j(0, 1, InterfaceC5201e.class));
        b7.a(new j(new t(a.class, ExecutorService.class), 1, 0));
        b7.a(new j(new t(b.class, Executor.class), 1, 0));
        b7.f7875g = new n(10);
        Id.b b8 = b7.b();
        C5200d c5200d = new C5200d(0);
        Id.a b10 = Id.b.b(C5200d.class);
        b10.f7870b = 1;
        b10.f7875g = new K(6, c5200d);
        return Arrays.asList(b8, b10.b(), I.Z(LIBRARY_NAME, "19.1.0"));
    }
}
