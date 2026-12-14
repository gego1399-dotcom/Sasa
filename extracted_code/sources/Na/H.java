package Na;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f10607a;

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f10608b;

    /* renamed from: c, reason: collision with root package name */
    public static final Integer[] f10609c;

    static {
        int i10 = 1;
        int i11 = 3;
        ArrayList z5 = CollectionsKt.z(new E(i10), new E(i11));
        f10607a = z5;
        ArrayList z6 = CollectionsKt.z(new E(0));
        z6.addAll(CollectionsKt.z(new E(i10), new E(i11)));
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new E(2));
        hashMap.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", z5);
        hashMap.put("com.facebook.platform.action.request.FEED_DIALOG", z5);
        hashMap.put("com.facebook.platform.action.request.LIKE_DIALOG", z5);
        hashMap.put("com.facebook.platform.action.request.APPINVITES_DIALOG", z5);
        hashMap.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
        hashMap.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
        hashMap.put("com.facebook.platform.action.request.CAMERA_EFFECT", z6);
        hashMap.put("com.facebook.platform.action.request.SHARE_STORY", z5);
        f10608b = new AtomicBoolean(false);
        f10609c = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    public static final TreeSet a(G g8) {
        ProviderInfo providerInfo;
        TreeSet treeSet = new TreeSet();
        ContentResolver contentResolver = ya.o.a().getContentResolver();
        String[] strArr = {"version"};
        Uri parse = Uri.parse("content://" + g8.c() + ".provider.PlatformProvider/versions");
        Intrinsics.c(parse, "parse(CONTENT_SCHEME + appInfo.getPackage() + PLATFORM_PROVIDER_VERSIONS)");
        Cursor cursor = null;
        try {
            try {
                providerInfo = ya.o.a().getPackageManager().resolveContentProvider(Intrinsics.j(".provider.PlatformProvider", g8.c()), 0);
            } catch (RuntimeException e10) {
                Log.e("Na.H", "Failed to query content resolver.", e10);
                providerInfo = null;
            }
            if (providerInfo != null) {
                try {
                    try {
                        try {
                            cursor = contentResolver.query(parse, strArr, null, null, null);
                        } catch (IllegalArgumentException unused) {
                            Log.e("Na.H", "Failed to query content resolver.");
                        }
                    } catch (NullPointerException unused2) {
                        Log.e("Na.H", "Failed to query content resolver.");
                    }
                } catch (SecurityException unused3) {
                    Log.e("Na.H", "Failed to query content resolver.");
                }
                if (cursor != null) {
                    while (cursor.moveToNext()) {
                        treeSet.add(Integer.valueOf(cursor.getInt(cursor.getColumnIndex("version"))));
                    }
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return treeSet;
        } finally {
        }
    }

    public static Intent b(G g8, String str, Collection collection, String str2, boolean z5, Va.d dVar, String str3, String str4, boolean z6, String str5, boolean z10, Va.r rVar, boolean z11, boolean z12, String str6) {
        String b7 = g8.b();
        if (b7 == null) {
            return null;
        }
        Intent putExtra = new Intent().setClassName(g8.c(), b7).putExtra("client_id", str);
        Intrinsics.c(putExtra, "Intent()\n            .setClassName(appInfo.getPackage(), activityName)\n            .putExtra(FACEBOOK_PROXY_AUTH_APP_ID_KEY, applicationId)");
        HashSet hashSet = ya.o.f58431a;
        putExtra.putExtra("facebook_sdk_version", "16.2.0");
        if (collection != null && !collection.isEmpty()) {
            putExtra.putExtra("scope", TextUtils.join(",", collection));
        }
        if (!P4.y.l0(str2)) {
            putExtra.putExtra("e2e", str2);
        }
        putExtra.putExtra("state", str3);
        putExtra.putExtra("response_type", g8.d());
        putExtra.putExtra("nonce", str6);
        putExtra.putExtra("return_scopes", "true");
        if (z5) {
            putExtra.putExtra("default_audience", dVar.f16931a);
        }
        putExtra.putExtra("legacy_override", ya.o.d());
        putExtra.putExtra("auth_type", str4);
        if (z6) {
            putExtra.putExtra("fail_on_logged_out", true);
        }
        putExtra.putExtra("messenger_page_id", str5);
        putExtra.putExtra("reset_messenger_state", z10);
        if (z11) {
            putExtra.putExtra("fx_app", rVar.f16987a);
        }
        if (z12) {
            putExtra.putExtra("skip_dedupe", true);
        }
        return putExtra;
    }

    public static final Intent c(Context context) {
        Intent intent;
        ResolveInfo resolveService;
        Intrinsics.d(context, "context");
        Iterator it = f10607a.iterator();
        do {
            intent = null;
            if (!it.hasNext()) {
                break;
            }
            Intent addCategory = new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(((G) it.next()).c()).addCategory("android.intent.category.DEFAULT");
            if (addCategory != null && (resolveService = context.getPackageManager().resolveService(addCategory, 0)) != null) {
                HashSet hashSet = AbstractC0618n.f10675a;
                String str = resolveService.serviceInfo.packageName;
                Intrinsics.c(str, "resolveInfo.serviceInfo.packageName");
                if (AbstractC0618n.a(context, str)) {
                    intent = addCategory;
                }
            }
        } while (intent == null);
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.content.Intent d(android.content.Intent r7, android.os.Bundle r8, ya.i r9) {
        /*
            java.lang.String r0 = "com.facebook.platform.protocol.PROTOCOL_VERSION"
            r1 = 0
            int r2 = r7.getIntExtra(r0, r1)
            java.lang.Integer[] r3 = Na.H.f10609c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            boolean r3 = kotlin.collections.ArraysKt.s(r3, r4)
            java.lang.String r4 = "action_id"
            java.lang.String r5 = "com.facebook.platform.protocol.BRIDGE_ARGS"
            r6 = 0
            if (r3 == 0) goto L2a
            r3 = 20140701(0x133529d, float:3.293638E-38)
            if (r2 < r3) goto L2a
            android.os.Bundle r2 = r7.getBundleExtra(r5)
            if (r2 == 0) goto L28
            java.lang.String r2 = r2.getString(r4)
            goto L30
        L28:
            r2 = r6
            goto L30
        L2a:
            java.lang.String r2 = "com.facebook.platform.protocol.CALL_ID"
            java.lang.String r2 = r7.getStringExtra(r2)
        L30:
            if (r2 == 0) goto L37
            java.util.UUID r2 = java.util.UUID.fromString(r2)     // Catch: java.lang.IllegalArgumentException -> L37
            goto L38
        L37:
            r2 = r6
        L38:
            if (r2 != 0) goto L3b
            return r6
        L3b:
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            int r7 = r7.getIntExtra(r0, r1)
            r3.putExtra(r0, r7)
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            java.lang.String r0 = r2.toString()
            r7.putString(r4, r0)
            if (r9 == 0) goto L73
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "error_description"
            java.lang.String r2 = r9.toString()
            r0.putString(r1, r2)
            boolean r9 = r9 instanceof ya.k
            if (r9 == 0) goto L6e
            java.lang.String r9 = "error_type"
            java.lang.String r1 = "UserCanceled"
            r0.putString(r9, r1)
        L6e:
            java.lang.String r9 = "error"
            r7.putBundle(r9, r0)
        L73:
            r3.putExtra(r5, r7)
            if (r8 == 0) goto L7d
            java.lang.String r7 = "com.facebook.platform.protocol.RESULT_ARGS"
            r3.putExtra(r7, r8)
        L7d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Na.H.d(android.content.Intent, android.os.Bundle, ya.i):android.content.Intent");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:11:0x002a->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int e(int r10) {
        /*
            int[] r10 = new int[]{r10}
            java.util.concurrent.atomic.AtomicBoolean r0 = Na.H.f10608b
            r1 = 1
            r2 = 0
            boolean r0 = r0.compareAndSet(r2, r1)
            if (r0 != 0) goto Lf
            goto L1c
        Lf:
            java.util.concurrent.Executor r0 = ya.o.c()
            Aa.a r1 = new Aa.a
            r3 = 5
            r1.<init>(r3)
            r0.execute(r1)
        L1c:
            java.util.ArrayList r0 = Na.H.f10607a
            if (r0 != 0) goto L26
            B.Z0 r10 = Na.AbstractC0613i.b()
            goto La6
        L26:
            java.util.Iterator r0 = r0.iterator()
        L2a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto La2
            java.lang.Object r1 = r0.next()
            Na.G r1 = (Na.G) r1
            java.util.TreeSet r3 = r1.f10606a
            if (r3 == 0) goto L4a
            boolean r3 = r3.isEmpty()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L4d
        L4a:
            r1.a(r2)
        L4d:
            java.util.TreeSet r1 = r1.f10606a
            java.lang.Integer[] r3 = Na.H.f10609c
            r3 = r3[r2]
            int r3 = r3.intValue()
            r4 = -1
            if (r1 != 0) goto L5c
        L5a:
            r1 = r4
            goto L9b
        L5c:
            java.util.Iterator r1 = r1.descendingIterator()
            r6 = r2
            r5 = r4
        L62:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L5a
            java.lang.Object r7 = r1.next()
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.String r8 = "fbAppVersion"
            kotlin.jvm.internal.Intrinsics.c(r7, r8)
            int r8 = r7.intValue()
            int r5 = java.lang.Math.max(r5, r8)
        L7b:
            if (r6 < 0) goto L88
            r8 = r10[r6]
            int r9 = r7.intValue()
            if (r8 <= r9) goto L88
            int r6 = r6 + (-1)
            goto L7b
        L88:
            if (r6 >= 0) goto L8b
            goto L5a
        L8b:
            r8 = r10[r6]
            int r7 = r7.intValue()
            if (r8 != r7) goto L62
            int r6 = r6 % 2
            if (r6 != 0) goto L5a
            int r1 = java.lang.Math.min(r5, r3)
        L9b:
            if (r1 == r4) goto L2a
            B.Z0 r10 = Na.AbstractC0613i.a(r1)
            goto La6
        La2:
            B.Z0 r10 = Na.AbstractC0613i.b()
        La6:
            int r10 = r10.e()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: Na.H.e(int):int");
    }
}
