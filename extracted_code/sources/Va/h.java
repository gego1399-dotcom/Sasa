package Va;

import Na.I;
import P2.u;
import P4.y;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import com.facebook.login.GetTokenLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.google.android.gms.common.Scopes;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class h implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f16940a;

    /* renamed from: b, reason: collision with root package name */
    public final I f16941b;

    /* renamed from: c, reason: collision with root package name */
    public Ag.b f16942c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16943d;

    /* renamed from: e, reason: collision with root package name */
    public Messenger f16944e;

    /* renamed from: f, reason: collision with root package name */
    public final int f16945f;

    /* renamed from: g, reason: collision with root package name */
    public final int f16946g;

    /* renamed from: h, reason: collision with root package name */
    public final String f16947h;

    /* renamed from: i, reason: collision with root package name */
    public final int f16948i;

    /* renamed from: j, reason: collision with root package name */
    public final String f16949j;

    public h(Context context, LoginClient.Request request) {
        Intrinsics.d(request, "request");
        String applicationId = request.f26825d;
        String str = request.f26834o;
        Intrinsics.d(applicationId, "applicationId");
        Context applicationContext = context.getApplicationContext();
        this.f16940a = applicationContext != null ? applicationContext : context;
        this.f16945f = 65536;
        this.f16946g = 65537;
        this.f16947h = applicationId;
        this.f16948i = 20121101;
        this.f16949j = str;
        this.f16941b = new I(this);
    }

    public final void a(Bundle bundle) {
        if (this.f16943d) {
            this.f16943d = false;
            Ag.b bVar = this.f16942c;
            if (bVar == null) {
                return;
            }
            GetTokenLoginMethodHandler getTokenLoginMethodHandler = (GetTokenLoginMethodHandler) bVar.f826b;
            LoginClient.Request request = (LoginClient.Request) bVar.f827c;
            Intrinsics.d(request, "$request");
            h hVar = getTokenLoginMethodHandler.f26805c;
            if (hVar != null) {
                hVar.f16942c = null;
            }
            getTokenLoginMethodHandler.f26805c = null;
            u uVar = getTokenLoginMethodHandler.d().f26814e;
            if (uVar != null) {
                View view = ((k) uVar.f12196b).f16964H;
                if (view == null) {
                    Intrinsics.k("progressBar");
                    throw null;
                }
                view.setVisibility(8);
            }
            if (bundle != null) {
                List stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
                if (stringArrayList == null) {
                    stringArrayList = CollectionsKt.emptyList();
                }
                Set<String> set = request.f26823b;
                if (set == null) {
                    set = kotlin.collections.u.f50854a;
                }
                String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
                if (set.contains(Scopes.OPEN_ID) && (string == null || string.length() == 0)) {
                    getTokenLoginMethodHandler.d().j();
                    return;
                }
                if (stringArrayList.containsAll(set)) {
                    String string2 = bundle.getString("com.facebook.platform.extra.USER_ID");
                    if (string2 != null && string2.length() != 0) {
                        getTokenLoginMethodHandler.l(request, bundle);
                        return;
                    }
                    u uVar2 = getTokenLoginMethodHandler.d().f26814e;
                    if (uVar2 != null) {
                        View view2 = ((k) uVar2.f12196b).f16964H;
                        if (view2 == null) {
                            Intrinsics.k("progressBar");
                            throw null;
                        }
                        view2.setVisibility(0);
                    }
                    String string3 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
                    if (string3 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    y.b0(new C5066c(bundle, getTokenLoginMethodHandler, request, 17), string3);
                    return;
                }
                HashSet hashSet = new HashSet();
                for (String str : set) {
                    if (!stringArrayList.contains(str)) {
                        hashSet.add(str);
                    }
                }
                if (!hashSet.isEmpty()) {
                    getTokenLoginMethodHandler.a("new_permissions", TextUtils.join(",", hashSet));
                }
                request.f26823b = hashSet;
            }
            getTokenLoginMethodHandler.d().j();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder service) {
        Intrinsics.d(name, "name");
        Intrinsics.d(service, "service");
        this.f16944e = new Messenger(service);
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f16947h);
        String str = this.f16949j;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        Message obtain = Message.obtain((Handler) null, this.f16945f);
        obtain.arg1 = this.f16948i;
        obtain.setData(bundle);
        obtain.replyTo = new Messenger(this.f16941b);
        try {
            Messenger messenger = this.f16944e;
            if (messenger == null) {
                return;
            }
            messenger.send(obtain);
        } catch (RemoteException unused) {
            a(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        Intrinsics.d(name, "name");
        this.f16944e = null;
        try {
            this.f16940a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
