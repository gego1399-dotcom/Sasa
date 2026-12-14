package com.braze.triggers.managers;

import A.B;
import B5.C0179e;
import Rh.C;
import U.l;
import android.content.Context;
import android.net.Uri;
import c6.C1595h;
import c6.C1596i;
import com.braze.storage.s2;
import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeLogger;
import com.braze.support.WebContentUtils;
import com.braze.support.p;
import g6.C3354a;
import g6.C3355b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final a f25422e = new a();

    /* renamed from: a, reason: collision with root package name */
    public final s2 f25423a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f25424b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f25425c;

    /* renamed from: d, reason: collision with root package name */
    public final File f25426d;

    public b(Context context, String apiKey) {
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        s2 s2Var = new s2(context, apiKey);
        this.f25423a = s2Var;
        this.f25424b = f25422e.a(s2Var);
        this.f25425c = new LinkedHashMap();
        this.f25426d = new File(j0.f.h(context.getCacheDir().getPath(), "/ab_triggers"));
    }

    public static final String b(com.braze.triggers.actions.a aVar) {
        return C.p("Prefetch is turned off for this triggered action. Not retrieving local asset paths. Action id: ", ((com.braze.triggers.actions.g) aVar).c());
    }

    public static final String c(String str, String str2) {
        return B.o("Adding new local path '", str, "' for remote path '", str2, "' to cache.");
    }

    public static final String d(String str) {
        return C.p("Could not find local asset for remote path ", str);
    }

    public static final String e(String str) {
        return C.p("Failed to add new local path for remote path ", str);
    }

    public static final String f(String str) {
        return C.p("Removed from DataStore: ", str);
    }

    public final String a(com.braze.triggers.utils.a remotePath) {
        Long a2;
        Intrinsics.d(remotePath, "remotePath");
        String str = remotePath.f25456b;
        int ordinal = remotePath.f25455a.ordinal();
        if (ordinal == 0) {
            String localHtmlUrlFromRemoteUrl = WebContentUtils.getLocalHtmlUrlFromRemoteUrl(this.f25426d, str);
            if (localHtmlUrlFromRemoteUrl == null || StringsKt.G1(localHtmlUrlFromRemoteUrl)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1596i(str, 9), 7, (Object) null);
                return null;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C0179e(localHtmlUrlFromRemoteUrl, str, 28), 6, (Object) null);
            return localHtmlUrlFromRemoteUrl;
        }
        if (ordinal != 1 && ordinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String b7 = f25422e.b(str);
        try {
            String file = this.f25426d.toString();
            Intrinsics.c(file, "toString(...)");
            Pair downloadFileToPath$default = BrazeFileUtils.downloadFileToPath$default(file, str, b7, null, 8, null);
            File file2 = (File) downloadFileToPath$default.f50799a;
            Map map = (Map) downloadFileToPath$default.f50800b;
            String str2 = (String) map.get("expires");
            if (str2 != null && (a2 = p.a(str2)) != null && a2.longValue() <= 0) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new l(28, str, map), 7, (Object) null);
                return null;
            }
            Uri fromFile = Uri.fromFile(file2);
            if (fromFile != null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new C3355b(fromFile, str, 0), 6, (Object) null);
                return fromFile.getPath();
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1596i(str, 13), 7, (Object) null);
            return null;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1596i(str, 14), 4, (Object) null);
            return null;
        }
    }

    public static final String b(String str, String str2) {
        return B.B("Found local asset at path ", str, " for remote asset at path: ", str2);
    }

    public static final String d(String str, String str2) {
        return B.B("Added to DataStore: ", str, " -> ", str2);
    }

    public static final String c(com.braze.triggers.actions.a aVar) {
        return C.p("No local assets found for action id: ", ((com.braze.triggers.actions.g) aVar).c());
    }

    public static final String b(String str) {
        return B.m("Failed to store asset for remote path ", str, ". Not storing local asset");
    }

    public static final String c(String str) {
        return B.m("Failed to store html zip asset for remote path ", str, ". Not storing local asset");
    }

    public final void a(List triggeredActions) {
        Intrinsics.d(triggeredActions, "triggeredActions");
        a aVar = f25422e;
        Pair a2 = aVar.a(triggeredActions);
        Set set = (Set) a2.f50799a;
        LinkedHashSet a10 = aVar.a(this.f25424b, (Set) a2.f50800b, this.f25425c);
        aVar.a(this.f25426d, this.f25424b, this.f25425c);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (!this.f25424b.containsKey(((com.braze.triggers.utils.a) obj).f25456b)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.braze.triggers.utils.a aVar2 = (com.braze.triggers.utils.a) it.next();
            String str = aVar2.f25456b;
            try {
                String a11 = a(aVar2);
                if (a11 != null && !StringsKt.G1(a11)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C3354a(a11, str, 1), 7, (Object) null);
                    this.f25424b.put(str, a11);
                    linkedHashMap.put(str, a11);
                }
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1596i(str, 12), 4, (Object) null);
            }
        }
        a(linkedHashMap, a10);
    }

    public final Map a(com.braze.triggers.actions.a triggeredAction) {
        Intrinsics.d(triggeredAction, "triggeredAction");
        if (!((com.braze.triggers.actions.g) triggeredAction).f25371c) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.b(triggeredAction, 2), 7, (Object) null);
            return t.f50853a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = triggeredAction.b().iterator();
        while (it.hasNext()) {
            String str = ((com.braze.triggers.utils.a) it.next()).f25456b;
            String str2 = (String) this.f25424b.get(str);
            if (str2 != null && new File(str2).exists()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C3354a(str2, str, 0), 7, (Object) null);
                this.f25425c.put(str, str2);
                linkedHashMap.put(str, str2);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C1596i(str, 11), 6, (Object) null);
            }
        }
        if (linkedHashMap.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new J5.b(triggeredAction, 3), 6, (Object) null);
        }
        return linkedHashMap;
    }

    public static final String a(String str, String str2) {
        return B.B("Storing local triggered action html zip asset at local path ", str, " for remote path ", str2);
    }

    public static final String a(String str) {
        return C.p("Could not download ", str);
    }

    public static final String a(String str, Map map) {
        return "Not caching " + str + " due to headers " + map;
    }

    public static final String a(Uri uri, String str) {
        return B.B("Storing local triggered action asset at local path ", uri.getPath(), " for remote path ", str);
    }

    public final void a(LinkedHashMap assetsToAdd, LinkedHashSet remoteUrlsToRemove) {
        Intrinsics.d(assetsToAdd, "assetsToAdd");
        Intrinsics.d(remoteUrlsToRemove, "remoteUrlsToRemove");
        if (assetsToAdd.isEmpty() && remoteUrlsToRemove.isEmpty()) {
            return;
        }
        try {
            this.f25423a.batchUpdate(assetsToAdd, remoteUrlsToRemove);
            for (Map.Entry entry : assetsToAdd.entrySet()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0179e((String) entry.getKey(), (String) entry.getValue(), 29), 7, (Object) null);
            }
            Iterator it = remoteUrlsToRemove.iterator();
            while (it.hasNext()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1596i((String) it.next(), 10), 7, (Object) null);
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1595h(17), 4, (Object) null);
        }
    }

    public static final String a() {
        return "Failed to update DataStore";
    }
}
