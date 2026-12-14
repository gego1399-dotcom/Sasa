package db;

import A2.k;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import v.h;
import v.l;
import v.o;

/* renamed from: db.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2881a extends l {

    /* renamed from: a, reason: collision with root package name */
    public final String f41880a;

    /* renamed from: b, reason: collision with root package name */
    public Context f41881b;

    /* renamed from: c, reason: collision with root package name */
    public o f41882c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f41883d;

    public C2881a(String str) {
        this.f41880a = str;
    }

    public final boolean a(Context context) {
        Intrinsics.d(context, "context");
        if (this.f41883d) {
            return true;
        }
        try {
            boolean a2 = h.a(context, this.f41880a, this);
            if (a2) {
                this.f41881b = context;
            }
            this.f41883d = a2;
        } catch (SecurityException unused) {
            this.f41883d = false;
        }
        return this.f41883d;
    }

    public final String b() {
        return this.f41880a;
    }

    public final o c() {
        return this.f41882c;
    }

    public final void d(List list) {
        int collectionSizeOrDefault;
        o oVar = this.f41882c;
        if (oVar == null) {
            Log.w("CustomTabsAndroid", "Custom Tab session is null. Cannot may launch URL(s).");
            return;
        }
        if (list.isEmpty()) {
            Log.w("CustomTabsAndroid", "URLs is empty. Cannot may launch URL(s).");
            return;
        }
        if (list.size() == 1) {
            oVar.c(Uri.parse((String) list.get(0)), null, null);
            return;
        }
        List list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(k.f(new Pair("android.support.customtabs.otherurls.URL", Uri.parse((String) it.next()))));
        }
        oVar.c(null, null, arrayList);
    }

    public final void e() {
        Context context = this.f41881b;
        if (context != null) {
            context.unbindService(this);
        }
        this.f41882c = null;
        this.f41883d = false;
    }

    @Override // v.l
    public final void onCustomTabsServiceConnected(ComponentName name, h hVar) {
        Intrinsics.d(name, "name");
        hVar.g();
        name.getPackageName();
        this.f41882c = hVar.f(null);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        Intrinsics.d(name, "name");
        this.f41882c = null;
        this.f41883d = false;
    }
}
