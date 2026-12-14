package W4;

import Em.X;
import Hh.C;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Looper;
import android.util.Base64;
import com.adjust.sdk.Constants;
import com.google.android.gms.internal.measurement.C2226l1;
import com.google.android.gms.internal.measurement.C2246n1;
import com.google.android.gms.internal.measurement.C2355y1;
import com.google.android.gms.internal.measurement.K1;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import f4.InterfaceC3273c;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.ByteBuffer;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.jvm.internal.Intrinsics;
import nc.AbstractC4427z;
import nc.InterfaceC4410q;
import org.json.JSONObject;
import t2.InterfaceC4844b;

/* loaded from: classes.dex */
public final class f implements Sh.d, Wd.e, InterfaceC4844b, com.google.gson.internal.n, InterfaceC3273c, Aj.j, InterfaceC4410q {

    /* renamed from: b, reason: collision with root package name */
    public static f f17551b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f f17552c = new f(16);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f f17553d = new f(17);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f f17554e = new f(18);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f f17555f = new f(19);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ f f17556g = new f(20);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f f17557h = new f(21);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ f f17558i = new f(22);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ f f17559j = new f(23);

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ f f17560k = new f(24);

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ f f17561l = new f(25);
    public static final /* synthetic */ f m = new f(26);
    public static final /* synthetic */ f n = new f(27);

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ f f17562o = new f(28);

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ f f17563p = new f(29);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17564a;

    public /* synthetic */ f(int i10) {
        this.f17564a = i10;
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static Wd.c e(x5.f fVar) {
        return new Wd.c(System.currentTimeMillis() + Constants.ONE_HOUR, new C(8), new Wd.b(true, false, false), 10.0d, 1.2d, 60);
    }

    public static Ve.a g(Context context, String[] strArr, String str, X x10) {
        String[] j10 = j(context);
        int length = j10.length;
        int i10 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i10 >= length) {
                return null;
            }
            String str2 = j10[i10];
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i11 = i12;
                }
            }
            if (zipFile != null) {
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 1;
                    if (i13 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb2 = new StringBuilder("lib");
                            char c2 = File.separatorChar;
                            sb2.append(c2);
                            sb2.append(str3);
                            sb2.append(c2);
                            sb2.append(str);
                            String sb3 = sb2.toString();
                            x10.j("Looking for %s in APK %s...", sb3, str2);
                            ZipEntry entry = zipFile.getEntry(sb3);
                            if (entry != null) {
                                return new Ve.a(8, zipFile, entry, false);
                            }
                        }
                        i13 = i14;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i10++;
        }
    }

    public static String[] i(Context context, String str) {
        StringBuilder sb2 = new StringBuilder("lib");
        char c2 = File.separatorChar;
        sb2.append(c2);
        sb2.append("([^\\");
        sb2.append(c2);
        sb2.append("]*)");
        sb2.append(c2);
        sb2.append(str);
        Pattern compile = Pattern.compile(sb2.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : j(context)) {
            try {
                Enumeration<? extends ZipEntry> entries = new ZipFile(new File(str2), 1).entries();
                while (entries.hasMoreElements()) {
                    Matcher matcher = compile.matcher(entries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static String[] j(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    public static final boolean k() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // Wd.e
    public Wd.c a(x5.f fVar, JSONObject jSONObject) {
        return e(fVar);
    }

    @Override // nc.InterfaceC4410q
    public Object b() {
        switch (this.f17564a) {
            case 16:
                return new Boolean(K1.a());
            case 17:
                List list = AbstractC4427z.f52944a;
                return C2355y1.b();
            case 18:
                List list2 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(74, 10L, "measurement.upload.max_realtime_events_per_day").get()).longValue());
            case 19:
                List list3 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(45, "measurement.sgtm.upload.backoff_http_codes", "404,429,503,504").get();
            case 20:
                List list4 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(43, 21600000L, "measurement.sgtm.batch.retry_max_wait").get();
            case 21:
                List list5 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(49, 1000L, "measurement.sgtm.upload.min_delay_after_broadcast").get();
            case 22:
                List list6 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(79, 3600000L, "measurement.upload.window_interval").get();
            case 23:
                List list7 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(27, 60000L, "measurement.alarm_manager.minimum_interval").get();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                List list8 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(77, 1800000L, "measurement.upload.retry_time").get();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                List list9 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(22, 200L, "measurement.audience.filter_result_max_count").get()).longValue());
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                List list10 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(7, "measurement.config.url_authority", "app-measurement.com").get();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                List list11 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(21, 50L, "measurement.experiment.max_ids").get()).longValue());
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                List list12 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(62, 7200000L, "measurement.redaction.app_instance_id.ttl").get();
            default:
                List list13 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(56, "measurement.rb.attribution.uri_authority", "google-analytics.com").get();
        }
    }

    @Override // f4.InterfaceC3273c
    public void d(int i10, Object obj) {
    }

    public String f(List list) {
        Intrinsics.d(list, "list");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(list);
        objectOutputStream.flush();
        String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        Intrinsics.c(encodeToString, "encodeToString(...)");
        return encodeToString;
    }

    @Override // com.google.gson.internal.n
    public Object h() {
        return new LinkedHashMap();
    }

    @Override // Sh.d
    public void p(ByteBuffer byteBuffer, Jh.g gVar) {
        Sh.v.f15106b.getClass();
        Sh.v.a(byteBuffer);
    }

    public f(Jh.b bVar) {
        this.f17564a = 3;
    }
}
