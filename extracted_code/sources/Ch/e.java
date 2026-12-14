package Ch;

import A0.x;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.service.notification.StatusBarNotification;
import com.google.android.gms.location.GeofencingClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.push.constant.RemoteMessageConst;
import flutter.plugins.country_geofence_notifications.CountryGeofenceBroadcastReceiver;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;
import tc.AbstractC4875k;
import tc.C4881q;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LCh/e;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "country_geofence_notifications_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class e implements Oh.b, io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f2729a;

    /* renamed from: b, reason: collision with root package name */
    public Context f2730b;

    /* renamed from: c, reason: collision with root package name */
    public GeofencingClient f2731c;

    /* renamed from: d, reason: collision with root package name */
    public List f2732d = CollectionsKt.emptyList();

    public final PendingIntent a() {
        Context context = this.f2730b;
        if (context == null) {
            Intrinsics.k("context");
            throw null;
        }
        Intent intent = new Intent(context, (Class<?>) CountryGeofenceBroadcastReceiver.class);
        Context context2 = this.f2730b;
        if (context2 == null) {
            Intrinsics.k("context");
            throw null;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context2, 7419, intent, 167772160);
        Intrinsics.c(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final boolean b() {
        Context context = this.f2730b;
        if (context != null) {
            return (context.getApplicationInfo().flags & 2) != 0;
        }
        Intrinsics.k("context");
        throw null;
    }

    public final void c() {
        GeofencingClient geofencingClient = this.f2731c;
        if (geofencingClient == null) {
            Intrinsics.k("geofencingClient");
            throw null;
        }
        Task removeGeofences = geofencingClient.removeGeofences(a());
        d dVar = new d(0, new B9.e(2, this));
        C4881q c4881q = (C4881q) removeGeofences;
        c4881q.getClass();
        c4881q.f(AbstractC4875k.f55148a, dVar);
        c4881q.d(new x(9));
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        int collectionSizeOrDefault;
        Intrinsics.d(binding, "binding");
        Context context = binding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f2730b = context;
        MethodChannel methodChannel = new MethodChannel(binding.f47278c, "plugins.talabat.com/country_geofence_notifications");
        this.f2729a = methodChannel;
        methodChannel.b(this);
        Context context2 = this.f2730b;
        if (context2 == null) {
            Intrinsics.k("context");
            throw null;
        }
        GeofencingClient geofencingClient = LocationServices.getGeofencingClient(context2);
        Intrinsics.c(geofencingClient, "getGeofencingClient(...)");
        this.f2731c = geofencingClient;
        b();
        Context context3 = this.f2730b;
        if (context3 == null) {
            Intrinsics.k("context");
            throw null;
        }
        Object systemService = context3.getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        StatusBarNotification[] activeNotifications = ((NotificationManager) systemService).getActiveNotifications();
        Intrinsics.c(activeNotifications, "getActiveNotifications(...)");
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            String tag = statusBarNotification.getTag();
            if (tag != null && p.m1(tag, "country_geofence_notification_identifier_", false)) {
                arrayList.add(statusBarNotification);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StatusBarNotification statusBarNotification2 = (StatusBarNotification) it.next();
            arrayList2.add(y.q(new Pair("identifier", statusBarNotification2.getTag()), new Pair("title", statusBarNotification2.getNotification().extras.getString("android.title")), new Pair("body", statusBarNotification2.getNotification().extras.getString("android.text"))));
        }
        MethodChannel methodChannel2 = this.f2729a;
        if (methodChannel2 == null) {
            Intrinsics.k("channel");
            throw null;
        }
        methodChannel2.a("onDeliveredCountryGeofenceNotifications", z.m(new Pair("notifications", arrayList2)), null);
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f2729a;
        if (methodChannel == null) {
            Intrinsics.k("channel");
            throw null;
        }
        methodChannel.b(null);
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e A[SYNTHETIC] */
    @Override // io.flutter.plugin.common.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r22, io.flutter.plugin.common.MethodChannel.Result r23) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ch.e.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }
}
