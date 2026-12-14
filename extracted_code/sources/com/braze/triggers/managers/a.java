package com.braze.triggers.managers;

import A.B;
import B5.C0179e;
import B5.J;
import Rh.C;
import U.l;
import android.content.Context;
import android.net.Uri;
import c6.C1593f;
import c6.C1595h;
import c6.C1596i;
import com.braze.storage.s2;
import com.braze.support.BrazeFileUtils;
import com.braze.support.BrazeLogger;
import com.braze.support.IntentUtils;
import d1.y;
import d6.C2868a;
import f2.C3255e;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class a {
    public static final String b(File file) {
        return B.m("Deleting obsolete asset '", file.getPath(), "' from filesystem.");
    }

    public static final String c(File file) {
        return C.p("Deleting triggers directory at: ", file.getAbsolutePath());
    }

    public final void a(Context context) {
        Intrinsics.d(context, "context");
        File file = new File(context.getCacheDir(), "ab_triggers");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new J(file, 10), 6, (Object) null);
        BrazeFileUtils.deleteFileOrDirectory(file);
    }

    public final void a(File triggeredAssetDirectory, ConcurrentHashMap remoteToLocalAssetsMap, LinkedHashMap preservedLocalAssetMap) {
        Intrinsics.d(triggeredAssetDirectory, "triggeredAssetDirectory");
        Intrinsics.d(remoteToLocalAssetsMap, "remoteToLocalAssetsMap");
        Intrinsics.d(preservedLocalAssetMap, "preservedLocalAssetMap");
        File[] listFiles = triggeredAssetDirectory.listFiles();
        if (listFiles == null) {
            return;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new com.deliveryhero.perseus.e(5, listFiles), 6, (Object) null);
        try {
            ArrayList arrayList = new ArrayList();
            for (File file : listFiles) {
                if (!remoteToLocalAssetsMap.containsValue(file.getPath())) {
                    arrayList.add(file);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!preservedLocalAssetMap.containsValue(((File) next).getPath())) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                File file2 = (File) it2.next();
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) b.f25422e, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J(file2, 11), 7, (Object) null);
                Intrinsics.checkNotNull(file2);
                BrazeFileUtils.deleteFileOrDirectory(file2);
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new C1595h(16), 4, (Object) null);
        }
    }

    public static final String b() {
        return "Failed to retrieve local assets from DataStore";
    }

    public final String b(String remoteAssetUrl) {
        int J1;
        Intrinsics.d(remoteAssetUrl, "remoteAssetUrl");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f50892a = "";
        String lastPathSegment = Uri.parse(remoteAssetUrl).getLastPathSegment();
        if (lastPathSegment != null && lastPathSegment.length() != 0 && (J1 = StringsKt.J1(lastPathSegment, '.', 0, 6)) > -1) {
            String substring = lastPathSegment.substring(J1);
            Intrinsics.c(substring, "substring(...)");
            objectRef.f50892a = substring;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C1593f(objectRef, remoteAssetUrl), 6, (Object) null);
        }
        int requestCode = IntentUtils.getRequestCode();
        Object obj = objectRef.f50892a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(requestCode);
        sb2.append(obj);
        return sb2.toString();
    }

    public static final String a(Object obj, C3255e c3255e) {
        return "Retrieving trigger local asset path '" + obj + "' from DataStore for remote path '" + c3255e.f44413a + "'";
    }

    public static final String a(File[] fileArr) {
        return C.p("Local triggered asset directory contains files: ", ArraysKt.S(fileArr, " , ", null, null, new y(15), 30));
    }

    public static final CharSequence a(File file) {
        String name = file.getName();
        Intrinsics.c(name, "getName(...)");
        return name;
    }

    public static final String a() {
        return "Exception while deleting obsolete assets from filesystem.";
    }

    public final ConcurrentHashMap a(s2 dataStoreProvider) {
        Intrinsics.d(dataStoreProvider, "dataStoreProvider");
        try {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (Map.Entry<C3255e, Object> entry : dataStoreProvider.readAllData().entrySet()) {
                C3255e key = entry.getKey();
                Object value = entry.getValue();
                if (!StringsKt.G1(key.f44413a) && (value instanceof String) && !StringsKt.G1((CharSequence) value)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C2868a(1, (String) value, key), 7, (Object) null);
                    concurrentHashMap.put(key.f44413a, value);
                }
            }
            return concurrentHashMap;
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new com.deliveryhero.perseus.di.a(9), 4, (Object) null);
            return new ConcurrentHashMap();
        }
    }

    public final LinkedHashSet a(ConcurrentHashMap localAssetPaths, Set newRemotePathStrings, LinkedHashMap preservedLocalAssetPathMap) {
        Intrinsics.d(localAssetPaths, "localAssetPaths");
        Intrinsics.d(newRemotePathStrings, "newRemotePathStrings");
        Intrinsics.d(preservedLocalAssetPathMap, "preservedLocalAssetPathMap");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = new HashSet(localAssetPaths.keySet()).iterator();
        Intrinsics.c(it, "iterator(...)");
        while (it.hasNext()) {
            String str = (String) it.next();
            if (preservedLocalAssetPathMap.containsKey(str)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1596i(str, 8), 7, (Object) null);
            } else if (!newRemotePathStrings.contains(str)) {
                String str2 = (String) localAssetPaths.remove(str);
                Intrinsics.checkNotNull(str);
                linkedHashSet.add(str);
                if (str2 != null && !StringsKt.G1(str2)) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0179e(str2, str, 27), 7, (Object) null);
                    BrazeFileUtils.deleteFileOrDirectory(new File(str2));
                }
            }
        }
        return linkedHashSet;
    }

    public static final String a(String str) {
        return B.m("Not removing local path for remote path ", str, " from cache because it is being preserved until the end of the app run.");
    }

    public static final String a(String str, String str2) {
        return B.o("Removing obsolete local path ", str, " for obsolete remote path ", str2, " from cache.");
    }

    public final Pair a(List triggeredActions) {
        Intrinsics.d(triggeredActions, "triggeredActions");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = triggeredActions.iterator();
        while (it.hasNext()) {
            com.braze.triggers.actions.a aVar = (com.braze.triggers.actions.a) it.next();
            if (!((com.braze.triggers.actions.g) aVar).f25371c) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new J5.b(aVar, 1), 7, (Object) null);
            } else {
                Iterator it2 = aVar.b().iterator();
                while (it2.hasNext()) {
                    com.braze.triggers.utils.a aVar2 = (com.braze.triggers.utils.a) it2.next();
                    String str = aVar2.f25456b;
                    if (!StringsKt.G1(str)) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new l(27, aVar, str), 7, (Object) null);
                        linkedHashSet.add(aVar2);
                        linkedHashSet2.add(str);
                    }
                }
            }
        }
        return new Pair(linkedHashSet, linkedHashSet2);
    }

    public static final String a(com.braze.triggers.actions.a aVar) {
        return B.m("Pre-fetch off for triggered action ", ((com.braze.triggers.actions.g) aVar).c(), ". Not pre-fetching assets.");
    }

    public static final String a(com.braze.triggers.actions.a aVar, String str) {
        return B.o("Received new remote path for triggered action ", ((com.braze.triggers.actions.g) aVar).c(), " at ", str, ".");
    }

    public static final String a(Ref.ObjectRef objectRef, String str) {
        return "Using file extension " + objectRef.f50892a + " for remote asset url: " + str;
    }
}
