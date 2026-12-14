package com.shakebugs.shake.internal;

import android.content.Context;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.domain.models.Permission;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.domain.models.deviceinfo.NetworkType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.x, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2804x extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final Context f41387b;

    /* renamed from: c, reason: collision with root package name */
    private final n4 f41388c;

    /* renamed from: com.shakebugs.shake.internal.x$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final ShakeReport f41389a;

        public a(ShakeReport shakeReport) {
            Intrinsics.d(shakeReport, "shakeReport");
            this.f41389a = shakeReport;
        }

        public final ShakeReport a() {
            return this.f41389a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.areEqual(this.f41389a, ((a) obj).f41389a);
        }

        public int hashCode() {
            return this.f41389a.hashCode();
        }

        public String toString() {
            return "Params(shakeReport=" + this.f41389a + ')';
        }
    }

    public C2804x(Context context, n4 networkMapper) {
        Intrinsics.d(context, "context");
        Intrinsics.d(networkMapper, "networkMapper");
        this.f41387b = context;
        this.f41388c = networkMapper;
    }

    private final String b(ShakeReport shakeReport) {
        String string = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_app_version_placeholder, shakeReport.getAppVersion(), shakeReport.getBuildVersion());
        Intrinsics.c(string, "context.getString(\n     …rt.buildVersion\n        )");
        return string;
    }

    private final String c(ShakeReport shakeReport) {
        String device = shakeReport.getDevice();
        if (device != null) {
            return device;
        }
        String string = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_unknown);
        Intrinsics.c(string, "context.getString(\n     …_ticket_unknown\n        )");
        return string;
    }

    private final String d(ShakeReport shakeReport) {
        String locale = shakeReport.getLocale();
        if (locale != null) {
            return kotlin.text.p.k1(locale, "_", "-");
        }
        String string = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_unknown);
        Intrinsics.c(string, "context.getString(\n     …_ticket_unknown\n        )");
        return string;
    }

    private final String e(ShakeReport shakeReport) {
        String string = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_used_memory_placeholder, Integer.valueOf(Mj.a.Q((shakeReport.getUsedMemory() / shakeReport.getAvailableMemory()) * 100)), Integer.valueOf((int) shakeReport.getUsedMemory()), Integer.valueOf((int) shakeReport.getAvailableMemory()));
        Intrinsics.c(string, "context.getString(\n     …eMemory.toInt()\n        )");
        return string;
    }

    private final String f(ShakeReport shakeReport) {
        if (this.f41388c.a(shakeReport.getNetworkType()) != null) {
            String string = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_network_cellular_placeholder);
            Intrinsics.c(string, "{\n                contex…laceholder)\n            }");
            return string;
        }
        String lowerCase = shakeReport.getNetworkType().toLowerCase(Locale.ROOT);
        Intrinsics.c(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (Intrinsics.areEqual(lowerCase, NetworkType.WIFI.getValue())) {
            String string2 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_network_wifi_placeholder);
            Intrinsics.c(string2, "{\n                contex…laceholder)\n            }");
            return string2;
        }
        String string3 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_network_offline);
        Intrinsics.c(string3, "{\n                contex…rk_offline)\n            }");
        return string3;
    }

    private final String g(ShakeReport shakeReport) {
        String string = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_os_placeholder, "Android", shakeReport.getOsVersion());
        Intrinsics.c(string, "context.getString(\n     …eport.osVersion\n        )");
        return string;
    }

    private final String h(ShakeReport shakeReport) {
        String valueOf;
        List<Permission> permissions = shakeReport.getPermissions();
        ArrayList arrayList = new ArrayList();
        for (Object obj : permissions) {
            if (((Permission) obj).isGranted()) {
                arrayList.add(obj);
            }
        }
        String T7 = CollectionsKt.T(arrayList, ", ", null, null, I2.f40111c, 30);
        if (T7.length() <= 0) {
            return T7;
        }
        StringBuilder sb2 = new StringBuilder();
        char charAt = T7.charAt(0);
        if (Character.isLowerCase(charAt)) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.c(ROOT, "ROOT");
            valueOf = androidx.room.I.O1(charAt, ROOT);
        } else {
            valueOf = String.valueOf(charAt);
        }
        sb2.append((Object) valueOf);
        String substring = T7.substring(1);
        Intrinsics.c(substring, "this as java.lang.String).substring(startIndex)");
        sb2.append(substring);
        return sb2.toString();
    }

    private final String i(ShakeReport shakeReport) {
        String string = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_resolution_placeholder, shakeReport.getScreenHeight(), shakeReport.getScreenWidth());
        Intrinsics.c(string, "context.getString(\n     …ort.screenWidth\n        )");
        return string;
    }

    private final String j(ShakeReport shakeReport) {
        String shakeAppVersion = shakeReport.getShakeAppVersion();
        if (shakeAppVersion != null) {
            return shakeAppVersion;
        }
        String string = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_unknown);
        Intrinsics.c(string, "context.getString(R.stri…k_inspect_ticket_unknown)");
        return string;
    }

    private final String k(ShakeReport shakeReport) {
        String string = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_used_storage_placeholder, Integer.valueOf((int) ((shakeReport.getUsedDiskSpace() / shakeReport.getAvailableDiskSpace()) * 100)), Float.valueOf(shakeReport.getUsedDiskSpace() / 1024.0f), Float.valueOf(shakeReport.getAvailableDiskSpace() / 1024.0f));
        Intrinsics.c(string, "context.getString(\n     …ilableStorageGB\n        )");
        return string;
    }

    private final String l(ShakeReport shakeReport) {
        return shakeReport.getCurrentView();
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public String a(a aVar) {
        ShakeReport a2 = aVar != null ? aVar.a() : null;
        if (a2 == null) {
            return "";
        }
        Map a10 = a(a2);
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.f33338l = true;
        String h6 = jVar.a().h(a10);
        Intrinsics.c(h6, "GsonBuilder().setPrettyP…eate().toJson(previewMap)");
        return h6;
    }

    private final Map a(ShakeReport shakeReport) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_os);
        Intrinsics.c(string, "context.getString(R.stri…ke_sdk_inspect_ticket_os)");
        linkedHashMap.put(string, g(shakeReport));
        String string2 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_app_version);
        Intrinsics.c(string2, "context.getString(R.stri…spect_ticket_app_version)");
        linkedHashMap.put(string2, b(shakeReport));
        String string3 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_device);
        Intrinsics.c(string3, "context.getString(R.stri…dk_inspect_ticket_device)");
        linkedHashMap.put(string3, c(shakeReport));
        String string4 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_locale);
        Intrinsics.c(string4, "context.getString(R.stri…dk_inspect_ticket_locale)");
        linkedHashMap.put(string4, d(shakeReport));
        String string5 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_used_memory);
        Intrinsics.c(string5, "context.getString(R.stri…spect_ticket_used_memory)");
        linkedHashMap.put(string5, e(shakeReport));
        String string6 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_used_storage);
        Intrinsics.c(string6, "context.getString(R.stri…pect_ticket_used_storage)");
        linkedHashMap.put(string6, k(shakeReport));
        String string7 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_resolution);
        Intrinsics.c(string7, "context.getString(R.stri…nspect_ticket_resolution)");
        linkedHashMap.put(string7, i(shakeReport));
        String string8 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_network);
        Intrinsics.c(string8, "context.getString(R.stri…k_inspect_ticket_network)");
        linkedHashMap.put(string8, f(shakeReport));
        String string9 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_current_view);
        Intrinsics.c(string9, "context.getString(R.stri…pect_ticket_current_view)");
        linkedHashMap.put(string9, l(shakeReport));
        String string10 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_granted_permissions);
        Intrinsics.c(string10, "context.getString(R.stri…cket_granted_permissions)");
        linkedHashMap.put(string10, h(shakeReport));
        String string11 = this.f41387b.getString(R.string.shake_sdk_inspect_ticket_shake_sdk_version);
        Intrinsics.c(string11, "context.getString(R.stri…ticket_shake_sdk_version)");
        linkedHashMap.put(string11, j(shakeReport));
        return linkedHashMap;
    }
}
