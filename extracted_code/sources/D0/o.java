package D0;

import U.u;
import a0.EnumC1091t;
import android.R;
import android.app.ActivityManager;
import android.app.Application;
import android.app.RemoteAction;
import android.app.job.JobInfo;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Typeface;
import android.graphics.drawable.Icon;
import android.icu.text.DecimalFormatSymbols;
import android.location.LocationManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.text.PrecomputedText;
import android.view.DisplayCutout;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.webkit.TracingConfig;
import android.webkit.TracingController;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.adjust.sdk.AdjustConfig;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.android.SystemUtils;
import com.oppwa.mobile.connect.BuildConfig;
import io.sentry.protocol.User;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public abstract class o {
    public static void A(String str) {
        WebView.setDataDirectorySuffix(str);
    }

    public static void B(TextView textView, int i10) {
        textView.setFirstBaselineToTopHeight(i10);
    }

    public static void C(ViewStructure viewStructure, int i10) {
        viewStructure.setMaxTextLength(i10);
    }

    public static void D(View view, int i10) {
        view.setOutlineAmbientShadowColor(i10);
    }

    public static void E(View view, int i10) {
        view.setOutlineSpotShadowColor(i10);
    }

    public static final void F(JobInfo.Builder builder, NetworkRequest networkRequest) {
        Intrinsics.d(builder, "builder");
        builder.setRequiredNetwork(networkRequest);
    }

    public static boolean G(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }

    public static void H(TracingController tracingController, C4.k kVar) {
        tracingController.start(new TracingConfig.Builder().addCategories(kVar.f2553a).addCategories(kVar.f2554b).setTracingMode(kVar.f2555c).build());
    }

    public static boolean I(TracingController tracingController, OutputStream outputStream, Executor executor) {
        return tracingController.stop(outputStream, executor);
    }

    public static void a(Menu menu, int i10, Context context, TextClassification textClassification, int i11) {
        if (i11 < 0) {
            MenuItem add = menu.add(R.id.textAssist, R.id.textAssist, i10, textClassification.getLabel());
            add.setShowAsAction(2);
            add.setIcon(textClassification.getIcon());
            add.setOnMenuItemClickListener(new U.c(1, context, textClassification));
            return;
        }
        boolean z5 = i11 == 0;
        RemoteAction remoteAction = textClassification.getActions().get(i11);
        MenuItem add2 = menu.add(R.id.textAssist, z5 ? 16908353 : 0, i10, remoteAction.getTitle());
        add2.setShowAsAction(z5 ? 2 : 0);
        if (z5 || remoteAction.shouldShowIcon()) {
            add2.setIcon(remoteAction.getIcon().loadDrawable(context));
        }
        add2.setOnMenuItemClickListener(new u(0, remoteAction));
    }

    public static Typeface b(Typeface typeface, int i10, boolean z5) {
        return Typeface.create(typeface, i10, z5);
    }

    public static TextClassifier c(Context context, EnumC1091t enumC1091t) {
        String str;
        TextClassificationManager textClassificationManager = (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
        int ordinal = enumC1091t.ordinal();
        if (ordinal == 0) {
            str = "edittext";
        } else {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            str = "textview";
        }
        return textClassificationManager.createTextClassificationSession(new TextClassificationContext.Builder(context.getPackageName(), str).build());
    }

    public static boolean d(Context context) {
        Collection collection;
        String str;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object obj;
        int collectionSizeOrDefault;
        Intrinsics.d(context, "context");
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.listOf("com.lody.virtual.client.VClient", "com.lody.virtual.client.core.VirtualCore", "com.lody.virtual.server.pm.VPackageManagerService", "com.vmos.vmlib.VmosEngine").iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            try {
                Class.forName((String) it.next());
                arrayList.add("VIRTUAL_CLASS");
                break;
            } catch (Throwable unused) {
            }
        }
        if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).uid != Process.myUid()) {
            arrayList.add("UID_MISMATCH");
        }
        String absolutePath = context.getFilesDir().getAbsolutePath();
        Intrinsics.c(absolutePath, "getAbsolutePath(...)");
        String lowerCase = absolutePath.toLowerCase(Locale.ROOT);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        List listOf = CollectionsKt.listOf("virtual", "parallel", "vmos", "container");
        if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
            Iterator it2 = listOf.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (StringsKt.w1(lowerCase, (String) it2.next(), false)) {
                    arrayList.add("FS_REDIRECT");
                    break;
                }
            }
        }
        Set o02 = ArraysKt.o0(new String[]{"com.lbe.parallel", "com.parallel.space", "com.lbe.parallel.intl", "com.excelliance.multiaccount", "com.dualspace.clone", "com.vmos.pro", "com.vmos.glb", "com.vmos.google", "com.lody.virtual", "com.pspace.vandroid", "com.x8zs.sandbox", "com.super.clone", "com.cloneapp.virtual", "com.vmos.ggp", "io.va.exposed64", "com.excelliance.multiaccounts", "multi.parallel.dualspace.cloner", "do.multiple.cloner", "com.polestar.super.clone", "com.polestar.super.clone.arm32", "com.ludashi.dualspace", "com.xunijun.app.gp", "com.dualspace.multiple.accounts.appcloner", "com.pengyou.cloneapp", "antmobi.parallelspace.dualspace.clonewhatsapp.appcloner", "com.cmaster.cloner"});
        try {
            List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
            Intrinsics.c(installedPackages, "getInstalledPackages(...)");
            List<PackageInfo> list = installedPackages;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
            Iterator<T> it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList2.add(((PackageInfo) it3.next()).packageName);
            }
            collection = CollectionsKt.R(CollectionsKt.K0(arrayList2), o02);
        } catch (Throwable unused2) {
            collection = kotlin.collections.u.f50854a;
        }
        if (!collection.isEmpty()) {
            arrayList.add("CONTAINER_APP");
        }
        if (Build.VERSION.SDK_INT >= 28) {
            str = Application.getProcessName();
        } else {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                Iterator<T> it4 = runningAppProcesses.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it4.next();
                    if (((ActivityManager.RunningAppProcessInfo) obj).pid == Process.myPid()) {
                        break;
                    }
                }
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                if (runningAppProcessInfo != null) {
                    str = runningAppProcessInfo.processName;
                }
            }
            str = null;
        }
        if (str == null) {
            str = "";
        }
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        Intrinsics.c(lowerCase2, "toLowerCase(...)");
        List listOf2 = CollectionsKt.listOf("vmos", "virtual", "parallel", "clone", AdjustConfig.ENVIRONMENT_SANDBOX);
        if (!(listOf2 instanceof Collection) || !listOf2.isEmpty()) {
            Iterator it5 = listOf2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                if (StringsKt.w1(lowerCase2, (String) it5.next(), false)) {
                    arrayList.add("CLONE_PROCESS");
                    break;
                }
            }
        }
        return arrayList.contains("VIRTUAL_CLASS") || arrayList.contains("CONTAINER_APP") || arrayList.contains("FS_REDIRECT") || arrayList.size() >= 2;
    }

    public static List e(DisplayCutout displayCutout) {
        return displayCutout.getBoundingRects();
    }

    public static String[] f(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    public static int g(Object obj) {
        return ((Icon) obj).getResId();
    }

    public static String h(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    public static int i(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int j(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int k(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int l(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    public static PrecomputedText.Params m(AppCompatTextView appCompatTextView) {
        return appCompatTextView.getTextMetricsParams();
    }

    public static TracingController n() {
        return TracingController.getInstance();
    }

    public static int o(Object obj) {
        return ((Icon) obj).getType();
    }

    public static Uri p(Object obj) {
        return ((Icon) obj).getUri();
    }

    public static ClassLoader q() {
        return WebView.getWebViewClassLoader();
    }

    public static Looper r(WebView webView) {
        return webView.getWebViewLooper();
    }

    public static boolean s(LocationManager locationManager) {
        return locationManager.isLocationEnabled();
    }

    public static boolean t(TracingController tracingController) {
        return tracingController.isTracing();
    }

    public static ArrayList u(Context context) {
        int collectionSizeOrDefault;
        String str;
        Intrinsics.d(context, "context");
        Object systemService = context.getSystemService("audio");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioDeviceInfo[] devices = ((AudioManager) systemService).getDevices(1);
        Intrinsics.checkNotNull(devices);
        List o3 = ArraysKt.o(devices);
        ArrayList arrayList = new ArrayList();
        for (Object obj : o3) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            if (audioDeviceInfo.isSource() && audioDeviceInfo.getType() != 18 && audioDeviceInfo.getType() != 25 && audioDeviceInfo.getType() != 28) {
                arrayList.add(obj);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) it.next();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(audioDeviceInfo2.getProductName());
            sb2.append(" (");
            int type = audioDeviceInfo2.getType();
            switch (type) {
                case 0:
                    str = SystemUtils.UNKNOWN;
                    break;
                case 1:
                    str = "built-in earpiece";
                    break;
                case 2:
                    str = "built-in speaker";
                    break;
                case 3:
                    str = "wired headset";
                    break;
                case 4:
                    str = "wired headphones";
                    break;
                case 5:
                    str = "line analog";
                    break;
                case 6:
                    str = "line digital";
                    break;
                case 7:
                    str = "Bluetooth telephony SCO";
                    break;
                case 8:
                    str = "Bluetooth A2DP";
                    break;
                case 9:
                    str = "HDMI";
                    break;
                case 10:
                    str = "HDMI audio return channel";
                    break;
                case 11:
                    str = "USB device";
                    break;
                case 12:
                    str = "USB accessory";
                    break;
                case 13:
                    str = "dock";
                    break;
                case 14:
                    str = "FM";
                    break;
                case 15:
                    str = "built-in microphone";
                    break;
                case 16:
                    str = "FM tuner";
                    break;
                case 17:
                    str = "TV tuner";
                    break;
                case 18:
                    str = "telephony";
                    break;
                case 19:
                    str = "auxiliary line-level connectors";
                    break;
                case 20:
                    str = "IP";
                    break;
                case 21:
                    str = "bus";
                    break;
                case 22:
                    str = "USB headset";
                    break;
                case 23:
                    str = "hearing aid";
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    str = "built-in speaker safe";
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    str = "remote submix";
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    str = "BLE headset";
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    str = "BLE speaker";
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    str = "echo reference";
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    str = "HDMI enhanced ARC";
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    str = "BLE broadcast";
                    break;
                default:
                    str = j0.f.f(type, "unknown=");
                    break;
            }
            sb2.append(str);
            if (Build.VERSION.SDK_INT >= 28) {
                sb2.append(", " + audioDeviceInfo2.getAddress());
            }
            sb2.append(")");
            arrayList2.add(y.q(new Pair(User.JsonKeys.ID, String.valueOf(audioDeviceInfo2.getId())), new Pair("label", sb2.toString())));
        }
        return arrayList2;
    }

    public static void v(View view) {
        view.resetPivot();
    }

    public static int w(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int x(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int y(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int z(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }
}
