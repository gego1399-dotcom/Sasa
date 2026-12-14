package y2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import rk.C4745q;

/* renamed from: y2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5290c {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f58189f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static C5290c f58190g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f58191a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f58192b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f58193c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f58194d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final HandlerC5288a f58195e;

    public C5290c(Context context) {
        this.f58191a = context;
        this.f58195e = new HandlerC5288a(this, context.getMainLooper());
    }

    public static C5290c a(Context context) {
        C5290c c5290c;
        synchronized (f58189f) {
            try {
                if (f58190g == null) {
                    f58190g = new C5290c(context.getApplicationContext());
                }
                c5290c = f58190g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c5290c;
    }

    public final void b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f58192b) {
            try {
                C5289b c5289b = new C5289b(broadcastReceiver, intentFilter);
                ArrayList arrayList = (ArrayList) this.f58192b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.f58192b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(c5289b);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList arrayList2 = (ArrayList) this.f58193c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.f58193c.put(action, arrayList2);
                    }
                    arrayList2.add(c5289b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(Intent intent) {
        int match;
        synchronized (this.f58192b) {
            try {
                String action = intent.getAction();
                String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f58191a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z5 = (intent.getFlags() & 8) != 0;
                if (z5) {
                    intent.toString();
                }
                ArrayList arrayList = (ArrayList) this.f58193c.get(intent.getAction());
                if (arrayList != null) {
                    if (z5) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        C5289b c5289b = (C5289b) arrayList.get(i10);
                        if (z5) {
                            Objects.toString(c5289b.f58185a);
                        }
                        if (!c5289b.f58187c && (match = c5289b.f58185a.match(action, resolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z5) {
                                Integer.toHexString(match);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(c5289b);
                            c5289b.f58187c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            ((C5289b) arrayList2.get(i11)).f58187c = false;
                        }
                        this.f58194d.add(new C4745q(intent, arrayList2, 6));
                        if (!this.f58195e.hasMessages(1)) {
                            this.f58195e.sendEmptyMessage(1);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f58192b) {
            try {
                ArrayList arrayList = (ArrayList) this.f58192b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    C5289b c5289b = (C5289b) arrayList.get(size);
                    c5289b.f58188d = true;
                    for (int i10 = 0; i10 < c5289b.f58185a.countActions(); i10++) {
                        String action = c5289b.f58185a.getAction(i10);
                        ArrayList arrayList2 = (ArrayList) this.f58193c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                C5289b c5289b2 = (C5289b) arrayList2.get(size2);
                                if (c5289b2.f58186b == broadcastReceiver) {
                                    c5289b2.f58188d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f58193c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
