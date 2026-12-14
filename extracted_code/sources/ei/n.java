package ei;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import com.google.firebase.messaging.C2637g;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;
import xe.C5200d;

/* loaded from: classes.dex */
public final class n implements Sh.p, Sh.r {

    /* renamed from: a, reason: collision with root package name */
    public final String f44153a;

    /* renamed from: b, reason: collision with root package name */
    public final Activity f44154b;

    /* renamed from: c, reason: collision with root package name */
    public final Eg.b f44155c;

    /* renamed from: d, reason: collision with root package name */
    public final Eg.b f44156d;

    /* renamed from: e, reason: collision with root package name */
    public final Ah.b f44157e;

    /* renamed from: f, reason: collision with root package name */
    public final Ah.b f44158f;

    /* renamed from: g, reason: collision with root package name */
    public final C5200d f44159g;

    /* renamed from: h, reason: collision with root package name */
    public final ExecutorService f44160h;

    /* renamed from: i, reason: collision with root package name */
    public int f44161i;

    /* renamed from: j, reason: collision with root package name */
    public Uri f44162j;

    /* renamed from: k, reason: collision with root package name */
    public C2637g f44163k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f44164l;

    public n(Activity activity, Eg.b bVar, Eg.b bVar2) {
        Ah.b bVar3 = new Ah.b(activity);
        Ah.b bVar4 = new Ah.b(activity);
        C5200d c5200d = new C5200d(11);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f44164l = new Object();
        this.f44154b = activity;
        this.f44155c = bVar;
        this.f44153a = activity.getPackageName() + ".flutter.image_provider";
        this.f44157e = bVar3;
        this.f44158f = bVar4;
        this.f44159g = c5200d;
        this.f44156d = bVar2;
        this.f44160h = newSingleThreadExecutor;
    }

    public static void b(Function1 function1) {
        s.a(function1, new d("already_active", "Image picker is already active"));
    }

    @Override // Sh.r
    public final boolean a(int i10, String[] strArr, int[] iArr) {
        boolean z5 = iArr.length > 0 && iArr[0] == 0;
        if (i10 != 2345) {
            if (i10 != 2355) {
                return false;
            }
            if (z5) {
                j();
            }
        } else if (z5) {
            i();
        }
        if (!z5 && (i10 == 2345 || i10 == 2355)) {
            c("camera_access_denied", "The user did not allow camera access.");
        }
        return true;
    }

    public final void c(String str, String str2) {
        Function1 function1;
        synchronized (this.f44164l) {
            C2637g c2637g = this.f44163k;
            function1 = c2637g != null ? (Function1) c2637g.f33120d : null;
            this.f44163k = null;
        }
        if (function1 == null) {
            this.f44156d.j(str, str2, null);
        } else {
            s.a(function1, new d(str, str2));
        }
    }

    public final void d(ArrayList arrayList) {
        Function1 function1;
        synchronized (this.f44164l) {
            C2637g c2637g = this.f44163k;
            function1 = c2637g != null ? (Function1) c2637g.f33120d : null;
            this.f44163k = null;
        }
        if (function1 == null) {
            this.f44156d.j(null, null, arrayList);
        } else {
            s.b(arrayList, function1);
        }
    }

    public final void e(String str) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        synchronized (this.f44164l) {
            C2637g c2637g = this.f44163k;
            function1 = c2637g != null ? (Function1) c2637g.f33120d : null;
            this.f44163k = null;
        }
        if (function1 != null) {
            s.b(arrayList, function1);
        } else {
            if (arrayList.isEmpty()) {
                return;
            }
            this.f44156d.j(null, null, arrayList);
        }
    }

    public final ArrayList f(Intent intent, boolean z5) {
        ArrayList arrayList = new ArrayList();
        Uri data = intent.getData();
        C5200d c5200d = this.f44159g;
        Activity activity = this.f44154b;
        if (data != null) {
            c5200d.getClass();
            String j10 = C5200d.j(activity, data);
            if (j10 != null) {
                arrayList.add(new m(j10, null));
                return arrayList;
            }
        } else if (intent.getClipData() != null) {
            for (int i10 = 0; i10 < intent.getClipData().getItemCount(); i10++) {
                Uri uri = intent.getClipData().getItemAt(i10).getUri();
                if (uri != null) {
                    c5200d.getClass();
                    String j11 = C5200d.j(activity, uri);
                    if (j11 != null) {
                        arrayList.add(new m(j11, z5 ? activity.getContentResolver().getType(uri) : null));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public final void g(Intent intent, Uri uri) {
        Activity activity = this.f44154b;
        PackageManager packageManager = activity.getPackageManager();
        Iterator<ResolveInfo> it = (Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(65536L)) : packageManager.queryIntentActivities(intent, 65536)).iterator();
        while (it.hasNext()) {
            activity.grantUriPermission(it.next().activityInfo.packageName, uri, 3);
        }
    }

    public final void h(ArrayList arrayList) {
        q qVar;
        synchronized (this.f44164l) {
            C2637g c2637g = this.f44163k;
            qVar = c2637g != null ? (q) c2637g.f33118b : null;
        }
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        if (qVar == null) {
            while (i10 < arrayList.size()) {
                arrayList2.add(((m) arrayList.get(i10)).f44151a);
                i10++;
            }
            d(arrayList2);
            return;
        }
        while (i10 < arrayList.size()) {
            m mVar = (m) arrayList.get(i10);
            String str = mVar.f44151a;
            String str2 = mVar.f44152b;
            if (str2 == null || !str2.startsWith("video/")) {
                str = this.f44155c.h(mVar.f44151a, qVar.b(), qVar.a(), (int) qVar.c());
            }
            arrayList2.add(str);
            i10++;
        }
        d(arrayList2);
    }

    public final void i() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (this.f44161i == 2) {
            intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
        }
        String uuid = UUID.randomUUID().toString();
        Activity activity = this.f44154b;
        File cacheDir = activity.getCacheDir();
        try {
            cacheDir.mkdirs();
            File createTempFile = File.createTempFile(uuid, ".jpg", cacheDir);
            this.f44162j = Uri.parse("file:" + createTempFile.getAbsolutePath());
            Uri uriForFile = F1.e.getUriForFile(this.f44158f.f829a, this.f44153a, createTempFile);
            intent.putExtra("output", uriForFile);
            g(intent, uriForFile);
            try {
                try {
                    activity.startActivityForResult(intent, 2343);
                } catch (SecurityException e10) {
                    e10.printStackTrace();
                    c("no_available_camera", "No cameras available for taking pictures.");
                }
            } catch (ActivityNotFoundException unused) {
                createTempFile.delete();
                c("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    public final void j() {
        w wVar;
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        synchronized (this.f44164l) {
            C2637g c2637g = this.f44163k;
            wVar = c2637g != null ? (w) c2637g.f33119c : null;
        }
        if (wVar != null && wVar.a() != null) {
            intent.putExtra("android.intent.extra.durationLimit", wVar.a().intValue());
        }
        if (this.f44161i == 2) {
            intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
        }
        String uuid = UUID.randomUUID().toString();
        File cacheDir = this.f44154b.getCacheDir();
        try {
            cacheDir.mkdirs();
            File createTempFile = File.createTempFile(uuid, ".mp4", cacheDir);
            this.f44162j = Uri.parse("file:" + createTempFile.getAbsolutePath());
            Uri uriForFile = F1.e.getUriForFile(this.f44158f.f829a, this.f44153a, createTempFile);
            intent.putExtra("output", uriForFile);
            g(intent, uriForFile);
            try {
                try {
                    this.f44154b.startActivityForResult(intent, 2353);
                } catch (ActivityNotFoundException unused) {
                    createTempFile.delete();
                    c("no_available_camera", "No cameras available for taking pictures.");
                }
            } catch (SecurityException e10) {
                e10.printStackTrace();
                c("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    public final boolean k(q qVar, w wVar, Function1 function1) {
        synchronized (this.f44164l) {
            try {
                if (this.f44163k != null) {
                    return false;
                }
                this.f44163k = new C2637g(qVar, wVar, function1, 3);
                this.f44156d.e();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Sh.p
    public final boolean onActivityResult(int i10, final int i11, final Intent intent) {
        Runnable runnable;
        if (i10 == 2342) {
            final int i12 = 0;
            runnable = new Runnable(this) { // from class: ei.i

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ n f44142b;

                {
                    this.f44142b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    Intent intent6;
                    switch (i12) {
                        case 0:
                            n nVar = this.f44142b;
                            nVar.getClass();
                            if (i11 == -1 && (intent2 = intent) != null) {
                                ArrayList f6 = nVar.f(intent2, false);
                                if (f6 != null) {
                                    nVar.h(f6);
                                    break;
                                } else {
                                    nVar.c("no_valid_image_uri", "Cannot find the selected image.");
                                    break;
                                }
                            } else {
                                nVar.e(null);
                                break;
                            }
                            break;
                        case 1:
                            n nVar2 = this.f44142b;
                            nVar2.getClass();
                            if (i11 == -1 && (intent3 = intent) != null) {
                                ArrayList f10 = nVar2.f(intent3, false);
                                if (f10 != null) {
                                    nVar2.h(f10);
                                    break;
                                } else {
                                    nVar2.c("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                    break;
                                }
                            } else {
                                nVar2.e(null);
                                break;
                            }
                        case 2:
                            n nVar3 = this.f44142b;
                            nVar3.getClass();
                            if (i11 == -1 && (intent4 = intent) != null) {
                                ArrayList f11 = nVar3.f(intent4, false);
                                if (f11 != null) {
                                    nVar3.h(f11);
                                    break;
                                } else {
                                    nVar3.c("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                    break;
                                }
                            } else {
                                nVar3.e(null);
                                break;
                            }
                            break;
                        case 3:
                            n nVar4 = this.f44142b;
                            nVar4.getClass();
                            if (i11 == -1 && (intent5 = intent) != null) {
                                ArrayList f12 = nVar4.f(intent5, true);
                                if (f12 != null) {
                                    nVar4.h(f12);
                                    break;
                                } else {
                                    nVar4.c("no_valid_media_uri", "Cannot find the selected media.");
                                    break;
                                }
                            } else {
                                nVar4.e(null);
                                break;
                            }
                            break;
                        default:
                            n nVar5 = this.f44142b;
                            nVar5.getClass();
                            if (i11 == -1 && (intent6 = intent) != null) {
                                ArrayList f13 = nVar5.f(intent6, false);
                                if (f13 != null && f13.size() >= 1) {
                                    nVar5.e(((m) f13.get(0)).f44151a);
                                    break;
                                } else {
                                    nVar5.c("no_valid_video_uri", "Cannot find the selected video.");
                                    break;
                                }
                            } else {
                                nVar5.e(null);
                                break;
                            }
                            break;
                    }
                }
            };
        } else if (i10 == 2343) {
            final int i13 = 0;
            runnable = new Runnable(this) { // from class: ei.j

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ n f44146b;

                {
                    this.f44146b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i13) {
                        case 0:
                            int i14 = i11;
                            n nVar = this.f44146b;
                            if (i14 != -1) {
                                nVar.e(null);
                                break;
                            } else {
                                Uri uri = nVar.f44162j;
                                Ah.b bVar = nVar.f44158f;
                                if (uri == null) {
                                    uri = Uri.parse(nVar.f44156d.f4282a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                                }
                                final k kVar = new k(nVar, 0);
                                MediaScannerConnection.scanFile(bVar.f829a, new String[]{uri != null ? uri.getPath() : ""}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: ei.l
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str, Uri uri2) {
                                        q qVar;
                                        k kVar2 = k.this;
                                        int i15 = kVar2.f44148a;
                                        n nVar2 = kVar2.f44149b;
                                        switch (i15) {
                                            case 0:
                                                synchronized (nVar2.f44164l) {
                                                    C2637g c2637g = nVar2.f44163k;
                                                    qVar = c2637g != null ? (q) c2637g.f33118b : null;
                                                }
                                                if (qVar == null) {
                                                    nVar2.e(str);
                                                    return;
                                                }
                                                String h6 = nVar2.f44155c.h(str, qVar.b(), qVar.a(), (int) qVar.c());
                                                if (h6 != null && !h6.equals(str)) {
                                                    new File(str).delete();
                                                }
                                                nVar2.e(h6);
                                                return;
                                            default:
                                                nVar2.e(str);
                                                return;
                                        }
                                    }
                                });
                                break;
                            }
                        default:
                            int i15 = i11;
                            n nVar2 = this.f44146b;
                            if (i15 != -1) {
                                nVar2.e(null);
                                break;
                            } else {
                                Uri uri2 = nVar2.f44162j;
                                Ah.b bVar2 = nVar2.f44158f;
                                if (uri2 == null) {
                                    uri2 = Uri.parse(nVar2.f44156d.f4282a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                                }
                                final k kVar2 = new k(nVar2, 1);
                                MediaScannerConnection.scanFile(bVar2.f829a, new String[]{uri2 != null ? uri2.getPath() : ""}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: ei.l
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str, Uri uri22) {
                                        q qVar;
                                        k kVar22 = k.this;
                                        int i152 = kVar22.f44148a;
                                        n nVar22 = kVar22.f44149b;
                                        switch (i152) {
                                            case 0:
                                                synchronized (nVar22.f44164l) {
                                                    C2637g c2637g = nVar22.f44163k;
                                                    qVar = c2637g != null ? (q) c2637g.f33118b : null;
                                                }
                                                if (qVar == null) {
                                                    nVar22.e(str);
                                                    return;
                                                }
                                                String h6 = nVar22.f44155c.h(str, qVar.b(), qVar.a(), (int) qVar.c());
                                                if (h6 != null && !h6.equals(str)) {
                                                    new File(str).delete();
                                                }
                                                nVar22.e(h6);
                                                return;
                                            default:
                                                nVar22.e(str);
                                                return;
                                        }
                                    }
                                });
                                break;
                            }
                    }
                }
            };
        } else if (i10 == 2352) {
            final int i14 = 4;
            runnable = new Runnable(this) { // from class: ei.i

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ n f44142b;

                {
                    this.f44142b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    Intent intent6;
                    switch (i14) {
                        case 0:
                            n nVar = this.f44142b;
                            nVar.getClass();
                            if (i11 == -1 && (intent2 = intent) != null) {
                                ArrayList f6 = nVar.f(intent2, false);
                                if (f6 != null) {
                                    nVar.h(f6);
                                    break;
                                } else {
                                    nVar.c("no_valid_image_uri", "Cannot find the selected image.");
                                    break;
                                }
                            } else {
                                nVar.e(null);
                                break;
                            }
                            break;
                        case 1:
                            n nVar2 = this.f44142b;
                            nVar2.getClass();
                            if (i11 == -1 && (intent3 = intent) != null) {
                                ArrayList f10 = nVar2.f(intent3, false);
                                if (f10 != null) {
                                    nVar2.h(f10);
                                    break;
                                } else {
                                    nVar2.c("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                    break;
                                }
                            } else {
                                nVar2.e(null);
                                break;
                            }
                        case 2:
                            n nVar3 = this.f44142b;
                            nVar3.getClass();
                            if (i11 == -1 && (intent4 = intent) != null) {
                                ArrayList f11 = nVar3.f(intent4, false);
                                if (f11 != null) {
                                    nVar3.h(f11);
                                    break;
                                } else {
                                    nVar3.c("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                    break;
                                }
                            } else {
                                nVar3.e(null);
                                break;
                            }
                            break;
                        case 3:
                            n nVar4 = this.f44142b;
                            nVar4.getClass();
                            if (i11 == -1 && (intent5 = intent) != null) {
                                ArrayList f12 = nVar4.f(intent5, true);
                                if (f12 != null) {
                                    nVar4.h(f12);
                                    break;
                                } else {
                                    nVar4.c("no_valid_media_uri", "Cannot find the selected media.");
                                    break;
                                }
                            } else {
                                nVar4.e(null);
                                break;
                            }
                            break;
                        default:
                            n nVar5 = this.f44142b;
                            nVar5.getClass();
                            if (i11 == -1 && (intent6 = intent) != null) {
                                ArrayList f13 = nVar5.f(intent6, false);
                                if (f13 != null && f13.size() >= 1) {
                                    nVar5.e(((m) f13.get(0)).f44151a);
                                    break;
                                } else {
                                    nVar5.c("no_valid_video_uri", "Cannot find the selected video.");
                                    break;
                                }
                            } else {
                                nVar5.e(null);
                                break;
                            }
                            break;
                    }
                }
            };
        } else if (i10 != 2353) {
            switch (i10) {
                case 2346:
                    final int i15 = 1;
                    runnable = new Runnable(this) { // from class: ei.i

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ n f44142b;

                        {
                            this.f44142b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            Intent intent2;
                            Intent intent3;
                            Intent intent4;
                            Intent intent5;
                            Intent intent6;
                            switch (i15) {
                                case 0:
                                    n nVar = this.f44142b;
                                    nVar.getClass();
                                    if (i11 == -1 && (intent2 = intent) != null) {
                                        ArrayList f6 = nVar.f(intent2, false);
                                        if (f6 != null) {
                                            nVar.h(f6);
                                            break;
                                        } else {
                                            nVar.c("no_valid_image_uri", "Cannot find the selected image.");
                                            break;
                                        }
                                    } else {
                                        nVar.e(null);
                                        break;
                                    }
                                    break;
                                case 1:
                                    n nVar2 = this.f44142b;
                                    nVar2.getClass();
                                    if (i11 == -1 && (intent3 = intent) != null) {
                                        ArrayList f10 = nVar2.f(intent3, false);
                                        if (f10 != null) {
                                            nVar2.h(f10);
                                            break;
                                        } else {
                                            nVar2.c("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                            break;
                                        }
                                    } else {
                                        nVar2.e(null);
                                        break;
                                    }
                                case 2:
                                    n nVar3 = this.f44142b;
                                    nVar3.getClass();
                                    if (i11 == -1 && (intent4 = intent) != null) {
                                        ArrayList f11 = nVar3.f(intent4, false);
                                        if (f11 != null) {
                                            nVar3.h(f11);
                                            break;
                                        } else {
                                            nVar3.c("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                            break;
                                        }
                                    } else {
                                        nVar3.e(null);
                                        break;
                                    }
                                    break;
                                case 3:
                                    n nVar4 = this.f44142b;
                                    nVar4.getClass();
                                    if (i11 == -1 && (intent5 = intent) != null) {
                                        ArrayList f12 = nVar4.f(intent5, true);
                                        if (f12 != null) {
                                            nVar4.h(f12);
                                            break;
                                        } else {
                                            nVar4.c("no_valid_media_uri", "Cannot find the selected media.");
                                            break;
                                        }
                                    } else {
                                        nVar4.e(null);
                                        break;
                                    }
                                    break;
                                default:
                                    n nVar5 = this.f44142b;
                                    nVar5.getClass();
                                    if (i11 == -1 && (intent6 = intent) != null) {
                                        ArrayList f13 = nVar5.f(intent6, false);
                                        if (f13 != null && f13.size() >= 1) {
                                            nVar5.e(((m) f13.get(0)).f44151a);
                                            break;
                                        } else {
                                            nVar5.c("no_valid_video_uri", "Cannot find the selected video.");
                                            break;
                                        }
                                    } else {
                                        nVar5.e(null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    break;
                case 2347:
                    final int i16 = 3;
                    runnable = new Runnable(this) { // from class: ei.i

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ n f44142b;

                        {
                            this.f44142b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            Intent intent2;
                            Intent intent3;
                            Intent intent4;
                            Intent intent5;
                            Intent intent6;
                            switch (i16) {
                                case 0:
                                    n nVar = this.f44142b;
                                    nVar.getClass();
                                    if (i11 == -1 && (intent2 = intent) != null) {
                                        ArrayList f6 = nVar.f(intent2, false);
                                        if (f6 != null) {
                                            nVar.h(f6);
                                            break;
                                        } else {
                                            nVar.c("no_valid_image_uri", "Cannot find the selected image.");
                                            break;
                                        }
                                    } else {
                                        nVar.e(null);
                                        break;
                                    }
                                    break;
                                case 1:
                                    n nVar2 = this.f44142b;
                                    nVar2.getClass();
                                    if (i11 == -1 && (intent3 = intent) != null) {
                                        ArrayList f10 = nVar2.f(intent3, false);
                                        if (f10 != null) {
                                            nVar2.h(f10);
                                            break;
                                        } else {
                                            nVar2.c("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                            break;
                                        }
                                    } else {
                                        nVar2.e(null);
                                        break;
                                    }
                                case 2:
                                    n nVar3 = this.f44142b;
                                    nVar3.getClass();
                                    if (i11 == -1 && (intent4 = intent) != null) {
                                        ArrayList f11 = nVar3.f(intent4, false);
                                        if (f11 != null) {
                                            nVar3.h(f11);
                                            break;
                                        } else {
                                            nVar3.c("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                            break;
                                        }
                                    } else {
                                        nVar3.e(null);
                                        break;
                                    }
                                    break;
                                case 3:
                                    n nVar4 = this.f44142b;
                                    nVar4.getClass();
                                    if (i11 == -1 && (intent5 = intent) != null) {
                                        ArrayList f12 = nVar4.f(intent5, true);
                                        if (f12 != null) {
                                            nVar4.h(f12);
                                            break;
                                        } else {
                                            nVar4.c("no_valid_media_uri", "Cannot find the selected media.");
                                            break;
                                        }
                                    } else {
                                        nVar4.e(null);
                                        break;
                                    }
                                    break;
                                default:
                                    n nVar5 = this.f44142b;
                                    nVar5.getClass();
                                    if (i11 == -1 && (intent6 = intent) != null) {
                                        ArrayList f13 = nVar5.f(intent6, false);
                                        if (f13 != null && f13.size() >= 1) {
                                            nVar5.e(((m) f13.get(0)).f44151a);
                                            break;
                                        } else {
                                            nVar5.c("no_valid_video_uri", "Cannot find the selected video.");
                                            break;
                                        }
                                    } else {
                                        nVar5.e(null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    break;
                case 2348:
                    final int i17 = 2;
                    runnable = new Runnable(this) { // from class: ei.i

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ n f44142b;

                        {
                            this.f44142b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            Intent intent2;
                            Intent intent3;
                            Intent intent4;
                            Intent intent5;
                            Intent intent6;
                            switch (i17) {
                                case 0:
                                    n nVar = this.f44142b;
                                    nVar.getClass();
                                    if (i11 == -1 && (intent2 = intent) != null) {
                                        ArrayList f6 = nVar.f(intent2, false);
                                        if (f6 != null) {
                                            nVar.h(f6);
                                            break;
                                        } else {
                                            nVar.c("no_valid_image_uri", "Cannot find the selected image.");
                                            break;
                                        }
                                    } else {
                                        nVar.e(null);
                                        break;
                                    }
                                    break;
                                case 1:
                                    n nVar2 = this.f44142b;
                                    nVar2.getClass();
                                    if (i11 == -1 && (intent3 = intent) != null) {
                                        ArrayList f10 = nVar2.f(intent3, false);
                                        if (f10 != null) {
                                            nVar2.h(f10);
                                            break;
                                        } else {
                                            nVar2.c("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                            break;
                                        }
                                    } else {
                                        nVar2.e(null);
                                        break;
                                    }
                                case 2:
                                    n nVar3 = this.f44142b;
                                    nVar3.getClass();
                                    if (i11 == -1 && (intent4 = intent) != null) {
                                        ArrayList f11 = nVar3.f(intent4, false);
                                        if (f11 != null) {
                                            nVar3.h(f11);
                                            break;
                                        } else {
                                            nVar3.c("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                            break;
                                        }
                                    } else {
                                        nVar3.e(null);
                                        break;
                                    }
                                    break;
                                case 3:
                                    n nVar4 = this.f44142b;
                                    nVar4.getClass();
                                    if (i11 == -1 && (intent5 = intent) != null) {
                                        ArrayList f12 = nVar4.f(intent5, true);
                                        if (f12 != null) {
                                            nVar4.h(f12);
                                            break;
                                        } else {
                                            nVar4.c("no_valid_media_uri", "Cannot find the selected media.");
                                            break;
                                        }
                                    } else {
                                        nVar4.e(null);
                                        break;
                                    }
                                    break;
                                default:
                                    n nVar5 = this.f44142b;
                                    nVar5.getClass();
                                    if (i11 == -1 && (intent6 = intent) != null) {
                                        ArrayList f13 = nVar5.f(intent6, false);
                                        if (f13 != null && f13.size() >= 1) {
                                            nVar5.e(((m) f13.get(0)).f44151a);
                                            break;
                                        } else {
                                            nVar5.c("no_valid_video_uri", "Cannot find the selected video.");
                                            break;
                                        }
                                    } else {
                                        nVar5.e(null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    break;
                default:
                    return false;
            }
        } else {
            final int i18 = 1;
            runnable = new Runnable(this) { // from class: ei.j

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ n f44146b;

                {
                    this.f44146b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i18) {
                        case 0:
                            int i142 = i11;
                            n nVar = this.f44146b;
                            if (i142 != -1) {
                                nVar.e(null);
                                break;
                            } else {
                                Uri uri = nVar.f44162j;
                                Ah.b bVar = nVar.f44158f;
                                if (uri == null) {
                                    uri = Uri.parse(nVar.f44156d.f4282a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                                }
                                final k kVar = new k(nVar, 0);
                                MediaScannerConnection.scanFile(bVar.f829a, new String[]{uri != null ? uri.getPath() : ""}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: ei.l
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str, Uri uri22) {
                                        q qVar;
                                        k kVar22 = k.this;
                                        int i152 = kVar22.f44148a;
                                        n nVar22 = kVar22.f44149b;
                                        switch (i152) {
                                            case 0:
                                                synchronized (nVar22.f44164l) {
                                                    C2637g c2637g = nVar22.f44163k;
                                                    qVar = c2637g != null ? (q) c2637g.f33118b : null;
                                                }
                                                if (qVar == null) {
                                                    nVar22.e(str);
                                                    return;
                                                }
                                                String h6 = nVar22.f44155c.h(str, qVar.b(), qVar.a(), (int) qVar.c());
                                                if (h6 != null && !h6.equals(str)) {
                                                    new File(str).delete();
                                                }
                                                nVar22.e(h6);
                                                return;
                                            default:
                                                nVar22.e(str);
                                                return;
                                        }
                                    }
                                });
                                break;
                            }
                        default:
                            int i152 = i11;
                            n nVar2 = this.f44146b;
                            if (i152 != -1) {
                                nVar2.e(null);
                                break;
                            } else {
                                Uri uri2 = nVar2.f44162j;
                                Ah.b bVar2 = nVar2.f44158f;
                                if (uri2 == null) {
                                    uri2 = Uri.parse(nVar2.f44156d.f4282a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                                }
                                final k kVar2 = new k(nVar2, 1);
                                MediaScannerConnection.scanFile(bVar2.f829a, new String[]{uri2 != null ? uri2.getPath() : ""}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: ei.l
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str, Uri uri22) {
                                        q qVar;
                                        k kVar22 = k.this;
                                        int i1522 = kVar22.f44148a;
                                        n nVar22 = kVar22.f44149b;
                                        switch (i1522) {
                                            case 0:
                                                synchronized (nVar22.f44164l) {
                                                    C2637g c2637g = nVar22.f44163k;
                                                    qVar = c2637g != null ? (q) c2637g.f33118b : null;
                                                }
                                                if (qVar == null) {
                                                    nVar22.e(str);
                                                    return;
                                                }
                                                String h6 = nVar22.f44155c.h(str, qVar.b(), qVar.a(), (int) qVar.c());
                                                if (h6 != null && !h6.equals(str)) {
                                                    new File(str).delete();
                                                }
                                                nVar22.e(h6);
                                                return;
                                            default:
                                                nVar22.e(str);
                                                return;
                                        }
                                    }
                                });
                                break;
                            }
                    }
                }
            };
        }
        this.f44160h.execute(runnable);
        return true;
    }
}
