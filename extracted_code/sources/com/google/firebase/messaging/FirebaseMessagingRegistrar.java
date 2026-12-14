package com.google.firebase.messaging;

import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import java.util.Arrays;
import java.util.List;
import pe.InterfaceC4586b;

/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(Id.t tVar, Id.c cVar) {
        return new FirebaseMessaging((FirebaseApp) cVar.a(FirebaseApp.class), (FirebaseInstanceIdInternal) cVar.a(FirebaseInstanceIdInternal.class), cVar.f(Fe.b.class), cVar.f(xe.f.class), (ze.d) cVar.a(ze.d.class), cVar.b(tVar), (we.d) cVar.a(we.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Id.b> getComponents() {
        Id.t tVar = new Id.t(InterfaceC4586b.class, gb.g.class);
        Id.a b7 = Id.b.b(FirebaseMessaging.class);
        b7.f7871c = LIBRARY_NAME;
        b7.a(Id.j.b(FirebaseApp.class));
        b7.a(new Id.j(0, 0, FirebaseInstanceIdInternal.class));
        b7.a(new Id.j(0, 1, Fe.b.class));
        b7.a(new Id.j(0, 1, xe.f.class));
        b7.a(Id.j.b(ze.d.class));
        b7.a(new Id.j(tVar, 0, 1));
        b7.a(Id.j.b(we.d.class));
        b7.f7875g = new p(tVar, 0);
        b7.c(1);
        return Arrays.asList(b7.b(), androidx.room.I.Z(LIBRARY_NAME, "25.0.1"));
    }
}
