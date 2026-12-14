package fi;

import Em.X;
import Rh.J;
import Sh.f;
import android.content.Context;
import android.util.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.sentry.hints.j;
import java.io.File;
import java.util.ArrayList;

/* renamed from: fi.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3315d implements Oh.b {

    /* renamed from: a, reason: collision with root package name */
    public Context f44772a;

    public static void b(f fVar, final C3315d c3315d) {
        j b7 = fVar.b();
        C3313b c3313b = C3313b.f44769a;
        X x10 = new X(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getTemporaryPath", c3313b, b7, 3);
        if (c3315d != null) {
            final int i10 = 0;
            x10.q(new Sh.b(c3315d) { // from class: fi.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3315d f44768b;

                {
                    this.f44768b = c3315d;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i10) {
                        case 0:
                            C3315d c3315d2 = this.f44768b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c3315d2.f44772a.getCacheDir().getPath());
                            } catch (Throwable th2) {
                                arrayList = Zl.b.I(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3315d c3315d3 = this.f44768b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c3315d3.f44772a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th3) {
                                arrayList2 = Zl.b.I(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3315d c3315d4 = this.f44768b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c3315d4.f44772a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th4) {
                                arrayList3 = Zl.b.I(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            C3315d c3315d5 = this.f44768b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c3315d5.f44772a.getCacheDir().getPath());
                            } catch (Throwable th5) {
                                arrayList4 = Zl.b.I(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            C3315d c3315d6 = this.f44768b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c3315d6.f44772a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th6) {
                                arrayList5 = Zl.b.I(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            C3315d c3315d7 = this.f44768b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c3315d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c3315d7.f44772a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th7) {
                                arrayList6 = Zl.b.I(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        default:
                            C3315d c3315d8 = this.f44768b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c3315d8.a((EnumC3314c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th8) {
                                arrayList8 = Zl.b.I(th8);
                            }
                            j10.k(arrayList8);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationSupportPath", c3313b, b7, 3);
        if (c3315d != null) {
            final int i11 = 1;
            x11.q(new Sh.b(c3315d) { // from class: fi.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3315d f44768b;

                {
                    this.f44768b = c3315d;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i11) {
                        case 0:
                            C3315d c3315d2 = this.f44768b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c3315d2.f44772a.getCacheDir().getPath());
                            } catch (Throwable th2) {
                                arrayList = Zl.b.I(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3315d c3315d3 = this.f44768b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c3315d3.f44772a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th3) {
                                arrayList2 = Zl.b.I(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3315d c3315d4 = this.f44768b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c3315d4.f44772a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th4) {
                                arrayList3 = Zl.b.I(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            C3315d c3315d5 = this.f44768b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c3315d5.f44772a.getCacheDir().getPath());
                            } catch (Throwable th5) {
                                arrayList4 = Zl.b.I(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            C3315d c3315d6 = this.f44768b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c3315d6.f44772a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th6) {
                                arrayList5 = Zl.b.I(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            C3315d c3315d7 = this.f44768b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c3315d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c3315d7.f44772a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th7) {
                                arrayList6 = Zl.b.I(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        default:
                            C3315d c3315d8 = this.f44768b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c3315d8.a((EnumC3314c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th8) {
                                arrayList8 = Zl.b.I(th8);
                            }
                            j10.k(arrayList8);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationDocumentsPath", c3313b, b7, 3);
        if (c3315d != null) {
            final int i12 = 2;
            x12.q(new Sh.b(c3315d) { // from class: fi.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3315d f44768b;

                {
                    this.f44768b = c3315d;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i12) {
                        case 0:
                            C3315d c3315d2 = this.f44768b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c3315d2.f44772a.getCacheDir().getPath());
                            } catch (Throwable th2) {
                                arrayList = Zl.b.I(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3315d c3315d3 = this.f44768b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c3315d3.f44772a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th3) {
                                arrayList2 = Zl.b.I(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3315d c3315d4 = this.f44768b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c3315d4.f44772a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th4) {
                                arrayList3 = Zl.b.I(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            C3315d c3315d5 = this.f44768b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c3315d5.f44772a.getCacheDir().getPath());
                            } catch (Throwable th5) {
                                arrayList4 = Zl.b.I(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            C3315d c3315d6 = this.f44768b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c3315d6.f44772a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th6) {
                                arrayList5 = Zl.b.I(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            C3315d c3315d7 = this.f44768b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c3315d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c3315d7.f44772a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th7) {
                                arrayList6 = Zl.b.I(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        default:
                            C3315d c3315d8 = this.f44768b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c3315d8.a((EnumC3314c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th8) {
                                arrayList8 = Zl.b.I(th8);
                            }
                            j10.k(arrayList8);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationCachePath", c3313b, b7, 3);
        if (c3315d != null) {
            final int i13 = 3;
            x13.q(new Sh.b(c3315d) { // from class: fi.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3315d f44768b;

                {
                    this.f44768b = c3315d;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i13) {
                        case 0:
                            C3315d c3315d2 = this.f44768b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c3315d2.f44772a.getCacheDir().getPath());
                            } catch (Throwable th2) {
                                arrayList = Zl.b.I(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3315d c3315d3 = this.f44768b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c3315d3.f44772a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th3) {
                                arrayList2 = Zl.b.I(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3315d c3315d4 = this.f44768b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c3315d4.f44772a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th4) {
                                arrayList3 = Zl.b.I(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            C3315d c3315d5 = this.f44768b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c3315d5.f44772a.getCacheDir().getPath());
                            } catch (Throwable th5) {
                                arrayList4 = Zl.b.I(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            C3315d c3315d6 = this.f44768b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c3315d6.f44772a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th6) {
                                arrayList5 = Zl.b.I(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            C3315d c3315d7 = this.f44768b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c3315d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c3315d7.f44772a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th7) {
                                arrayList6 = Zl.b.I(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        default:
                            C3315d c3315d8 = this.f44768b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c3315d8.a((EnumC3314c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th8) {
                                arrayList8 = Zl.b.I(th8);
                            }
                            j10.k(arrayList8);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePath", c3313b, b7, 3);
        if (c3315d != null) {
            final int i14 = 4;
            x14.q(new Sh.b(c3315d) { // from class: fi.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3315d f44768b;

                {
                    this.f44768b = c3315d;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i14) {
                        case 0:
                            C3315d c3315d2 = this.f44768b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c3315d2.f44772a.getCacheDir().getPath());
                            } catch (Throwable th2) {
                                arrayList = Zl.b.I(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3315d c3315d3 = this.f44768b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c3315d3.f44772a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th3) {
                                arrayList2 = Zl.b.I(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3315d c3315d4 = this.f44768b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c3315d4.f44772a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th4) {
                                arrayList3 = Zl.b.I(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            C3315d c3315d5 = this.f44768b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c3315d5.f44772a.getCacheDir().getPath());
                            } catch (Throwable th5) {
                                arrayList4 = Zl.b.I(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            C3315d c3315d6 = this.f44768b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c3315d6.f44772a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th6) {
                                arrayList5 = Zl.b.I(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            C3315d c3315d7 = this.f44768b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c3315d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c3315d7.f44772a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th7) {
                                arrayList6 = Zl.b.I(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        default:
                            C3315d c3315d8 = this.f44768b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c3315d8.a((EnumC3314c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th8) {
                                arrayList8 = Zl.b.I(th8);
                            }
                            j10.k(arrayList8);
                            break;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalCachePaths", c3313b, b7, 3);
        if (c3315d != null) {
            final int i15 = 5;
            x15.q(new Sh.b(c3315d) { // from class: fi.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3315d f44768b;

                {
                    this.f44768b = c3315d;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i15) {
                        case 0:
                            C3315d c3315d2 = this.f44768b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c3315d2.f44772a.getCacheDir().getPath());
                            } catch (Throwable th2) {
                                arrayList = Zl.b.I(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3315d c3315d3 = this.f44768b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c3315d3.f44772a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th3) {
                                arrayList2 = Zl.b.I(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3315d c3315d4 = this.f44768b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c3315d4.f44772a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th4) {
                                arrayList3 = Zl.b.I(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            C3315d c3315d5 = this.f44768b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c3315d5.f44772a.getCacheDir().getPath());
                            } catch (Throwable th5) {
                                arrayList4 = Zl.b.I(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            C3315d c3315d6 = this.f44768b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c3315d6.f44772a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th6) {
                                arrayList5 = Zl.b.I(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            C3315d c3315d7 = this.f44768b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c3315d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c3315d7.f44772a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th7) {
                                arrayList6 = Zl.b.I(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        default:
                            C3315d c3315d8 = this.f44768b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c3315d8.a((EnumC3314c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th8) {
                                arrayList8 = Zl.b.I(th8);
                            }
                            j10.k(arrayList8);
                            break;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        X x16 = new X(fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePaths", c3313b, b7, 3);
        if (c3315d == null) {
            x16.q(null);
        } else {
            final int i16 = 6;
            x16.q(new Sh.b(c3315d) { // from class: fi.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3315d f44768b;

                {
                    this.f44768b = c3315d;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i16) {
                        case 0:
                            C3315d c3315d2 = this.f44768b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c3315d2.f44772a.getCacheDir().getPath());
                            } catch (Throwable th2) {
                                arrayList = Zl.b.I(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3315d c3315d3 = this.f44768b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c3315d3.f44772a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th3) {
                                arrayList2 = Zl.b.I(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3315d c3315d4 = this.f44768b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c3315d4.f44772a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th4) {
                                arrayList3 = Zl.b.I(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            C3315d c3315d5 = this.f44768b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c3315d5.f44772a.getCacheDir().getPath());
                            } catch (Throwable th5) {
                                arrayList4 = Zl.b.I(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            C3315d c3315d6 = this.f44768b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c3315d6.f44772a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th6) {
                                arrayList5 = Zl.b.I(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            C3315d c3315d7 = this.f44768b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c3315d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c3315d7.f44772a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th7) {
                                arrayList6 = Zl.b.I(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        default:
                            C3315d c3315d8 = this.f44768b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c3315d8.a((EnumC3314c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th8) {
                                arrayList8 = Zl.b.I(th8);
                            }
                            j10.k(arrayList8);
                            break;
                    }
                }
            });
        }
    }

    public final ArrayList a(EnumC3314c enumC3314c) {
        String str;
        ArrayList arrayList = new ArrayList();
        Context context = this.f44772a;
        switch (enumC3314c) {
            case ROOT:
                str = null;
                break;
            case MUSIC:
                str = "music";
                break;
            case PODCASTS:
                str = "podcasts";
                break;
            case RINGTONES:
                str = "ringtones";
                break;
            case ALARMS:
                str = "alarms";
                break;
            case NOTIFICATIONS:
                str = "notifications";
                break;
            case PICTURES:
                str = "pictures";
                break;
            case MOVIES:
                str = "movies";
                break;
            case DOWNLOADS:
                str = "downloads";
                break;
            case DCIM:
                str = "dcim";
                break;
            case DOCUMENTS:
                str = "documents";
                break;
            default:
                throw new RuntimeException("Unrecognized directory: " + enumC3314c);
        }
        for (File file : context.getExternalFilesDirs(str)) {
            if (file != null) {
                arrayList.add(file.getAbsolutePath());
            }
        }
        return arrayList;
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        try {
            b(fVar, this);
        } catch (Exception e10) {
            Log.e("PathProviderPlugin", "Received exception while setting up PathProviderPlugin", e10);
        }
        this.f44772a = context;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        b(flutterPlugin$FlutterPluginBinding.f47278c, null);
    }
}
