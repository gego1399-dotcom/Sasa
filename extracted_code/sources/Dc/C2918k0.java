package dc;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.util.Pair;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: dc.k0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2918k0 {

    /* renamed from: p, reason: collision with root package name */
    public static volatile C2918k0 f42143p;

    /* renamed from: a, reason: collision with root package name */
    public final Context f42145a;

    /* renamed from: b, reason: collision with root package name */
    public final sc.n f42146b;

    /* renamed from: c, reason: collision with root package name */
    public final ServiceConnectionC2937u0 f42147c;

    /* renamed from: d, reason: collision with root package name */
    public final ExecutorService f42148d;

    /* renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f42149e;

    /* renamed from: f, reason: collision with root package name */
    public final C2904d0 f42150f;

    /* renamed from: g, reason: collision with root package name */
    public final G6.e f42151g;

    /* renamed from: i, reason: collision with root package name */
    public String f42153i;

    /* renamed from: j, reason: collision with root package name */
    public String f42154j;

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f42142o = Pattern.compile("(gtm-[a-z0-9]{1,10})\\.json", 2);

    /* renamed from: q, reason: collision with root package name */
    public static final C2886E f42144q = new C2886E(3);

    /* renamed from: h, reason: collision with root package name */
    public final Object f42152h = new Object();

    /* renamed from: k, reason: collision with root package name */
    public int f42155k = 1;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedList f42156l = new LinkedList();
    public volatile boolean m = false;
    public volatile boolean n = false;

    public C2918k0(Context context, sc.n nVar, ServiceConnectionC2937u0 serviceConnectionC2937u0, ExecutorService executorService, ScheduledExecutorService scheduledExecutorService, C2904d0 c2904d0, G6.e eVar) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(nVar);
        this.f42145a = context;
        this.f42146b = nVar;
        this.f42147c = serviceConnectionC2937u0;
        this.f42148d = executorService;
        this.f42149e = scheduledExecutorService;
        this.f42150f = c2904d0;
        this.f42151g = eVar;
    }

    public static C2918k0 a(Context context, sc.n nVar) {
        C2918k0 c2918k0;
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context);
        C2918k0 c2918k02 = f42143p;
        if (c2918k02 != null) {
            return c2918k02;
        }
        synchronized (C2918k0.class) {
            try {
                c2918k0 = f42143p;
                if (c2918k0 == null) {
                    f42144q.getClass();
                    C2918k0 c2918k03 = new C2918k0(context, nVar, new ServiceConnectionC2937u0(context), AbstractC2931r0.R(context), AbstractC2935t0.f42261a, C2904d0.b(), new G6.e(context, 11));
                    f42143p = c2918k03;
                    c2918k0 = c2918k03;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2918k0;
    }

    public static boolean c(Context context) {
        try {
            ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), "com.google.android.gms.tagmanager.TagManagerService"), 0);
            if (serviceInfo != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public final Pair b() {
        Pattern pattern;
        String str;
        G6.e eVar = this.f42151g;
        AbstractC2931r0.c(2);
        String str2 = this.f42153i;
        if (str2 != null && (str = this.f42154j) != null) {
            return Pair.create(str2, str);
        }
        try {
            String[] list = eVar.f5566b.getAssets().list("containers");
            int i10 = 0;
            boolean z5 = false;
            while (true) {
                int length = list.length;
                pattern = f42142o;
                if (i10 >= length) {
                    break;
                }
                Matcher matcher = pattern.matcher(list[i10]);
                if (!matcher.matches()) {
                    AbstractC2931r0.s("Ignoring container asset " + list[i10] + " (does not match " + pattern.pattern() + ")");
                } else if (z5) {
                    String valueOf = String.valueOf(list[i10]);
                    AbstractC2931r0.s(valueOf.length() != 0 ? "Extra container asset found, will not be loaded: ".concat(valueOf) : new String("Extra container asset found, will not be loaded: "));
                } else {
                    this.f42153i = matcher.group(1);
                    String str3 = File.separator;
                    String str4 = list[i10];
                    this.f42154j = AbstractC1704b.g("containers", Rh.C.f(Rh.C.f(10, str3), str4), str3, str4);
                    String valueOf2 = String.valueOf(this.f42153i);
                    if (valueOf2.length() != 0) {
                        "Asset found for container ".concat(valueOf2);
                    }
                    AbstractC2931r0.c(2);
                    z5 = true;
                }
                i10++;
            }
            if (!z5) {
                AbstractC2931r0.s("No container asset found in /assets/containers. Checking top level /assets directory for container assets.");
                try {
                    String[] list2 = eVar.f5566b.getAssets().list("");
                    for (int i11 = 0; i11 < list2.length; i11++) {
                        Matcher matcher2 = pattern.matcher(list2[i11]);
                        if (matcher2.matches()) {
                            if (z5) {
                                String valueOf3 = String.valueOf(list2[i11]);
                                AbstractC2931r0.s(valueOf3.length() != 0 ? "Extra container asset found, will not be loaded: ".concat(valueOf3) : new String("Extra container asset found, will not be loaded: "));
                            } else {
                                String group = matcher2.group(1);
                                this.f42153i = group;
                                this.f42154j = list2[i11];
                                String valueOf4 = String.valueOf(group);
                                if (valueOf4.length() != 0) {
                                    "Asset found for container ".concat(valueOf4);
                                }
                                AbstractC2931r0.c(2);
                                AbstractC2931r0.s("Loading container assets from top level /assets directory. Please move the container asset to /assets/containers");
                                z5 = true;
                            }
                        }
                    }
                } catch (IOException e10) {
                    AbstractC2931r0.o("Failed to enumerate assets.", e10);
                    return Pair.create(null, null);
                }
            }
            return Pair.create(this.f42153i, this.f42154j);
        } catch (IOException e11) {
            AbstractC2931r0.o("Failed to enumerate assets in folder containers", e11);
            return Pair.create(null, null);
        }
    }
}
