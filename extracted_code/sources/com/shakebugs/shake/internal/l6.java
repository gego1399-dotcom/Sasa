package com.shakebugs.shake.internal;

import Em.InterfaceC0301f;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.shakebugs.shake.internal.domain.models.RemoteShakeFile;
import com.shakebugs.shake.internal.domain.models.RemoteUrl;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.report.ShakeFile;
import io.sentry.protocol.User;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class l6 {

    /* renamed from: b, reason: collision with root package name */
    public static n6 f40806b;

    /* renamed from: e, reason: collision with root package name */
    private static HandlerThreadC2812z1 f40809e;

    /* renamed from: a, reason: collision with root package name */
    private final Context f40811a;

    /* renamed from: c, reason: collision with root package name */
    private static final Map f40807c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private static final Handler f40808d = new Handler();

    /* renamed from: f, reason: collision with root package name */
    private static final o6 f40810f = new o6();

    public l6(Context context) {
        this.f40811a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(File file) {
        String absolutePath = file.getAbsolutePath();
        Long l10 = (Long) f40807c.get(absolutePath);
        if (l10 == null) {
            l10 = 5L;
        }
        long longValue = l10.longValue() + l10.longValue();
        HandlerThreadC2812z1 handlerThreadC2812z1 = new HandlerThreadC2812z1("RetryWorkerThread");
        f40809e = handlerThreadC2812z1;
        Y0 y02 = new Y0(longValue, absolutePath, 0);
        handlerThreadC2812z1.start();
        HandlerThreadC2812z1 handlerThreadC2812z12 = f40809e;
        handlerThreadC2812z12.getClass();
        handlerThreadC2812z12.f41468a = new Handler(handlerThreadC2812z12.getLooper());
        f40809e.f41468a.post(y02);
    }

    public void f() {
        f(this.f40811a);
        new We.b(this.f40811a).execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int c(Context context) {
        File[] listFiles;
        if (context == null || (listFiles = e(context).listFiles()) == null) {
            return 0;
        }
        return listFiles.length;
    }

    private static void d(File file) {
        C2723b2.a(file.getParentFile(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File d(Context context) {
        File file = new File(e(context), "report" + C2723b2.a());
        file.mkdirs();
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static p6 f(File file) {
        ShakeReport b7 = f40810f.b(file);
        if (b7 == null) {
            C2723b2.a(file.getParentFile(), false);
            return new p6(true, "");
        }
        n9 Y10 = t7.Y();
        if (Y10 == null) {
            return new p6(false, "");
        }
        try {
            if (!TextUtils.isEmpty(b7.getLocalScreenshot())) {
                Em.V A9 = Y10.a(new File(b7.getLocalScreenshot())).A();
                if (A9.f4411a.b()) {
                    Object obj = A9.f4412b;
                    String url = obj != null ? ((RemoteUrl) obj).getUrl() : null;
                    b7.setLocalScreenshot("");
                    b7.setRemoteScreenshot(url);
                } else if (A9.f4411a.f5855d == 413) {
                    b7.setLocalScreenshot("");
                } else {
                    a(file, b7);
                    return new p6(false, "");
                }
            }
            if (!TextUtils.isEmpty(b7.getLocalVideo())) {
                Em.V A10 = Y10.a(new File(b7.getLocalVideo())).A();
                if (A10.f4411a.b()) {
                    Object obj2 = A10.f4412b;
                    String url2 = obj2 != null ? ((RemoteUrl) obj2).getUrl() : null;
                    b7.setLocalVideo("");
                    b7.setRemoteVideo(url2);
                } else if (A10.f4411a.f5855d == 413) {
                    b7.setLocalVideo("");
                } else {
                    a(file, b7);
                    return new p6(false, "");
                }
            }
            ListIterator<ShakeFile> listIterator = b7.getLocalFiles().listIterator();
            ListIterator<RemoteShakeFile> listIterator2 = b7.getRemoteFiles().listIterator();
            while (listIterator.hasNext()) {
                Em.V A11 = Y10.a(listIterator.next().getFile()).A();
                if (A11.f4411a.b()) {
                    Object obj3 = A11.f4412b;
                    String url3 = obj3 != null ? ((RemoteUrl) obj3).getUrl() : null;
                    listIterator.remove();
                    listIterator2.add(new RemoteShakeFile(url3));
                } else if (A11.f4411a.f5855d == 413) {
                    listIterator.remove();
                } else {
                    a(file, b7);
                    return new p6(false, "");
                }
            }
            InterfaceC0301f a2 = Y10.a(b7);
            if (a2 == null) {
                return new p6(false, "");
            }
            Em.V A12 = a2.A();
            if (A12.f4411a.b()) {
                C2723b2.a(file.getParentFile(), false);
                C2806x1 k10 = t7.k();
                if (k10 != null) {
                    k10.a((Unit) null);
                }
                return new p6(true, a(A12));
            }
            int i10 = A12.f4411a.f5855d;
            if (i10 == 403) {
                c(file);
                return new p6(true, "");
            }
            if (i10 == 413) {
                d(file);
                return new p6(true, "");
            }
            a(file, b7);
            return new p6(false, "");
        } catch (Exception unused) {
            a(file, b7);
            return new p6(false, "");
        }
    }

    public void a(ShakeReport shakeReport, i8 i8Var) {
        new Ha.i(AbstractC2792t0.b(), shakeReport, i8Var).execute(new Void[0]);
    }

    private static void c(File file) {
        AbstractC2792t0.d(true);
        a6.a((Context) AbstractC2792t0.b(), "is_archived", true);
        C2723b2.a(file.getParentFile(), false);
    }

    public void a(ShakeReport shakeReport) {
        f40810f.a(shakeReport, d(this.f40811a));
    }

    private static String a(Em.V v10) {
        try {
            Object obj = v10.f4412b;
            if (obj != null) {
                return new JSONObject(((Gl.L) obj).d()).optString(User.JsonKeys.ID, "");
            }
        } catch (Exception unused) {
        }
        return "";
    }

    private static void a(File file, ShakeReport shakeReport) {
        File parentFile = file.getParentFile();
        file.delete();
        f40810f.a(shakeReport, parentFile);
    }

    public List e() {
        ArrayList arrayList = new ArrayList();
        File[] listFiles = e(this.f40811a).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                ShakeReport b7 = f40810f.b(new File(file, "report.object"));
                if (b7 != null) {
                    arrayList.add(b7);
                }
            }
        }
        return arrayList;
    }

    public static File e(Context context) {
        File dir = context.getDir("reports", 0);
        dir.mkdirs();
        return dir;
    }

    private void f(Context context) {
        if (c(context) > 0) {
            d4.a("Stopping all pending report upload tasks and resetting retries count.");
            f40808d.removeCallbacksAndMessages(null);
            HandlerThreadC2812z1 handlerThreadC2812z1 = f40809e;
            if (handlerThreadC2812z1 != null) {
                handlerThreadC2812z1.quit();
            }
            f40807c.clear();
        }
    }
}
