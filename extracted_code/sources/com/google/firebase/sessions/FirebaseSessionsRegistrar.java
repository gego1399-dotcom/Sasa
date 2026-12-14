package com.google.firebase.sessions;

import Aj.k;
import Bd.o;
import Gd.a;
import Gd.b;
import Gl.C;
import He.AbstractC0440v;
import He.C0428i;
import He.C0432m;
import He.C0435p;
import He.C0439u;
import He.C0441w;
import He.InterfaceC0438t;
import He.L;
import He.X;
import Id.c;
import Id.j;
import Id.t;
import android.content.Context;
import androidx.room.I;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentRegistrar;
import dl.AbstractC3026C;
import gb.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ye.InterfaceC5344b;
import ze.d;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "LId/b;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "He/w", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final C0441w Companion = new C0441w();
    private static final t appContext = t.a(Context.class);
    private static final t firebaseApp = t.a(FirebaseApp.class);
    private static final t firebaseInstallationsApi = t.a(d.class);
    private static final t backgroundDispatcher = new t(a.class, AbstractC3026C.class);
    private static final t blockingDispatcher = new t(b.class, AbstractC3026C.class);
    private static final t transportFactory = t.a(g.class);
    private static final t firebaseSessionsComponent = t.a(InterfaceC0438t.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0435p getComponents$lambda$0(c cVar) {
        return (C0435p) ((C0428i) ((InterfaceC0438t) cVar.c(firebaseSessionsComponent))).f6466p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC0438t getComponents$lambda$1(c cVar) {
        Object c2 = cVar.c(appContext);
        Intrinsics.c(c2, "get(...)");
        Object c4 = cVar.c(backgroundDispatcher);
        Intrinsics.c(c4, "get(...)");
        Object c10 = cVar.c(blockingDispatcher);
        Intrinsics.c(c10, "get(...)");
        Object c11 = cVar.c(firebaseApp);
        Intrinsics.c(c11, "get(...)");
        Object c12 = cVar.c(firebaseInstallationsApi);
        Intrinsics.c(c12, "get(...)");
        InterfaceC5344b b7 = cVar.b(transportFactory);
        Intrinsics.c(b7, "getProvider(...)");
        C0428i c0428i = new C0428i();
        c0428i.f6453a = Je.c.a((FirebaseApp) c11);
        Je.c a2 = Je.c.a((Context) c2);
        c0428i.f6454b = a2;
        c0428i.f6455c = Je.a.a(new C0432m(a2, 2));
        c0428i.f6456d = Je.a.a(AbstractC0440v.f6496a);
        c0428i.f6457e = Je.c.a((d) c12);
        c0428i.f6458f = Je.a.a(new C0432m(c0428i.f6453a, 1));
        Je.c a10 = Je.c.a((k) c10);
        c0428i.f6459g = a10;
        c0428i.f6460h = Je.a.a(new C0439u(c0428i.f6458f, a10));
        c0428i.f6461i = Je.c.a((k) c4);
        c0428i.f6462j = Je.a.a(new X(c0428i.f6455c, Je.a.a(new C(c0428i.f6456d, c0428i.f6457e, c0428i.f6458f, c0428i.f6460h, Je.a.a(new o(c0428i.f6461i, c0428i.f6456d, Je.a.a(new C0439u(c0428i.f6454b, c0428i.f6459g, 0)), 6)), 2)), 1));
        Je.d a11 = Je.a.a(AbstractC0440v.f6497b);
        c0428i.f6463k = a11;
        c0428i.f6464l = Je.a.a(new X(c0428i.f6456d, a11, 0));
        int i10 = 0;
        c0428i.m = Je.a.a(new C(c0428i.f6453a, c0428i.f6457e, c0428i.f6462j, Je.a.a(new C0432m(Je.c.a(b7), i10)), c0428i.f6461i, 1));
        c0428i.n = Je.a.a(new o(c0428i.f6454b, c0428i.f6459g, Je.a.a(new L(c0428i.f6464l, i10)), 2));
        Je.d a12 = Je.a.a(new Ud.c(c0428i.f6462j, c0428i.f6464l, c0428i.m, c0428i.f6456d, c0428i.n, Je.a.a(new C0439u(c0428i.f6454b, c0428i.f6463k, 1)), c0428i.f6461i, 1));
        c0428i.f6465o = a12;
        c0428i.f6466p = Je.a.a(new Em.X(c0428i.f6453a, c0428i.f6462j, c0428i.f6461i, Je.a.a(new L(a12, 1)), 1));
        return c0428i;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Id.b> getComponents() {
        Id.a b7 = Id.b.b(C0435p.class);
        b7.f7871c = LIBRARY_NAME;
        b7.a(j.a(firebaseSessionsComponent));
        b7.f7875g = new D3.d(8);
        b7.c(2);
        Id.b b8 = b7.b();
        Id.a b10 = Id.b.b(InterfaceC0438t.class);
        b10.f7871c = "fire-sessions-component";
        b10.a(j.a(appContext));
        b10.a(j.a(backgroundDispatcher));
        b10.a(j.a(blockingDispatcher));
        b10.a(j.a(firebaseApp));
        b10.a(j.a(firebaseInstallationsApi));
        b10.a(new j(transportFactory, 1, 1));
        b10.f7875g = new D3.d(9);
        return CollectionsKt.listOf(b8, b10.b(), I.Z(LIBRARY_NAME, "3.0.5"));
    }
}
