package di;

import P.RunnableC0674s;
import Rh.C;
import Sh.p;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AccountType;
import com.google.android.gms.tasks.Task;
import io.sentry.SentryEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import tc.C4872h;
import yb.AbstractC5333b;

/* renamed from: di.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2997b implements p, f {

    /* renamed from: a, reason: collision with root package name */
    public final Context f42662a;

    /* renamed from: b, reason: collision with root package name */
    public Activity f42663b;

    /* renamed from: c, reason: collision with root package name */
    public Db.a f42664c;

    /* renamed from: d, reason: collision with root package name */
    public List f42665d;

    /* renamed from: e, reason: collision with root package name */
    public A8.a f42666e;

    public C2997b(Context context, io.sentry.util.g gVar) {
        this.f42662a = context;
    }

    public static boolean f(String str) {
        return str == null || str.isEmpty();
    }

    public final void b(String str, i iVar, l lVar, Yh.h hVar, i iVar2, Object obj) {
        if (this.f42666e != null) {
            throw new IllegalStateException(C.u(new StringBuilder("Concurrent operations detected: "), (String) this.f42666e.f691c, ", ", str));
        }
        this.f42666e = new A8.a(str, iVar, lVar, hVar, iVar2, obj, 8);
    }

    public final void c(String str, String str2) {
        A8.a aVar = this.f42666e;
        l lVar = (l) aVar.f693e;
        if (lVar != null) {
            lVar.a(new d(str, str2));
        } else {
            i iVar = (i) aVar.f692d;
            if (iVar == null && (iVar = (i) aVar.f694f) == null) {
                iVar = (i) aVar.f695g;
            }
            Objects.requireNonNull(iVar);
            iVar.a(new d(str, str2));
        }
        this.f42666e = null;
    }

    public final void d(String str, Boolean bool, i iVar) {
        try {
            iVar.success(AbstractC5333b.b(this.f42662a, new Account(str, AccountType.GOOGLE), "oauth2:" + String.join(" ", this.f42665d)));
        } catch (UserRecoverableAuthException e10) {
            new Handler(Looper.getMainLooper()).post(new RunnableC0674s(this, bool, iVar, e10, str));
        } catch (Exception e11) {
            iVar.a(new d(SentryEvent.JsonKeys.EXCEPTION, e11.getMessage()));
        }
    }

    public final void e(g gVar) {
        GoogleSignInOptions.Builder builder;
        int identifier;
        try {
            int ordinal = gVar.h().ordinal();
            if (ordinal == 0) {
                builder = new GoogleSignInOptions.Builder(GoogleSignInOptions.f28613k);
                builder.b();
            } else {
                if (ordinal != 1) {
                    throw new IllegalStateException("Unknown signInOption");
                }
                builder = new GoogleSignInOptions.Builder(GoogleSignInOptions.f28614l);
            }
            String g8 = gVar.g();
            if (!f(gVar.b()) && f(g8)) {
                Log.w("google_sign_in", "clientId is not supported on Android and is interpreted as serverClientId. Use serverClientId instead to suppress this warning.");
                g8 = gVar.b();
            }
            boolean f6 = f(g8);
            Context context = this.f42662a;
            if (f6 && (identifier = context.getResources().getIdentifier("default_web_client_id", "string", context.getPackageName())) != 0) {
                g8 = context.getString(identifier);
            }
            if (!f(g8)) {
                builder.c(g8);
                builder.e(g8, gVar.d().booleanValue());
            }
            List f10 = gVar.f();
            this.f42665d = f10;
            Iterator it = f10.iterator();
            while (it.hasNext()) {
                builder.d(new Scope(1, (String) it.next()), new Scope[0]);
            }
            if (!f(gVar.e())) {
                builder.g(gVar.e());
            }
            String c2 = gVar.c();
            if (!f(c2)) {
                builder.f(c2);
            }
            this.f42664c = com.google.android.gms.auth.api.signin.a.a(context, builder.a());
        } catch (Exception e10) {
            throw new d(SentryEvent.JsonKeys.EXCEPTION, e10.getMessage());
        }
    }

    public final void g(GoogleSignInAccount googleSignInAccount) {
        A8.a aVar = new A8.a(9);
        aVar.R(googleSignInAccount.R());
        aVar.S(googleSignInAccount.getId());
        aVar.T(googleSignInAccount.c0());
        aVar.W(googleSignInAccount.K0());
        aVar.Q(googleSignInAccount.f());
        if (googleSignInAccount.x0() != null) {
            aVar.U(googleSignInAccount.x0().toString());
        }
        k n = aVar.n();
        i iVar = (i) this.f42666e.f692d;
        Objects.requireNonNull(iVar);
        iVar.success(n);
        this.f42666e = null;
    }

    public final void h(Task task) {
        try {
            g((GoogleSignInAccount) task.k(Fb.c.class));
        } catch (Fb.c e10) {
            int i10 = e10.f5104a.f28743a;
            c(i10 != 4 ? i10 != 7 ? i10 != 12501 ? "sign_in_failed" : "sign_in_canceled" : "network_error" : "sign_in_required", e10.toString());
        } catch (C4872h e11) {
            c(SentryEvent.JsonKeys.EXCEPTION, e11.toString());
        }
    }

    @Override // Sh.p
    public final boolean onActivityResult(int i10, int i11, Intent intent) {
        A8.a aVar = this.f42666e;
        if (aVar != null) {
            switch (i10) {
                case 53293:
                    if (intent != null) {
                        h(com.google.android.gms.auth.api.signin.a.c(intent));
                        return true;
                    }
                    c("sign_in_failed", "Signin failed");
                    return true;
                case 53294:
                    if (i11 != -1) {
                        c("failed_to_recover_auth", "Failed attempt to recover authentication");
                        return true;
                    }
                    i iVar = (i) aVar.f695g;
                    Objects.requireNonNull(iVar);
                    Object obj = this.f42666e.f690b;
                    Objects.requireNonNull(obj);
                    this.f42666e = null;
                    d((String) obj, Boolean.FALSE, iVar);
                    return true;
                case 53295:
                    Boolean valueOf = Boolean.valueOf(i11 == -1);
                    i iVar2 = (i) this.f42666e.f694f;
                    Objects.requireNonNull(iVar2);
                    iVar2.success(valueOf);
                    this.f42666e = null;
                    return true;
            }
        }
        return false;
    }
}
