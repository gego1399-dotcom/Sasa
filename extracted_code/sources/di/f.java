package di;

import Em.X;
import Rh.J;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.tasks.Task;
import io.sentry.SentryEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tc.InterfaceC4870f;
import yb.AbstractC5333b;

/* loaded from: classes.dex */
public interface f {
    static void a(Sh.f fVar, final C2997b c2997b) {
        io.sentry.hints.j b7 = fVar.b();
        h hVar = h.f42680a;
        Object obj = null;
        X x10 = new X(fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.init", hVar, obj, 3);
        if (c2997b != null) {
            final int i10 = 0;
            x10.q(new Sh.b(c2997b) { // from class: di.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f f42672b;

                {
                    this.f42672b = c2997b;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i10) {
                        case 0:
                            f fVar2 = this.f42672b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                ((C2997b) fVar2).e((g) ((ArrayList) obj2).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = jc.g.S(th2);
                            }
                            j10.k(arrayList);
                            return;
                        case 1:
                            Yh.g gVar = new Yh.g(new ArrayList(), j10, 3);
                            final C2997b c2997b2 = (C2997b) this.f42672b;
                            c2997b2.b("signInSilently", gVar, null, null, null, null);
                            Task f6 = c2997b2.f42664c.f();
                            if (f6.l()) {
                                c2997b2.h(f6);
                                return;
                            } else {
                                final int i11 = 2;
                                f6.c(new InterfaceC4870f() { // from class: di.a
                                    @Override // tc.InterfaceC4870f
                                    public final void onComplete(Task task) {
                                        switch (i11) {
                                            case 0:
                                                C2997b c2997b3 = c2997b2;
                                                c2997b3.getClass();
                                                if (!task.m()) {
                                                    c2997b3.c("status", "Failed to signout.");
                                                    break;
                                                } else {
                                                    l lVar = (l) c2997b3.f42666e.f693e;
                                                    Objects.requireNonNull(lVar);
                                                    lVar.c();
                                                    c2997b3.f42666e = null;
                                                    break;
                                                }
                                            case 1:
                                                C2997b c2997b4 = c2997b2;
                                                c2997b4.getClass();
                                                if (!task.m()) {
                                                    c2997b4.c("status", "Failed to disconnect.");
                                                    break;
                                                } else {
                                                    l lVar2 = (l) c2997b4.f42666e.f693e;
                                                    Objects.requireNonNull(lVar2);
                                                    lVar2.c();
                                                    c2997b4.f42666e = null;
                                                    break;
                                                }
                                            default:
                                                c2997b2.h(task);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        case 2:
                            Yh.h hVar2 = new Yh.h(new ArrayList(), j10, 2);
                            C2997b c2997b3 = (C2997b) this.f42672b;
                            if (c2997b3.f42663b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            c2997b3.b("signIn", hVar2, null, null, null, null);
                            c2997b3.f42663b.startActivityForResult(c2997b3.f42664c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj2;
                            ((C2997b) this.f42672b).d((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new Yh.g(new ArrayList(), j10, 4));
                            return;
                        case 4:
                            Yh.h hVar3 = new Yh.h(new ArrayList(), j10, 3);
                            final C2997b c2997b4 = (C2997b) this.f42672b;
                            c2997b4.b("signOut", null, hVar3, null, null, null);
                            final int i12 = 0;
                            c2997b4.f42664c.e().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i12) {
                                        case 0:
                                            C2997b c2997b32 = c2997b4;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b4;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b4.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            Yh.g gVar2 = new Yh.g(new ArrayList(), j10, 5);
                            final C2997b c2997b5 = (C2997b) this.f42672b;
                            c2997b5.b("disconnect", null, gVar2, null, null, null);
                            final int i13 = 1;
                            c2997b5.f42664c.d().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i13) {
                                        case 0:
                                            C2997b c2997b32 = c2997b5;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b5;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b5.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            f fVar3 = this.f42672b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, Boolean.valueOf(com.google.android.gms.auth.api.signin.a.b(((C2997b) fVar3).f42662a) != null));
                            } catch (Throwable th3) {
                                arrayList3 = jc.g.S(th3);
                            }
                            j10.k(arrayList3);
                            return;
                        case 7:
                            f fVar4 = this.f42672b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            try {
                                C2997b c2997b6 = (C2997b) fVar4;
                                c2997b6.getClass();
                                try {
                                    AbstractC5333b.a(c2997b6.f42662a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e10) {
                                    throw new d(SentryEvent.JsonKeys.EXCEPTION, e10.getMessage());
                                }
                            } catch (Throwable th4) {
                                arrayList4 = jc.g.S(th4);
                            }
                            j10.k(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj2).get(0);
                            Yh.h hVar4 = new Yh.h(arrayList5, j10, 4);
                            C2997b c2997b7 = (C2997b) this.f42672b;
                            c2997b7.b("requestScopes", null, null, hVar4, null, null);
                            GoogleSignInAccount b8 = com.google.android.gms.auth.api.signin.a.b(c2997b7.f42662a);
                            if (b8 == null) {
                                c2997b7.c("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                if (!com.google.android.gms.auth.api.signin.a.d(b8, scope)) {
                                    arrayList6.add(scope);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                com.google.android.gms.auth.api.signin.a.e(c2997b7.f42663b, b8, (Scope[]) arrayList6.toArray(new Scope[0]));
                                return;
                            }
                            Boolean bool = Boolean.TRUE;
                            i iVar = (i) c2997b7.f42666e.f694f;
                            Objects.requireNonNull(iVar);
                            iVar.success(bool);
                            c2997b7.f42666e = null;
                            return;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.signInSilently", hVar, obj, 3);
        if (c2997b != null) {
            final int i11 = 1;
            x11.q(new Sh.b(c2997b) { // from class: di.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f f42672b;

                {
                    this.f42672b = c2997b;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i11) {
                        case 0:
                            f fVar2 = this.f42672b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                ((C2997b) fVar2).e((g) ((ArrayList) obj2).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = jc.g.S(th2);
                            }
                            j10.k(arrayList);
                            return;
                        case 1:
                            Yh.g gVar = new Yh.g(new ArrayList(), j10, 3);
                            final C2997b c2997b2 = (C2997b) this.f42672b;
                            c2997b2.b("signInSilently", gVar, null, null, null, null);
                            Task f6 = c2997b2.f42664c.f();
                            if (f6.l()) {
                                c2997b2.h(f6);
                                return;
                            } else {
                                final int i112 = 2;
                                f6.c(new InterfaceC4870f() { // from class: di.a
                                    @Override // tc.InterfaceC4870f
                                    public final void onComplete(Task task) {
                                        switch (i112) {
                                            case 0:
                                                C2997b c2997b32 = c2997b2;
                                                c2997b32.getClass();
                                                if (!task.m()) {
                                                    c2997b32.c("status", "Failed to signout.");
                                                    break;
                                                } else {
                                                    l lVar = (l) c2997b32.f42666e.f693e;
                                                    Objects.requireNonNull(lVar);
                                                    lVar.c();
                                                    c2997b32.f42666e = null;
                                                    break;
                                                }
                                            case 1:
                                                C2997b c2997b42 = c2997b2;
                                                c2997b42.getClass();
                                                if (!task.m()) {
                                                    c2997b42.c("status", "Failed to disconnect.");
                                                    break;
                                                } else {
                                                    l lVar2 = (l) c2997b42.f42666e.f693e;
                                                    Objects.requireNonNull(lVar2);
                                                    lVar2.c();
                                                    c2997b42.f42666e = null;
                                                    break;
                                                }
                                            default:
                                                c2997b2.h(task);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        case 2:
                            Yh.h hVar2 = new Yh.h(new ArrayList(), j10, 2);
                            C2997b c2997b3 = (C2997b) this.f42672b;
                            if (c2997b3.f42663b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            c2997b3.b("signIn", hVar2, null, null, null, null);
                            c2997b3.f42663b.startActivityForResult(c2997b3.f42664c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj2;
                            ((C2997b) this.f42672b).d((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new Yh.g(new ArrayList(), j10, 4));
                            return;
                        case 4:
                            Yh.h hVar3 = new Yh.h(new ArrayList(), j10, 3);
                            final C2997b c2997b4 = (C2997b) this.f42672b;
                            c2997b4.b("signOut", null, hVar3, null, null, null);
                            final int i12 = 0;
                            c2997b4.f42664c.e().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i12) {
                                        case 0:
                                            C2997b c2997b32 = c2997b4;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b4;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b4.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            Yh.g gVar2 = new Yh.g(new ArrayList(), j10, 5);
                            final C2997b c2997b5 = (C2997b) this.f42672b;
                            c2997b5.b("disconnect", null, gVar2, null, null, null);
                            final int i13 = 1;
                            c2997b5.f42664c.d().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i13) {
                                        case 0:
                                            C2997b c2997b32 = c2997b5;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b5;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b5.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            f fVar3 = this.f42672b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, Boolean.valueOf(com.google.android.gms.auth.api.signin.a.b(((C2997b) fVar3).f42662a) != null));
                            } catch (Throwable th3) {
                                arrayList3 = jc.g.S(th3);
                            }
                            j10.k(arrayList3);
                            return;
                        case 7:
                            f fVar4 = this.f42672b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            try {
                                C2997b c2997b6 = (C2997b) fVar4;
                                c2997b6.getClass();
                                try {
                                    AbstractC5333b.a(c2997b6.f42662a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e10) {
                                    throw new d(SentryEvent.JsonKeys.EXCEPTION, e10.getMessage());
                                }
                            } catch (Throwable th4) {
                                arrayList4 = jc.g.S(th4);
                            }
                            j10.k(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj2).get(0);
                            Yh.h hVar4 = new Yh.h(arrayList5, j10, 4);
                            C2997b c2997b7 = (C2997b) this.f42672b;
                            c2997b7.b("requestScopes", null, null, hVar4, null, null);
                            GoogleSignInAccount b8 = com.google.android.gms.auth.api.signin.a.b(c2997b7.f42662a);
                            if (b8 == null) {
                                c2997b7.c("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                if (!com.google.android.gms.auth.api.signin.a.d(b8, scope)) {
                                    arrayList6.add(scope);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                com.google.android.gms.auth.api.signin.a.e(c2997b7.f42663b, b8, (Scope[]) arrayList6.toArray(new Scope[0]));
                                return;
                            }
                            Boolean bool = Boolean.TRUE;
                            i iVar = (i) c2997b7.f42666e.f694f;
                            Objects.requireNonNull(iVar);
                            iVar.success(bool);
                            c2997b7.f42666e = null;
                            return;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.signIn", hVar, obj, 3);
        if (c2997b != null) {
            final int i12 = 2;
            x12.q(new Sh.b(c2997b) { // from class: di.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f f42672b;

                {
                    this.f42672b = c2997b;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i12) {
                        case 0:
                            f fVar2 = this.f42672b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                ((C2997b) fVar2).e((g) ((ArrayList) obj2).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = jc.g.S(th2);
                            }
                            j10.k(arrayList);
                            return;
                        case 1:
                            Yh.g gVar = new Yh.g(new ArrayList(), j10, 3);
                            final C2997b c2997b2 = (C2997b) this.f42672b;
                            c2997b2.b("signInSilently", gVar, null, null, null, null);
                            Task f6 = c2997b2.f42664c.f();
                            if (f6.l()) {
                                c2997b2.h(f6);
                                return;
                            } else {
                                final int i112 = 2;
                                f6.c(new InterfaceC4870f() { // from class: di.a
                                    @Override // tc.InterfaceC4870f
                                    public final void onComplete(Task task) {
                                        switch (i112) {
                                            case 0:
                                                C2997b c2997b32 = c2997b2;
                                                c2997b32.getClass();
                                                if (!task.m()) {
                                                    c2997b32.c("status", "Failed to signout.");
                                                    break;
                                                } else {
                                                    l lVar = (l) c2997b32.f42666e.f693e;
                                                    Objects.requireNonNull(lVar);
                                                    lVar.c();
                                                    c2997b32.f42666e = null;
                                                    break;
                                                }
                                            case 1:
                                                C2997b c2997b42 = c2997b2;
                                                c2997b42.getClass();
                                                if (!task.m()) {
                                                    c2997b42.c("status", "Failed to disconnect.");
                                                    break;
                                                } else {
                                                    l lVar2 = (l) c2997b42.f42666e.f693e;
                                                    Objects.requireNonNull(lVar2);
                                                    lVar2.c();
                                                    c2997b42.f42666e = null;
                                                    break;
                                                }
                                            default:
                                                c2997b2.h(task);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        case 2:
                            Yh.h hVar2 = new Yh.h(new ArrayList(), j10, 2);
                            C2997b c2997b3 = (C2997b) this.f42672b;
                            if (c2997b3.f42663b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            c2997b3.b("signIn", hVar2, null, null, null, null);
                            c2997b3.f42663b.startActivityForResult(c2997b3.f42664c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj2;
                            ((C2997b) this.f42672b).d((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new Yh.g(new ArrayList(), j10, 4));
                            return;
                        case 4:
                            Yh.h hVar3 = new Yh.h(new ArrayList(), j10, 3);
                            final C2997b c2997b4 = (C2997b) this.f42672b;
                            c2997b4.b("signOut", null, hVar3, null, null, null);
                            final int i122 = 0;
                            c2997b4.f42664c.e().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i122) {
                                        case 0:
                                            C2997b c2997b32 = c2997b4;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b4;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b4.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            Yh.g gVar2 = new Yh.g(new ArrayList(), j10, 5);
                            final C2997b c2997b5 = (C2997b) this.f42672b;
                            c2997b5.b("disconnect", null, gVar2, null, null, null);
                            final int i13 = 1;
                            c2997b5.f42664c.d().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i13) {
                                        case 0:
                                            C2997b c2997b32 = c2997b5;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b5;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b5.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            f fVar3 = this.f42672b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, Boolean.valueOf(com.google.android.gms.auth.api.signin.a.b(((C2997b) fVar3).f42662a) != null));
                            } catch (Throwable th3) {
                                arrayList3 = jc.g.S(th3);
                            }
                            j10.k(arrayList3);
                            return;
                        case 7:
                            f fVar4 = this.f42672b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            try {
                                C2997b c2997b6 = (C2997b) fVar4;
                                c2997b6.getClass();
                                try {
                                    AbstractC5333b.a(c2997b6.f42662a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e10) {
                                    throw new d(SentryEvent.JsonKeys.EXCEPTION, e10.getMessage());
                                }
                            } catch (Throwable th4) {
                                arrayList4 = jc.g.S(th4);
                            }
                            j10.k(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj2).get(0);
                            Yh.h hVar4 = new Yh.h(arrayList5, j10, 4);
                            C2997b c2997b7 = (C2997b) this.f42672b;
                            c2997b7.b("requestScopes", null, null, hVar4, null, null);
                            GoogleSignInAccount b8 = com.google.android.gms.auth.api.signin.a.b(c2997b7.f42662a);
                            if (b8 == null) {
                                c2997b7.c("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                if (!com.google.android.gms.auth.api.signin.a.d(b8, scope)) {
                                    arrayList6.add(scope);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                com.google.android.gms.auth.api.signin.a.e(c2997b7.f42663b, b8, (Scope[]) arrayList6.toArray(new Scope[0]));
                                return;
                            }
                            Boolean bool = Boolean.TRUE;
                            i iVar = (i) c2997b7.f42666e.f694f;
                            Objects.requireNonNull(iVar);
                            iVar.success(bool);
                            c2997b7.f42666e = null;
                            return;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.getAccessToken", hVar, b7, 3);
        if (c2997b != null) {
            final int i13 = 3;
            x13.q(new Sh.b(c2997b) { // from class: di.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f f42672b;

                {
                    this.f42672b = c2997b;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i13) {
                        case 0:
                            f fVar2 = this.f42672b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                ((C2997b) fVar2).e((g) ((ArrayList) obj2).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = jc.g.S(th2);
                            }
                            j10.k(arrayList);
                            return;
                        case 1:
                            Yh.g gVar = new Yh.g(new ArrayList(), j10, 3);
                            final C2997b c2997b2 = (C2997b) this.f42672b;
                            c2997b2.b("signInSilently", gVar, null, null, null, null);
                            Task f6 = c2997b2.f42664c.f();
                            if (f6.l()) {
                                c2997b2.h(f6);
                                return;
                            } else {
                                final int i112 = 2;
                                f6.c(new InterfaceC4870f() { // from class: di.a
                                    @Override // tc.InterfaceC4870f
                                    public final void onComplete(Task task) {
                                        switch (i112) {
                                            case 0:
                                                C2997b c2997b32 = c2997b2;
                                                c2997b32.getClass();
                                                if (!task.m()) {
                                                    c2997b32.c("status", "Failed to signout.");
                                                    break;
                                                } else {
                                                    l lVar = (l) c2997b32.f42666e.f693e;
                                                    Objects.requireNonNull(lVar);
                                                    lVar.c();
                                                    c2997b32.f42666e = null;
                                                    break;
                                                }
                                            case 1:
                                                C2997b c2997b42 = c2997b2;
                                                c2997b42.getClass();
                                                if (!task.m()) {
                                                    c2997b42.c("status", "Failed to disconnect.");
                                                    break;
                                                } else {
                                                    l lVar2 = (l) c2997b42.f42666e.f693e;
                                                    Objects.requireNonNull(lVar2);
                                                    lVar2.c();
                                                    c2997b42.f42666e = null;
                                                    break;
                                                }
                                            default:
                                                c2997b2.h(task);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        case 2:
                            Yh.h hVar2 = new Yh.h(new ArrayList(), j10, 2);
                            C2997b c2997b3 = (C2997b) this.f42672b;
                            if (c2997b3.f42663b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            c2997b3.b("signIn", hVar2, null, null, null, null);
                            c2997b3.f42663b.startActivityForResult(c2997b3.f42664c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj2;
                            ((C2997b) this.f42672b).d((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new Yh.g(new ArrayList(), j10, 4));
                            return;
                        case 4:
                            Yh.h hVar3 = new Yh.h(new ArrayList(), j10, 3);
                            final C2997b c2997b4 = (C2997b) this.f42672b;
                            c2997b4.b("signOut", null, hVar3, null, null, null);
                            final int i122 = 0;
                            c2997b4.f42664c.e().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i122) {
                                        case 0:
                                            C2997b c2997b32 = c2997b4;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b4;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b4.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            Yh.g gVar2 = new Yh.g(new ArrayList(), j10, 5);
                            final C2997b c2997b5 = (C2997b) this.f42672b;
                            c2997b5.b("disconnect", null, gVar2, null, null, null);
                            final int i132 = 1;
                            c2997b5.f42664c.d().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i132) {
                                        case 0:
                                            C2997b c2997b32 = c2997b5;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b5;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b5.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            f fVar3 = this.f42672b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, Boolean.valueOf(com.google.android.gms.auth.api.signin.a.b(((C2997b) fVar3).f42662a) != null));
                            } catch (Throwable th3) {
                                arrayList3 = jc.g.S(th3);
                            }
                            j10.k(arrayList3);
                            return;
                        case 7:
                            f fVar4 = this.f42672b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            try {
                                C2997b c2997b6 = (C2997b) fVar4;
                                c2997b6.getClass();
                                try {
                                    AbstractC5333b.a(c2997b6.f42662a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e10) {
                                    throw new d(SentryEvent.JsonKeys.EXCEPTION, e10.getMessage());
                                }
                            } catch (Throwable th4) {
                                arrayList4 = jc.g.S(th4);
                            }
                            j10.k(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj2).get(0);
                            Yh.h hVar4 = new Yh.h(arrayList5, j10, 4);
                            C2997b c2997b7 = (C2997b) this.f42672b;
                            c2997b7.b("requestScopes", null, null, hVar4, null, null);
                            GoogleSignInAccount b8 = com.google.android.gms.auth.api.signin.a.b(c2997b7.f42662a);
                            if (b8 == null) {
                                c2997b7.c("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                if (!com.google.android.gms.auth.api.signin.a.d(b8, scope)) {
                                    arrayList6.add(scope);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                com.google.android.gms.auth.api.signin.a.e(c2997b7.f42663b, b8, (Scope[]) arrayList6.toArray(new Scope[0]));
                                return;
                            }
                            Boolean bool = Boolean.TRUE;
                            i iVar = (i) c2997b7.f42666e.f694f;
                            Objects.requireNonNull(iVar);
                            iVar.success(bool);
                            c2997b7.f42666e = null;
                            return;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.signOut", hVar, obj, 3);
        if (c2997b != null) {
            final int i14 = 4;
            x14.q(new Sh.b(c2997b) { // from class: di.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f f42672b;

                {
                    this.f42672b = c2997b;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i14) {
                        case 0:
                            f fVar2 = this.f42672b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                ((C2997b) fVar2).e((g) ((ArrayList) obj2).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = jc.g.S(th2);
                            }
                            j10.k(arrayList);
                            return;
                        case 1:
                            Yh.g gVar = new Yh.g(new ArrayList(), j10, 3);
                            final C2997b c2997b2 = (C2997b) this.f42672b;
                            c2997b2.b("signInSilently", gVar, null, null, null, null);
                            Task f6 = c2997b2.f42664c.f();
                            if (f6.l()) {
                                c2997b2.h(f6);
                                return;
                            } else {
                                final int i112 = 2;
                                f6.c(new InterfaceC4870f() { // from class: di.a
                                    @Override // tc.InterfaceC4870f
                                    public final void onComplete(Task task) {
                                        switch (i112) {
                                            case 0:
                                                C2997b c2997b32 = c2997b2;
                                                c2997b32.getClass();
                                                if (!task.m()) {
                                                    c2997b32.c("status", "Failed to signout.");
                                                    break;
                                                } else {
                                                    l lVar = (l) c2997b32.f42666e.f693e;
                                                    Objects.requireNonNull(lVar);
                                                    lVar.c();
                                                    c2997b32.f42666e = null;
                                                    break;
                                                }
                                            case 1:
                                                C2997b c2997b42 = c2997b2;
                                                c2997b42.getClass();
                                                if (!task.m()) {
                                                    c2997b42.c("status", "Failed to disconnect.");
                                                    break;
                                                } else {
                                                    l lVar2 = (l) c2997b42.f42666e.f693e;
                                                    Objects.requireNonNull(lVar2);
                                                    lVar2.c();
                                                    c2997b42.f42666e = null;
                                                    break;
                                                }
                                            default:
                                                c2997b2.h(task);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        case 2:
                            Yh.h hVar2 = new Yh.h(new ArrayList(), j10, 2);
                            C2997b c2997b3 = (C2997b) this.f42672b;
                            if (c2997b3.f42663b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            c2997b3.b("signIn", hVar2, null, null, null, null);
                            c2997b3.f42663b.startActivityForResult(c2997b3.f42664c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj2;
                            ((C2997b) this.f42672b).d((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new Yh.g(new ArrayList(), j10, 4));
                            return;
                        case 4:
                            Yh.h hVar3 = new Yh.h(new ArrayList(), j10, 3);
                            final C2997b c2997b4 = (C2997b) this.f42672b;
                            c2997b4.b("signOut", null, hVar3, null, null, null);
                            final int i122 = 0;
                            c2997b4.f42664c.e().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i122) {
                                        case 0:
                                            C2997b c2997b32 = c2997b4;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b4;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b4.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            Yh.g gVar2 = new Yh.g(new ArrayList(), j10, 5);
                            final C2997b c2997b5 = (C2997b) this.f42672b;
                            c2997b5.b("disconnect", null, gVar2, null, null, null);
                            final int i132 = 1;
                            c2997b5.f42664c.d().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i132) {
                                        case 0:
                                            C2997b c2997b32 = c2997b5;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b5;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b5.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            f fVar3 = this.f42672b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, Boolean.valueOf(com.google.android.gms.auth.api.signin.a.b(((C2997b) fVar3).f42662a) != null));
                            } catch (Throwable th3) {
                                arrayList3 = jc.g.S(th3);
                            }
                            j10.k(arrayList3);
                            return;
                        case 7:
                            f fVar4 = this.f42672b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            try {
                                C2997b c2997b6 = (C2997b) fVar4;
                                c2997b6.getClass();
                                try {
                                    AbstractC5333b.a(c2997b6.f42662a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e10) {
                                    throw new d(SentryEvent.JsonKeys.EXCEPTION, e10.getMessage());
                                }
                            } catch (Throwable th4) {
                                arrayList4 = jc.g.S(th4);
                            }
                            j10.k(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj2).get(0);
                            Yh.h hVar4 = new Yh.h(arrayList5, j10, 4);
                            C2997b c2997b7 = (C2997b) this.f42672b;
                            c2997b7.b("requestScopes", null, null, hVar4, null, null);
                            GoogleSignInAccount b8 = com.google.android.gms.auth.api.signin.a.b(c2997b7.f42662a);
                            if (b8 == null) {
                                c2997b7.c("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                if (!com.google.android.gms.auth.api.signin.a.d(b8, scope)) {
                                    arrayList6.add(scope);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                com.google.android.gms.auth.api.signin.a.e(c2997b7.f42663b, b8, (Scope[]) arrayList6.toArray(new Scope[0]));
                                return;
                            }
                            Boolean bool = Boolean.TRUE;
                            i iVar = (i) c2997b7.f42666e.f694f;
                            Objects.requireNonNull(iVar);
                            iVar.success(bool);
                            c2997b7.f42666e = null;
                            return;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.disconnect", hVar, obj, 3);
        if (c2997b != null) {
            final int i15 = 5;
            x15.q(new Sh.b(c2997b) { // from class: di.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f f42672b;

                {
                    this.f42672b = c2997b;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i15) {
                        case 0:
                            f fVar2 = this.f42672b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                ((C2997b) fVar2).e((g) ((ArrayList) obj2).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = jc.g.S(th2);
                            }
                            j10.k(arrayList);
                            return;
                        case 1:
                            Yh.g gVar = new Yh.g(new ArrayList(), j10, 3);
                            final C2997b c2997b2 = (C2997b) this.f42672b;
                            c2997b2.b("signInSilently", gVar, null, null, null, null);
                            Task f6 = c2997b2.f42664c.f();
                            if (f6.l()) {
                                c2997b2.h(f6);
                                return;
                            } else {
                                final int i112 = 2;
                                f6.c(new InterfaceC4870f() { // from class: di.a
                                    @Override // tc.InterfaceC4870f
                                    public final void onComplete(Task task) {
                                        switch (i112) {
                                            case 0:
                                                C2997b c2997b32 = c2997b2;
                                                c2997b32.getClass();
                                                if (!task.m()) {
                                                    c2997b32.c("status", "Failed to signout.");
                                                    break;
                                                } else {
                                                    l lVar = (l) c2997b32.f42666e.f693e;
                                                    Objects.requireNonNull(lVar);
                                                    lVar.c();
                                                    c2997b32.f42666e = null;
                                                    break;
                                                }
                                            case 1:
                                                C2997b c2997b42 = c2997b2;
                                                c2997b42.getClass();
                                                if (!task.m()) {
                                                    c2997b42.c("status", "Failed to disconnect.");
                                                    break;
                                                } else {
                                                    l lVar2 = (l) c2997b42.f42666e.f693e;
                                                    Objects.requireNonNull(lVar2);
                                                    lVar2.c();
                                                    c2997b42.f42666e = null;
                                                    break;
                                                }
                                            default:
                                                c2997b2.h(task);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        case 2:
                            Yh.h hVar2 = new Yh.h(new ArrayList(), j10, 2);
                            C2997b c2997b3 = (C2997b) this.f42672b;
                            if (c2997b3.f42663b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            c2997b3.b("signIn", hVar2, null, null, null, null);
                            c2997b3.f42663b.startActivityForResult(c2997b3.f42664c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj2;
                            ((C2997b) this.f42672b).d((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new Yh.g(new ArrayList(), j10, 4));
                            return;
                        case 4:
                            Yh.h hVar3 = new Yh.h(new ArrayList(), j10, 3);
                            final C2997b c2997b4 = (C2997b) this.f42672b;
                            c2997b4.b("signOut", null, hVar3, null, null, null);
                            final int i122 = 0;
                            c2997b4.f42664c.e().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i122) {
                                        case 0:
                                            C2997b c2997b32 = c2997b4;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b4;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b4.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            Yh.g gVar2 = new Yh.g(new ArrayList(), j10, 5);
                            final C2997b c2997b5 = (C2997b) this.f42672b;
                            c2997b5.b("disconnect", null, gVar2, null, null, null);
                            final int i132 = 1;
                            c2997b5.f42664c.d().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i132) {
                                        case 0:
                                            C2997b c2997b32 = c2997b5;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b5;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b5.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            f fVar3 = this.f42672b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, Boolean.valueOf(com.google.android.gms.auth.api.signin.a.b(((C2997b) fVar3).f42662a) != null));
                            } catch (Throwable th3) {
                                arrayList3 = jc.g.S(th3);
                            }
                            j10.k(arrayList3);
                            return;
                        case 7:
                            f fVar4 = this.f42672b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            try {
                                C2997b c2997b6 = (C2997b) fVar4;
                                c2997b6.getClass();
                                try {
                                    AbstractC5333b.a(c2997b6.f42662a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e10) {
                                    throw new d(SentryEvent.JsonKeys.EXCEPTION, e10.getMessage());
                                }
                            } catch (Throwable th4) {
                                arrayList4 = jc.g.S(th4);
                            }
                            j10.k(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj2).get(0);
                            Yh.h hVar4 = new Yh.h(arrayList5, j10, 4);
                            C2997b c2997b7 = (C2997b) this.f42672b;
                            c2997b7.b("requestScopes", null, null, hVar4, null, null);
                            GoogleSignInAccount b8 = com.google.android.gms.auth.api.signin.a.b(c2997b7.f42662a);
                            if (b8 == null) {
                                c2997b7.c("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                if (!com.google.android.gms.auth.api.signin.a.d(b8, scope)) {
                                    arrayList6.add(scope);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                com.google.android.gms.auth.api.signin.a.e(c2997b7.f42663b, b8, (Scope[]) arrayList6.toArray(new Scope[0]));
                                return;
                            }
                            Boolean bool = Boolean.TRUE;
                            i iVar = (i) c2997b7.f42666e.f694f;
                            Objects.requireNonNull(iVar);
                            iVar.success(bool);
                            c2997b7.f42666e = null;
                            return;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        X x16 = new X(fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.isSignedIn", hVar, obj, 3);
        if (c2997b != null) {
            final int i16 = 6;
            x16.q(new Sh.b(c2997b) { // from class: di.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f f42672b;

                {
                    this.f42672b = c2997b;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i16) {
                        case 0:
                            f fVar2 = this.f42672b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                ((C2997b) fVar2).e((g) ((ArrayList) obj2).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = jc.g.S(th2);
                            }
                            j10.k(arrayList);
                            return;
                        case 1:
                            Yh.g gVar = new Yh.g(new ArrayList(), j10, 3);
                            final C2997b c2997b2 = (C2997b) this.f42672b;
                            c2997b2.b("signInSilently", gVar, null, null, null, null);
                            Task f6 = c2997b2.f42664c.f();
                            if (f6.l()) {
                                c2997b2.h(f6);
                                return;
                            } else {
                                final int i112 = 2;
                                f6.c(new InterfaceC4870f() { // from class: di.a
                                    @Override // tc.InterfaceC4870f
                                    public final void onComplete(Task task) {
                                        switch (i112) {
                                            case 0:
                                                C2997b c2997b32 = c2997b2;
                                                c2997b32.getClass();
                                                if (!task.m()) {
                                                    c2997b32.c("status", "Failed to signout.");
                                                    break;
                                                } else {
                                                    l lVar = (l) c2997b32.f42666e.f693e;
                                                    Objects.requireNonNull(lVar);
                                                    lVar.c();
                                                    c2997b32.f42666e = null;
                                                    break;
                                                }
                                            case 1:
                                                C2997b c2997b42 = c2997b2;
                                                c2997b42.getClass();
                                                if (!task.m()) {
                                                    c2997b42.c("status", "Failed to disconnect.");
                                                    break;
                                                } else {
                                                    l lVar2 = (l) c2997b42.f42666e.f693e;
                                                    Objects.requireNonNull(lVar2);
                                                    lVar2.c();
                                                    c2997b42.f42666e = null;
                                                    break;
                                                }
                                            default:
                                                c2997b2.h(task);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        case 2:
                            Yh.h hVar2 = new Yh.h(new ArrayList(), j10, 2);
                            C2997b c2997b3 = (C2997b) this.f42672b;
                            if (c2997b3.f42663b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            c2997b3.b("signIn", hVar2, null, null, null, null);
                            c2997b3.f42663b.startActivityForResult(c2997b3.f42664c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj2;
                            ((C2997b) this.f42672b).d((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new Yh.g(new ArrayList(), j10, 4));
                            return;
                        case 4:
                            Yh.h hVar3 = new Yh.h(new ArrayList(), j10, 3);
                            final C2997b c2997b4 = (C2997b) this.f42672b;
                            c2997b4.b("signOut", null, hVar3, null, null, null);
                            final int i122 = 0;
                            c2997b4.f42664c.e().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i122) {
                                        case 0:
                                            C2997b c2997b32 = c2997b4;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b4;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b4.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            Yh.g gVar2 = new Yh.g(new ArrayList(), j10, 5);
                            final C2997b c2997b5 = (C2997b) this.f42672b;
                            c2997b5.b("disconnect", null, gVar2, null, null, null);
                            final int i132 = 1;
                            c2997b5.f42664c.d().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i132) {
                                        case 0:
                                            C2997b c2997b32 = c2997b5;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b5;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b5.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            f fVar3 = this.f42672b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, Boolean.valueOf(com.google.android.gms.auth.api.signin.a.b(((C2997b) fVar3).f42662a) != null));
                            } catch (Throwable th3) {
                                arrayList3 = jc.g.S(th3);
                            }
                            j10.k(arrayList3);
                            return;
                        case 7:
                            f fVar4 = this.f42672b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            try {
                                C2997b c2997b6 = (C2997b) fVar4;
                                c2997b6.getClass();
                                try {
                                    AbstractC5333b.a(c2997b6.f42662a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e10) {
                                    throw new d(SentryEvent.JsonKeys.EXCEPTION, e10.getMessage());
                                }
                            } catch (Throwable th4) {
                                arrayList4 = jc.g.S(th4);
                            }
                            j10.k(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj2).get(0);
                            Yh.h hVar4 = new Yh.h(arrayList5, j10, 4);
                            C2997b c2997b7 = (C2997b) this.f42672b;
                            c2997b7.b("requestScopes", null, null, hVar4, null, null);
                            GoogleSignInAccount b8 = com.google.android.gms.auth.api.signin.a.b(c2997b7.f42662a);
                            if (b8 == null) {
                                c2997b7.c("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                if (!com.google.android.gms.auth.api.signin.a.d(b8, scope)) {
                                    arrayList6.add(scope);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                com.google.android.gms.auth.api.signin.a.e(c2997b7.f42663b, b8, (Scope[]) arrayList6.toArray(new Scope[0]));
                                return;
                            }
                            Boolean bool = Boolean.TRUE;
                            i iVar = (i) c2997b7.f42666e.f694f;
                            Objects.requireNonNull(iVar);
                            iVar.success(bool);
                            c2997b7.f42666e = null;
                            return;
                    }
                }
            });
        } else {
            x16.q(null);
        }
        X x17 = new X(fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.clearAuthCache", hVar, b7, 3);
        if (c2997b != null) {
            final int i17 = 7;
            x17.q(new Sh.b(c2997b) { // from class: di.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f f42672b;

                {
                    this.f42672b = c2997b;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i17) {
                        case 0:
                            f fVar2 = this.f42672b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                ((C2997b) fVar2).e((g) ((ArrayList) obj2).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = jc.g.S(th2);
                            }
                            j10.k(arrayList);
                            return;
                        case 1:
                            Yh.g gVar = new Yh.g(new ArrayList(), j10, 3);
                            final C2997b c2997b2 = (C2997b) this.f42672b;
                            c2997b2.b("signInSilently", gVar, null, null, null, null);
                            Task f6 = c2997b2.f42664c.f();
                            if (f6.l()) {
                                c2997b2.h(f6);
                                return;
                            } else {
                                final int i112 = 2;
                                f6.c(new InterfaceC4870f() { // from class: di.a
                                    @Override // tc.InterfaceC4870f
                                    public final void onComplete(Task task) {
                                        switch (i112) {
                                            case 0:
                                                C2997b c2997b32 = c2997b2;
                                                c2997b32.getClass();
                                                if (!task.m()) {
                                                    c2997b32.c("status", "Failed to signout.");
                                                    break;
                                                } else {
                                                    l lVar = (l) c2997b32.f42666e.f693e;
                                                    Objects.requireNonNull(lVar);
                                                    lVar.c();
                                                    c2997b32.f42666e = null;
                                                    break;
                                                }
                                            case 1:
                                                C2997b c2997b42 = c2997b2;
                                                c2997b42.getClass();
                                                if (!task.m()) {
                                                    c2997b42.c("status", "Failed to disconnect.");
                                                    break;
                                                } else {
                                                    l lVar2 = (l) c2997b42.f42666e.f693e;
                                                    Objects.requireNonNull(lVar2);
                                                    lVar2.c();
                                                    c2997b42.f42666e = null;
                                                    break;
                                                }
                                            default:
                                                c2997b2.h(task);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        case 2:
                            Yh.h hVar2 = new Yh.h(new ArrayList(), j10, 2);
                            C2997b c2997b3 = (C2997b) this.f42672b;
                            if (c2997b3.f42663b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            c2997b3.b("signIn", hVar2, null, null, null, null);
                            c2997b3.f42663b.startActivityForResult(c2997b3.f42664c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj2;
                            ((C2997b) this.f42672b).d((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new Yh.g(new ArrayList(), j10, 4));
                            return;
                        case 4:
                            Yh.h hVar3 = new Yh.h(new ArrayList(), j10, 3);
                            final C2997b c2997b4 = (C2997b) this.f42672b;
                            c2997b4.b("signOut", null, hVar3, null, null, null);
                            final int i122 = 0;
                            c2997b4.f42664c.e().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i122) {
                                        case 0:
                                            C2997b c2997b32 = c2997b4;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b4;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b4.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            Yh.g gVar2 = new Yh.g(new ArrayList(), j10, 5);
                            final C2997b c2997b5 = (C2997b) this.f42672b;
                            c2997b5.b("disconnect", null, gVar2, null, null, null);
                            final int i132 = 1;
                            c2997b5.f42664c.d().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i132) {
                                        case 0:
                                            C2997b c2997b32 = c2997b5;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b5;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b5.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            f fVar3 = this.f42672b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, Boolean.valueOf(com.google.android.gms.auth.api.signin.a.b(((C2997b) fVar3).f42662a) != null));
                            } catch (Throwable th3) {
                                arrayList3 = jc.g.S(th3);
                            }
                            j10.k(arrayList3);
                            return;
                        case 7:
                            f fVar4 = this.f42672b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            try {
                                C2997b c2997b6 = (C2997b) fVar4;
                                c2997b6.getClass();
                                try {
                                    AbstractC5333b.a(c2997b6.f42662a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e10) {
                                    throw new d(SentryEvent.JsonKeys.EXCEPTION, e10.getMessage());
                                }
                            } catch (Throwable th4) {
                                arrayList4 = jc.g.S(th4);
                            }
                            j10.k(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj2).get(0);
                            Yh.h hVar4 = new Yh.h(arrayList5, j10, 4);
                            C2997b c2997b7 = (C2997b) this.f42672b;
                            c2997b7.b("requestScopes", null, null, hVar4, null, null);
                            GoogleSignInAccount b8 = com.google.android.gms.auth.api.signin.a.b(c2997b7.f42662a);
                            if (b8 == null) {
                                c2997b7.c("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                if (!com.google.android.gms.auth.api.signin.a.d(b8, scope)) {
                                    arrayList6.add(scope);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                com.google.android.gms.auth.api.signin.a.e(c2997b7.f42663b, b8, (Scope[]) arrayList6.toArray(new Scope[0]));
                                return;
                            }
                            Boolean bool = Boolean.TRUE;
                            i iVar = (i) c2997b7.f42666e.f694f;
                            Objects.requireNonNull(iVar);
                            iVar.success(bool);
                            c2997b7.f42666e = null;
                            return;
                    }
                }
            });
        } else {
            x17.q(null);
        }
        X x18 = new X(fVar, "dev.flutter.pigeon.google_sign_in_android.GoogleSignInApi.requestScopes", hVar, obj, 3);
        if (c2997b == null) {
            x18.q(null);
        } else {
            final int i18 = 8;
            x18.q(new Sh.b(c2997b) { // from class: di.e

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f f42672b;

                {
                    this.f42672b = c2997b;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i18) {
                        case 0:
                            f fVar2 = this.f42672b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                ((C2997b) fVar2).e((g) ((ArrayList) obj2).get(0));
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = jc.g.S(th2);
                            }
                            j10.k(arrayList);
                            return;
                        case 1:
                            Yh.g gVar = new Yh.g(new ArrayList(), j10, 3);
                            final C2997b c2997b2 = (C2997b) this.f42672b;
                            c2997b2.b("signInSilently", gVar, null, null, null, null);
                            Task f6 = c2997b2.f42664c.f();
                            if (f6.l()) {
                                c2997b2.h(f6);
                                return;
                            } else {
                                final int i112 = 2;
                                f6.c(new InterfaceC4870f() { // from class: di.a
                                    @Override // tc.InterfaceC4870f
                                    public final void onComplete(Task task) {
                                        switch (i112) {
                                            case 0:
                                                C2997b c2997b32 = c2997b2;
                                                c2997b32.getClass();
                                                if (!task.m()) {
                                                    c2997b32.c("status", "Failed to signout.");
                                                    break;
                                                } else {
                                                    l lVar = (l) c2997b32.f42666e.f693e;
                                                    Objects.requireNonNull(lVar);
                                                    lVar.c();
                                                    c2997b32.f42666e = null;
                                                    break;
                                                }
                                            case 1:
                                                C2997b c2997b42 = c2997b2;
                                                c2997b42.getClass();
                                                if (!task.m()) {
                                                    c2997b42.c("status", "Failed to disconnect.");
                                                    break;
                                                } else {
                                                    l lVar2 = (l) c2997b42.f42666e.f693e;
                                                    Objects.requireNonNull(lVar2);
                                                    lVar2.c();
                                                    c2997b42.f42666e = null;
                                                    break;
                                                }
                                            default:
                                                c2997b2.h(task);
                                                break;
                                        }
                                    }
                                });
                                return;
                            }
                        case 2:
                            Yh.h hVar2 = new Yh.h(new ArrayList(), j10, 2);
                            C2997b c2997b3 = (C2997b) this.f42672b;
                            if (c2997b3.f42663b == null) {
                                throw new IllegalStateException("signIn needs a foreground activity");
                            }
                            c2997b3.b("signIn", hVar2, null, null, null, null);
                            c2997b3.f42663b.startActivityForResult(c2997b3.f42664c.c(), 53293);
                            return;
                        case 3:
                            ArrayList arrayList2 = (ArrayList) obj2;
                            ((C2997b) this.f42672b).d((String) arrayList2.get(0), (Boolean) arrayList2.get(1), new Yh.g(new ArrayList(), j10, 4));
                            return;
                        case 4:
                            Yh.h hVar3 = new Yh.h(new ArrayList(), j10, 3);
                            final C2997b c2997b4 = (C2997b) this.f42672b;
                            c2997b4.b("signOut", null, hVar3, null, null, null);
                            final int i122 = 0;
                            c2997b4.f42664c.e().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i122) {
                                        case 0:
                                            C2997b c2997b32 = c2997b4;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b4;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b4.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 5:
                            Yh.g gVar2 = new Yh.g(new ArrayList(), j10, 5);
                            final C2997b c2997b5 = (C2997b) this.f42672b;
                            c2997b5.b("disconnect", null, gVar2, null, null, null);
                            final int i132 = 1;
                            c2997b5.f42664c.d().c(new InterfaceC4870f() { // from class: di.a
                                @Override // tc.InterfaceC4870f
                                public final void onComplete(Task task) {
                                    switch (i132) {
                                        case 0:
                                            C2997b c2997b32 = c2997b5;
                                            c2997b32.getClass();
                                            if (!task.m()) {
                                                c2997b32.c("status", "Failed to signout.");
                                                break;
                                            } else {
                                                l lVar = (l) c2997b32.f42666e.f693e;
                                                Objects.requireNonNull(lVar);
                                                lVar.c();
                                                c2997b32.f42666e = null;
                                                break;
                                            }
                                        case 1:
                                            C2997b c2997b42 = c2997b5;
                                            c2997b42.getClass();
                                            if (!task.m()) {
                                                c2997b42.c("status", "Failed to disconnect.");
                                                break;
                                            } else {
                                                l lVar2 = (l) c2997b42.f42666e.f693e;
                                                Objects.requireNonNull(lVar2);
                                                lVar2.c();
                                                c2997b42.f42666e = null;
                                                break;
                                            }
                                        default:
                                            c2997b5.h(task);
                                            break;
                                    }
                                }
                            });
                            return;
                        case 6:
                            f fVar3 = this.f42672b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                arrayList3.add(0, Boolean.valueOf(com.google.android.gms.auth.api.signin.a.b(((C2997b) fVar3).f42662a) != null));
                            } catch (Throwable th3) {
                                arrayList3 = jc.g.S(th3);
                            }
                            j10.k(arrayList3);
                            return;
                        case 7:
                            f fVar4 = this.f42672b;
                            ArrayList arrayList4 = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            try {
                                C2997b c2997b6 = (C2997b) fVar4;
                                c2997b6.getClass();
                                try {
                                    AbstractC5333b.a(c2997b6.f42662a, str);
                                    arrayList4.add(0, null);
                                } catch (Exception e10) {
                                    throw new d(SentryEvent.JsonKeys.EXCEPTION, e10.getMessage());
                                }
                            } catch (Throwable th4) {
                                arrayList4 = jc.g.S(th4);
                            }
                            j10.k(arrayList4);
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            List list = (List) ((ArrayList) obj2).get(0);
                            Yh.h hVar4 = new Yh.h(arrayList5, j10, 4);
                            C2997b c2997b7 = (C2997b) this.f42672b;
                            c2997b7.b("requestScopes", null, null, hVar4, null, null);
                            GoogleSignInAccount b8 = com.google.android.gms.auth.api.signin.a.b(c2997b7.f42662a);
                            if (b8 == null) {
                                c2997b7.c("sign_in_required", "No account to grant scopes.");
                                return;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                Scope scope = new Scope(1, (String) it.next());
                                if (!com.google.android.gms.auth.api.signin.a.d(b8, scope)) {
                                    arrayList6.add(scope);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                com.google.android.gms.auth.api.signin.a.e(c2997b7.f42663b, b8, (Scope[]) arrayList6.toArray(new Scope[0]));
                                return;
                            }
                            Boolean bool = Boolean.TRUE;
                            i iVar = (i) c2997b7.f42666e.f694f;
                            Objects.requireNonNull(iVar);
                            iVar.success(bool);
                            c2997b7.f42666e = null;
                            return;
                    }
                }
            });
        }
    }
}
