package Bh;

import android.content.Context;
import android.content.pm.PackageManager;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LBh/a;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "map_launcher_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class a implements Oh.b, d {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f1999a;

    /* renamed from: b, reason: collision with root package name */
    public Context f2000b;

    /* renamed from: c, reason: collision with root package name */
    public final List f2001c = CollectionsKt.listOf(new b(c.f2009a, "Google Maps", "com.google.android.apps.maps", "geo://"), new b(c.f2010b, "Google Maps Go", "com.google.android.apps.mapslite", "geo://"), new b(c.f2011c, "Amap", "com.autonavi.minimap", "iosamap://"), new b(c.f2012d, "Baidu Maps", "com.baidu.BaiduMap", "baidumap://"), new b(c.f2013e, "Waze", "com.waze", "waze://"), new b(c.f2014f, "Yandex Navigator", "ru.yandex.yandexnavi", "yandexnavi://"), new b(c.f2015g, "Yandex Maps", "ru.yandex.yandexmaps", "yandexmaps://"), new b(c.f2016h, "Citymapper", "com.citymapper.app.release", "citymapper://"), new b(c.f2017i, "OsmAnd", "net.osmand", "osmandmaps://"), new b(c.f2018j, "OsmAnd+", "net.osmand.plus", "osmandmaps://"), new b(c.f2019k, "2GIS", "ru.dublgis.dgismobile", "dgis://"), new b(c.f2020l, "Tencent (QQ Maps)", "com.tencent.map", "qqmap://"), new b(c.m, "HERE WeGo", "com.here.app.maps", "here-location://"), new b(c.n, "Petal Maps", "com.huawei.maps.app", "petalmaps://"), new b(c.f2021o, "TomTom Go", "com.tomtom.gplay.navapp", "tomtomgo://"), new b(c.f2024r, "TomTom Go Fleet", "com.tomtom.gplay.navapp.gofleet", "tomtomgofleet://"), new b(c.f2023q, "Sygic Truck", "com.sygic.truck", "com.sygic.aura://"), new b(c.f2022p, "CoPilot", "com.alk.copilot.mapviewer", "copilot://"), new b(c.f2025s, "Flitsmeister", "nl.flitsmeister", "flitsmeister://"), new b(c.f2026t, "Truckmeister", "nl.flitsmeister.flux", "truckmeister://"), new b(c.u, "Naver Map", "com.nhn.android.nmap", "nmap://"), new b(c.f2027v, "Kakao Maps", "net.daum.android.map", "kakaomap://"), new b(c.f2028w, "TMap", "com.skt.tmap.ku", "tmap://"), new b(c.f2029x, "Mapy CZ", "cz.seznam.mapy", "https://"), new b(c.f2030y, "Mappls MapmyIndia", "com.mmi.maps", "mappls://"), new b(c.f2031z, "Moovit", "com.tranzmate", "moovit://"), new b(c.f2006A, "Neshan", "org.rajman.neshan.traffic.tehran.navigator", "https://"), new b(c.f2007B, "AirNav Pro", "com.xample.airnavigation", "airnavpro://"));

    public final ArrayList a() {
        List list = this.f2001c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            b bVar = (b) obj;
            Context context = this.f2000b;
            if (context == null) {
                Intrinsics.k("context");
                throw null;
            }
            PackageManager packageManager = context.getPackageManager();
            if ((packageManager != null ? packageManager.getLaunchIntentForPackage(bVar.f2004c) : null) != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean b(String str) {
        ArrayList a2 = a();
        if (a2.isEmpty()) {
            return false;
        }
        Iterator it = a2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((b) it.next()).f2002a.name(), str)) {
                return true;
            }
        }
        return false;
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        this.f1999a = new MethodChannel(flutterPluginBinding.f47278c, "map_launcher");
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f2000b = context;
        MethodChannel methodChannel = this.f1999a;
        if (methodChannel != null) {
            methodChannel.b(this);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f1999a;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007f, code lost:
    
        if (r9.equals("showDirections") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008d, code lost:
    
        kotlin.jvm.internal.Intrinsics.b(r0, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        r0 = (java.util.Map) r0;
        r9 = r0.get(com.huawei.hms.flutter.map.constants.Param.MAP_TYPE);
        kotlin.jvm.internal.Intrinsics.b(r9, "null cannot be cast to non-null type kotlin.String");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a0, code lost:
    
        if (b((java.lang.String) r9) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a2, code lost:
    
        ((io.flutter.plugin.common.a) r10).error("MAP_NOT_AVAILABLE", "Map is not installed on a device", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ab, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ac, code lost:
    
        r9 = r0.get(com.huawei.hms.flutter.map.constants.Param.MAP_TYPE);
        kotlin.jvm.internal.Intrinsics.b(r9, "null cannot be cast to non-null type kotlin.String");
        r9 = Bh.c.valueOf((java.lang.String) r9);
        r0 = r0.get("url");
        kotlin.jvm.internal.Intrinsics.b(r0, "null cannot be cast to non-null type kotlin.String");
        r0 = (java.lang.String) r0;
        r2 = r8.f2000b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c6, code lost:
    
        if (r2 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c8, code lost:
    
        r3 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(r0));
        r3.addFlags(268435456);
        r0 = r8.f2001c.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e4, code lost:
    
        if (r0.hasNext() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e6, code lost:
    
        r4 = r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ef, code lost:
    
        if (((Bh.b) r4).f2002a != r9) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00f3, code lost:
    
        r4 = (Bh.b) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f5, code lost:
    
        if (r4 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f7, code lost:
    
        r3.setPackage(r4.f2004c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00fc, code lost:
    
        r2.startActivity(r3);
        ((io.flutter.plugin.common.a) r10).success(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0104, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f2, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0105, code lost:
    
        kotlin.jvm.internal.Intrinsics.k("context");
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x010a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0089, code lost:
    
        if (r9.equals("showMarker") == false) goto L47;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // io.flutter.plugin.common.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r9, io.flutter.plugin.common.MethodChannel.Result r10) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Bh.a.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }
}
