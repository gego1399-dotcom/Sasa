package wb;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import android.util.LogPrinter;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ProcessUtils;
import dc.AbstractC2932s;
import dc.C2895N;
import dc.C2907f;
import dc.C2944y;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static volatile i f56994e;

    /* renamed from: a, reason: collision with root package name */
    public final Object f56995a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f56996b;

    /* renamed from: c, reason: collision with root package name */
    public Object f56997c;

    /* renamed from: d, reason: collision with root package name */
    public Object f56998d;

    public i(Context context) {
        Context applicationContext = context.getApplicationContext();
        Preconditions.checkNotNull(applicationContext);
        this.f56995a = applicationContext;
        this.f56997c = new C2895N(this);
        new CopyOnWriteArrayList();
        new LogPrinter(4, "GA/LogCatTransport");
    }

    public static void b() {
        if (!(Thread.currentThread() instanceof h)) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public void a(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        ((C2895N) this.f56997c).submit(runnable);
    }

    public boolean c() {
        if (((Boolean) this.f56996b) == null) {
            synchronized (this) {
                try {
                    if (((Boolean) this.f56996b) == null) {
                        ApplicationInfo applicationInfo = ((Context) ((C2907f) this.f56995a).f42076a).getApplicationInfo();
                        String myProcessName = ProcessUtils.getMyProcessName();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            this.f56996b = Boolean.valueOf(str != null && str.equals(myProcessName));
                        }
                        if ((((Boolean) this.f56996b) == null || !((Boolean) this.f56996b).booleanValue()) && "com.google.android.gms.analytics".equals(myProcessName)) {
                            this.f56996b = Boolean.TRUE;
                        }
                        if (((Boolean) this.f56996b) == null) {
                            this.f56996b = Boolean.TRUE;
                            C2944y c2944y = (C2944y) ((C2907f) this.f56995a).f42080e;
                            C2907f.a(c2944y);
                            c2944y.a3("My process not in the list of running processes");
                        }
                    }
                } finally {
                }
            }
        }
        return ((Boolean) this.f56996b).booleanValue();
    }

    public Set d() {
        String str;
        String str2 = (String) AbstractC2932s.f42251t.f17009a;
        if (((HashSet) this.f56998d) == null || (str = (String) this.f56997c) == null || !str.equals(str2)) {
            String[] split = TextUtils.split(str2, ",");
            HashSet hashSet = new HashSet();
            for (String str3 : split) {
                try {
                    hashSet.add(Integer.valueOf(Integer.parseInt(str3)));
                } catch (NumberFormatException unused) {
                }
            }
            this.f56997c = str2;
            this.f56998d = hashSet;
        }
        return (HashSet) this.f56998d;
    }

    public i(C2907f c2907f) {
        Preconditions.checkNotNull(c2907f);
        this.f56995a = c2907f;
    }
}
