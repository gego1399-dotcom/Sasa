package com.google.firebase.datatransport;

import Id.b;
import Id.c;
import Id.j;
import Id.t;
import android.content.Context;
import androidx.room.I;
import com.google.firebase.components.ComponentRegistrar;
import gb.g;
import hb.a;
import io.sentry.android.core.performance.d;
import java.util.Arrays;
import java.util.List;
import jb.p;
import pe.InterfaceC4585a;
import pe.InterfaceC4586b;

/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ g lambda$getComponents$0(c cVar) {
        p.b((Context) cVar.a(Context.class));
        return p.a().c(a.f46201f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ g lambda$getComponents$1(c cVar) {
        p.b((Context) cVar.a(Context.class));
        return p.a().c(a.f46201f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ g lambda$getComponents$2(c cVar) {
        p.b((Context) cVar.a(Context.class));
        return p.a().c(a.f46200e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        Id.a b7 = b.b(g.class);
        b7.f7871c = LIBRARY_NAME;
        b7.a(j.b(Context.class));
        b7.f7875g = new d(19);
        b b8 = b7.b();
        Id.a a2 = b.a(new t(InterfaceC4585a.class, g.class));
        a2.a(j.b(Context.class));
        a2.f7875g = new d(20);
        b b10 = a2.b();
        Id.a a10 = b.a(new t(InterfaceC4586b.class, g.class));
        a10.a(j.b(Context.class));
        a10.f7875g = new d(21);
        return Arrays.asList(b8, b10, a10.b(), I.Z(LIBRARY_NAME, "19.0.0"));
    }
}
