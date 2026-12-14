package com.google.firebase.database;

import Hd.a;
import Id.b;
import Id.c;
import Id.j;
import Pa.d;
import Yd.i;
import androidx.room.I;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class DatabaseRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rtdb";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i lambda$getComponents$0(c cVar) {
        return new i((FirebaseApp) cVar.a(FirebaseApp.class), cVar.h(InternalAuthProvider.class), cVar.h(a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        Id.a b7 = b.b(i.class);
        b7.f7871c = LIBRARY_NAME;
        b7.a(j.b(FirebaseApp.class));
        b7.a(new j(0, 2, InternalAuthProvider.class));
        b7.a(new j(0, 2, a.class));
        b7.f7875g = new d(7);
        return Arrays.asList(b7.b(), I.Z(LIBRARY_NAME, "22.0.1"));
    }
}
