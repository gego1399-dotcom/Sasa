package gi;

import Em.X;
import Rh.J;
import a.AbstractC1046a;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import xe.C5200d;

/* renamed from: gi.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3385a implements Oh.b {

    /* renamed from: a, reason: collision with root package name */
    public SharedPreferences f45387a;

    /* renamed from: b, reason: collision with root package name */
    public final C5200d f45388b = new C5200d(12);

    public static void d(Sh.f fVar, final C3385a c3385a) {
        io.sentry.hints.j b7 = fVar.b();
        C3386b c3386b = C3386b.f45389b;
        X x10 = new X(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.remove", c3386b, b7, 3);
        if (c3385a != null) {
            final int i10 = 0;
            x10.q(new Sh.b(c3385a) { // from class: gi.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3385a f45392b;

                {
                    this.f45392b = c3385a;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i10) {
                        case 0:
                            C3385a c3385a2 = this.f45392b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c3385a2.f45387a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th2) {
                                arrayList = AbstractC1046a.V(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3385a c3385a3 = this.f45392b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c3385a3.f45387a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th3) {
                                arrayList2 = AbstractC1046a.V(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3385a c3385a4 = this.f45392b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c3385a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1046a.V(th4);
                            }
                            j10.k(arrayList4);
                            break;
                        case 3:
                            C3385a c3385a5 = this.f45392b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c3385a5.f45387a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th5) {
                                arrayList6 = AbstractC1046a.V(th5);
                            }
                            j10.k(arrayList6);
                            break;
                        case 4:
                            C3385a c3385a6 = this.f45392b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d7 = (Double) arrayList9.get(1);
                            try {
                                c3385a6.getClass();
                                String d8 = Double.toString(d7.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c3385a6.f45387a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d8).commit()));
                            } catch (Throwable th6) {
                                arrayList8 = AbstractC1046a.V(th6);
                            }
                            j10.k(arrayList8);
                            break;
                        case 5:
                            C3385a c3385a7 = this.f45392b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c3385a7.f45387a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th7) {
                                arrayList10 = AbstractC1046a.V(th7);
                            }
                            j10.k(arrayList10);
                            break;
                        case 6:
                            C3385a c3385a8 = this.f45392b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c3385a8.f45387a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c3385a8.f45388b.e(list)).commit()));
                            } catch (Throwable th8) {
                                arrayList12 = AbstractC1046a.V(th8);
                            }
                            j10.k(arrayList12);
                            break;
                        case 7:
                            C3385a c3385a9 = this.f45392b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c3385a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th9) {
                                arrayList14 = AbstractC1046a.V(th9);
                            }
                            j10.k(arrayList14);
                            break;
                        default:
                            C3385a c3385a10 = this.f45392b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c3385a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th10) {
                                arrayList16 = AbstractC1046a.V(th10);
                            }
                            j10.k(arrayList16);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setBool", c3386b, b7, 3);
        if (c3385a != null) {
            final int i11 = 1;
            x11.q(new Sh.b(c3385a) { // from class: gi.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3385a f45392b;

                {
                    this.f45392b = c3385a;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i11) {
                        case 0:
                            C3385a c3385a2 = this.f45392b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c3385a2.f45387a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th2) {
                                arrayList = AbstractC1046a.V(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3385a c3385a3 = this.f45392b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c3385a3.f45387a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th3) {
                                arrayList2 = AbstractC1046a.V(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3385a c3385a4 = this.f45392b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c3385a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1046a.V(th4);
                            }
                            j10.k(arrayList4);
                            break;
                        case 3:
                            C3385a c3385a5 = this.f45392b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c3385a5.f45387a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th5) {
                                arrayList6 = AbstractC1046a.V(th5);
                            }
                            j10.k(arrayList6);
                            break;
                        case 4:
                            C3385a c3385a6 = this.f45392b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d7 = (Double) arrayList9.get(1);
                            try {
                                c3385a6.getClass();
                                String d8 = Double.toString(d7.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c3385a6.f45387a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d8).commit()));
                            } catch (Throwable th6) {
                                arrayList8 = AbstractC1046a.V(th6);
                            }
                            j10.k(arrayList8);
                            break;
                        case 5:
                            C3385a c3385a7 = this.f45392b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c3385a7.f45387a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th7) {
                                arrayList10 = AbstractC1046a.V(th7);
                            }
                            j10.k(arrayList10);
                            break;
                        case 6:
                            C3385a c3385a8 = this.f45392b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c3385a8.f45387a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c3385a8.f45388b.e(list)).commit()));
                            } catch (Throwable th8) {
                                arrayList12 = AbstractC1046a.V(th8);
                            }
                            j10.k(arrayList12);
                            break;
                        case 7:
                            C3385a c3385a9 = this.f45392b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c3385a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th9) {
                                arrayList14 = AbstractC1046a.V(th9);
                            }
                            j10.k(arrayList14);
                            break;
                        default:
                            C3385a c3385a10 = this.f45392b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c3385a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th10) {
                                arrayList16 = AbstractC1046a.V(th10);
                            }
                            j10.k(arrayList16);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setString", c3386b, b7, 3);
        if (c3385a != null) {
            final int i12 = 2;
            x12.q(new Sh.b(c3385a) { // from class: gi.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3385a f45392b;

                {
                    this.f45392b = c3385a;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i12) {
                        case 0:
                            C3385a c3385a2 = this.f45392b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c3385a2.f45387a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th2) {
                                arrayList = AbstractC1046a.V(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3385a c3385a3 = this.f45392b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c3385a3.f45387a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th3) {
                                arrayList2 = AbstractC1046a.V(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3385a c3385a4 = this.f45392b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c3385a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1046a.V(th4);
                            }
                            j10.k(arrayList4);
                            break;
                        case 3:
                            C3385a c3385a5 = this.f45392b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c3385a5.f45387a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th5) {
                                arrayList6 = AbstractC1046a.V(th5);
                            }
                            j10.k(arrayList6);
                            break;
                        case 4:
                            C3385a c3385a6 = this.f45392b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d7 = (Double) arrayList9.get(1);
                            try {
                                c3385a6.getClass();
                                String d8 = Double.toString(d7.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c3385a6.f45387a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d8).commit()));
                            } catch (Throwable th6) {
                                arrayList8 = AbstractC1046a.V(th6);
                            }
                            j10.k(arrayList8);
                            break;
                        case 5:
                            C3385a c3385a7 = this.f45392b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c3385a7.f45387a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th7) {
                                arrayList10 = AbstractC1046a.V(th7);
                            }
                            j10.k(arrayList10);
                            break;
                        case 6:
                            C3385a c3385a8 = this.f45392b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c3385a8.f45387a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c3385a8.f45388b.e(list)).commit()));
                            } catch (Throwable th8) {
                                arrayList12 = AbstractC1046a.V(th8);
                            }
                            j10.k(arrayList12);
                            break;
                        case 7:
                            C3385a c3385a9 = this.f45392b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c3385a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th9) {
                                arrayList14 = AbstractC1046a.V(th9);
                            }
                            j10.k(arrayList14);
                            break;
                        default:
                            C3385a c3385a10 = this.f45392b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c3385a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th10) {
                                arrayList16 = AbstractC1046a.V(th10);
                            }
                            j10.k(arrayList16);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setInt", c3386b, b7, 3);
        if (c3385a != null) {
            final int i13 = 3;
            x13.q(new Sh.b(c3385a) { // from class: gi.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3385a f45392b;

                {
                    this.f45392b = c3385a;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i13) {
                        case 0:
                            C3385a c3385a2 = this.f45392b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c3385a2.f45387a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th2) {
                                arrayList = AbstractC1046a.V(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3385a c3385a3 = this.f45392b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c3385a3.f45387a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th3) {
                                arrayList2 = AbstractC1046a.V(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3385a c3385a4 = this.f45392b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c3385a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1046a.V(th4);
                            }
                            j10.k(arrayList4);
                            break;
                        case 3:
                            C3385a c3385a5 = this.f45392b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c3385a5.f45387a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th5) {
                                arrayList6 = AbstractC1046a.V(th5);
                            }
                            j10.k(arrayList6);
                            break;
                        case 4:
                            C3385a c3385a6 = this.f45392b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d7 = (Double) arrayList9.get(1);
                            try {
                                c3385a6.getClass();
                                String d8 = Double.toString(d7.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c3385a6.f45387a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d8).commit()));
                            } catch (Throwable th6) {
                                arrayList8 = AbstractC1046a.V(th6);
                            }
                            j10.k(arrayList8);
                            break;
                        case 5:
                            C3385a c3385a7 = this.f45392b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c3385a7.f45387a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th7) {
                                arrayList10 = AbstractC1046a.V(th7);
                            }
                            j10.k(arrayList10);
                            break;
                        case 6:
                            C3385a c3385a8 = this.f45392b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c3385a8.f45387a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c3385a8.f45388b.e(list)).commit()));
                            } catch (Throwable th8) {
                                arrayList12 = AbstractC1046a.V(th8);
                            }
                            j10.k(arrayList12);
                            break;
                        case 7:
                            C3385a c3385a9 = this.f45392b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c3385a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th9) {
                                arrayList14 = AbstractC1046a.V(th9);
                            }
                            j10.k(arrayList14);
                            break;
                        default:
                            C3385a c3385a10 = this.f45392b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c3385a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th10) {
                                arrayList16 = AbstractC1046a.V(th10);
                            }
                            j10.k(arrayList16);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDouble", c3386b, b7, 3);
        if (c3385a != null) {
            final int i14 = 4;
            x14.q(new Sh.b(c3385a) { // from class: gi.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3385a f45392b;

                {
                    this.f45392b = c3385a;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i14) {
                        case 0:
                            C3385a c3385a2 = this.f45392b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c3385a2.f45387a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th2) {
                                arrayList = AbstractC1046a.V(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3385a c3385a3 = this.f45392b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c3385a3.f45387a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th3) {
                                arrayList2 = AbstractC1046a.V(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3385a c3385a4 = this.f45392b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c3385a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1046a.V(th4);
                            }
                            j10.k(arrayList4);
                            break;
                        case 3:
                            C3385a c3385a5 = this.f45392b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c3385a5.f45387a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th5) {
                                arrayList6 = AbstractC1046a.V(th5);
                            }
                            j10.k(arrayList6);
                            break;
                        case 4:
                            C3385a c3385a6 = this.f45392b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d7 = (Double) arrayList9.get(1);
                            try {
                                c3385a6.getClass();
                                String d8 = Double.toString(d7.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c3385a6.f45387a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d8).commit()));
                            } catch (Throwable th6) {
                                arrayList8 = AbstractC1046a.V(th6);
                            }
                            j10.k(arrayList8);
                            break;
                        case 5:
                            C3385a c3385a7 = this.f45392b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c3385a7.f45387a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th7) {
                                arrayList10 = AbstractC1046a.V(th7);
                            }
                            j10.k(arrayList10);
                            break;
                        case 6:
                            C3385a c3385a8 = this.f45392b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c3385a8.f45387a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c3385a8.f45388b.e(list)).commit()));
                            } catch (Throwable th8) {
                                arrayList12 = AbstractC1046a.V(th8);
                            }
                            j10.k(arrayList12);
                            break;
                        case 7:
                            C3385a c3385a9 = this.f45392b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c3385a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th9) {
                                arrayList14 = AbstractC1046a.V(th9);
                            }
                            j10.k(arrayList14);
                            break;
                        default:
                            C3385a c3385a10 = this.f45392b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c3385a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th10) {
                                arrayList16 = AbstractC1046a.V(th10);
                            }
                            j10.k(arrayList16);
                            break;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setEncodedStringList", c3386b, b7, 3);
        if (c3385a != null) {
            final int i15 = 5;
            x15.q(new Sh.b(c3385a) { // from class: gi.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3385a f45392b;

                {
                    this.f45392b = c3385a;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i15) {
                        case 0:
                            C3385a c3385a2 = this.f45392b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c3385a2.f45387a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th2) {
                                arrayList = AbstractC1046a.V(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3385a c3385a3 = this.f45392b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c3385a3.f45387a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th3) {
                                arrayList2 = AbstractC1046a.V(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3385a c3385a4 = this.f45392b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c3385a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1046a.V(th4);
                            }
                            j10.k(arrayList4);
                            break;
                        case 3:
                            C3385a c3385a5 = this.f45392b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c3385a5.f45387a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th5) {
                                arrayList6 = AbstractC1046a.V(th5);
                            }
                            j10.k(arrayList6);
                            break;
                        case 4:
                            C3385a c3385a6 = this.f45392b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d7 = (Double) arrayList9.get(1);
                            try {
                                c3385a6.getClass();
                                String d8 = Double.toString(d7.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c3385a6.f45387a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d8).commit()));
                            } catch (Throwable th6) {
                                arrayList8 = AbstractC1046a.V(th6);
                            }
                            j10.k(arrayList8);
                            break;
                        case 5:
                            C3385a c3385a7 = this.f45392b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c3385a7.f45387a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th7) {
                                arrayList10 = AbstractC1046a.V(th7);
                            }
                            j10.k(arrayList10);
                            break;
                        case 6:
                            C3385a c3385a8 = this.f45392b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c3385a8.f45387a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c3385a8.f45388b.e(list)).commit()));
                            } catch (Throwable th8) {
                                arrayList12 = AbstractC1046a.V(th8);
                            }
                            j10.k(arrayList12);
                            break;
                        case 7:
                            C3385a c3385a9 = this.f45392b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c3385a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th9) {
                                arrayList14 = AbstractC1046a.V(th9);
                            }
                            j10.k(arrayList14);
                            break;
                        default:
                            C3385a c3385a10 = this.f45392b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c3385a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th10) {
                                arrayList16 = AbstractC1046a.V(th10);
                            }
                            j10.k(arrayList16);
                            break;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        X x16 = new X(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDeprecatedStringList", c3386b, b7, 3);
        if (c3385a != null) {
            final int i16 = 6;
            x16.q(new Sh.b(c3385a) { // from class: gi.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3385a f45392b;

                {
                    this.f45392b = c3385a;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i16) {
                        case 0:
                            C3385a c3385a2 = this.f45392b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c3385a2.f45387a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th2) {
                                arrayList = AbstractC1046a.V(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3385a c3385a3 = this.f45392b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c3385a3.f45387a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th3) {
                                arrayList2 = AbstractC1046a.V(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3385a c3385a4 = this.f45392b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c3385a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1046a.V(th4);
                            }
                            j10.k(arrayList4);
                            break;
                        case 3:
                            C3385a c3385a5 = this.f45392b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c3385a5.f45387a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th5) {
                                arrayList6 = AbstractC1046a.V(th5);
                            }
                            j10.k(arrayList6);
                            break;
                        case 4:
                            C3385a c3385a6 = this.f45392b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d7 = (Double) arrayList9.get(1);
                            try {
                                c3385a6.getClass();
                                String d8 = Double.toString(d7.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c3385a6.f45387a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d8).commit()));
                            } catch (Throwable th6) {
                                arrayList8 = AbstractC1046a.V(th6);
                            }
                            j10.k(arrayList8);
                            break;
                        case 5:
                            C3385a c3385a7 = this.f45392b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c3385a7.f45387a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th7) {
                                arrayList10 = AbstractC1046a.V(th7);
                            }
                            j10.k(arrayList10);
                            break;
                        case 6:
                            C3385a c3385a8 = this.f45392b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c3385a8.f45387a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c3385a8.f45388b.e(list)).commit()));
                            } catch (Throwable th8) {
                                arrayList12 = AbstractC1046a.V(th8);
                            }
                            j10.k(arrayList12);
                            break;
                        case 7:
                            C3385a c3385a9 = this.f45392b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c3385a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th9) {
                                arrayList14 = AbstractC1046a.V(th9);
                            }
                            j10.k(arrayList14);
                            break;
                        default:
                            C3385a c3385a10 = this.f45392b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c3385a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th10) {
                                arrayList16 = AbstractC1046a.V(th10);
                            }
                            j10.k(arrayList16);
                            break;
                    }
                }
            });
        } else {
            x16.q(null);
        }
        X x17 = new X(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.clear", c3386b, b7, 3);
        if (c3385a != null) {
            final int i17 = 7;
            x17.q(new Sh.b(c3385a) { // from class: gi.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3385a f45392b;

                {
                    this.f45392b = c3385a;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i17) {
                        case 0:
                            C3385a c3385a2 = this.f45392b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c3385a2.f45387a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th2) {
                                arrayList = AbstractC1046a.V(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3385a c3385a3 = this.f45392b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c3385a3.f45387a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th3) {
                                arrayList2 = AbstractC1046a.V(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3385a c3385a4 = this.f45392b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c3385a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1046a.V(th4);
                            }
                            j10.k(arrayList4);
                            break;
                        case 3:
                            C3385a c3385a5 = this.f45392b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c3385a5.f45387a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th5) {
                                arrayList6 = AbstractC1046a.V(th5);
                            }
                            j10.k(arrayList6);
                            break;
                        case 4:
                            C3385a c3385a6 = this.f45392b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d7 = (Double) arrayList9.get(1);
                            try {
                                c3385a6.getClass();
                                String d8 = Double.toString(d7.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c3385a6.f45387a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d8).commit()));
                            } catch (Throwable th6) {
                                arrayList8 = AbstractC1046a.V(th6);
                            }
                            j10.k(arrayList8);
                            break;
                        case 5:
                            C3385a c3385a7 = this.f45392b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c3385a7.f45387a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th7) {
                                arrayList10 = AbstractC1046a.V(th7);
                            }
                            j10.k(arrayList10);
                            break;
                        case 6:
                            C3385a c3385a8 = this.f45392b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c3385a8.f45387a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c3385a8.f45388b.e(list)).commit()));
                            } catch (Throwable th8) {
                                arrayList12 = AbstractC1046a.V(th8);
                            }
                            j10.k(arrayList12);
                            break;
                        case 7:
                            C3385a c3385a9 = this.f45392b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c3385a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th9) {
                                arrayList14 = AbstractC1046a.V(th9);
                            }
                            j10.k(arrayList14);
                            break;
                        default:
                            C3385a c3385a10 = this.f45392b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c3385a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th10) {
                                arrayList16 = AbstractC1046a.V(th10);
                            }
                            j10.k(arrayList16);
                            break;
                    }
                }
            });
        } else {
            x17.q(null);
        }
        X x18 = new X(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.getAll", c3386b, b7, 3);
        if (c3385a == null) {
            x18.q(null);
        } else {
            final int i18 = 8;
            x18.q(new Sh.b(c3385a) { // from class: gi.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C3385a f45392b;

                {
                    this.f45392b = c3385a;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    switch (i18) {
                        case 0:
                            C3385a c3385a2 = this.f45392b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c3385a2.f45387a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th2) {
                                arrayList = AbstractC1046a.V(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            C3385a c3385a3 = this.f45392b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c3385a3.f45387a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th3) {
                                arrayList2 = AbstractC1046a.V(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            C3385a c3385a4 = this.f45392b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c3385a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th4) {
                                arrayList4 = AbstractC1046a.V(th4);
                            }
                            j10.k(arrayList4);
                            break;
                        case 3:
                            C3385a c3385a5 = this.f45392b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c3385a5.f45387a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th5) {
                                arrayList6 = AbstractC1046a.V(th5);
                            }
                            j10.k(arrayList6);
                            break;
                        case 4:
                            C3385a c3385a6 = this.f45392b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d7 = (Double) arrayList9.get(1);
                            try {
                                c3385a6.getClass();
                                String d8 = Double.toString(d7.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c3385a6.f45387a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d8).commit()));
                            } catch (Throwable th6) {
                                arrayList8 = AbstractC1046a.V(th6);
                            }
                            j10.k(arrayList8);
                            break;
                        case 5:
                            C3385a c3385a7 = this.f45392b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c3385a7.f45387a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th7) {
                                arrayList10 = AbstractC1046a.V(th7);
                            }
                            j10.k(arrayList10);
                            break;
                        case 6:
                            C3385a c3385a8 = this.f45392b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c3385a8.f45387a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c3385a8.f45388b.e(list)).commit()));
                            } catch (Throwable th8) {
                                arrayList12 = AbstractC1046a.V(th8);
                            }
                            j10.k(arrayList12);
                            break;
                        case 7:
                            C3385a c3385a9 = this.f45392b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c3385a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th9) {
                                arrayList14 = AbstractC1046a.V(th9);
                            }
                            j10.k(arrayList14);
                            break;
                        default:
                            C3385a c3385a10 = this.f45392b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c3385a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th10) {
                                arrayList16 = AbstractC1046a.V(th10);
                            }
                            j10.k(arrayList16);
                            break;
                    }
                }
            });
        }
    }

    public final Boolean a(String str, List list) {
        SharedPreferences.Editor edit = this.f45387a.edit();
        Map<String, ?> all = this.f45387a.getAll();
        ArrayList arrayList = new ArrayList();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (list == null || list.contains(str2))) {
                arrayList.add(str2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            edit.remove((String) it.next());
        }
        return Boolean.valueOf(edit.commit());
    }

    public final HashMap b(String str, List list) {
        Object obj;
        Set hashSet = list == null ? null : new HashSet(list);
        Map<String, ?> all = this.f45387a.getAll();
        HashMap hashMap = new HashMap();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (hashSet == null || hashSet.contains(str2))) {
                Object obj2 = all.get(str2);
                Objects.requireNonNull(obj2);
                boolean z5 = obj2 instanceof String;
                C5200d c5200d = this.f45388b;
                if (z5) {
                    String str3 = (String) obj2;
                    if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
                        if (!str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
                            String substring = str3.substring(40);
                            c5200d.getClass();
                            try {
                                obj2 = (List) new C3383F(0, new ByteArrayInputStream(Base64.decode(substring, 0))).readObject();
                            } catch (IOException | ClassNotFoundException e10) {
                                throw new RuntimeException(e10);
                            }
                        }
                    } else if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy")) {
                        obj = new BigInteger(str3.substring(44), 36);
                        obj2 = obj;
                    } else if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                        obj2 = Double.valueOf(str3.substring(40));
                    }
                    hashMap.put(str2, obj2);
                } else {
                    if (obj2 instanceof Set) {
                        ArrayList arrayList = new ArrayList((Set) obj2);
                        this.f45387a.edit().remove(str2).putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c5200d.e(arrayList)).apply();
                        obj = arrayList;
                        obj2 = obj;
                    }
                    hashMap.put(str2, obj2);
                }
            }
        }
        return hashMap;
    }

    public final Boolean c(String str, String str2) {
        if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
            throw new RuntimeException("StorageError: This string cannot be stored as it clashes with special identifier prefixes");
        }
        return Boolean.valueOf(this.f45387a.edit().putString(str, str2).commit());
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        this.f45387a = flutterPlugin$FlutterPluginBinding.f47276a.getSharedPreferences("FlutterSharedPreferences", 0);
        try {
            d(fVar, this);
        } catch (Exception e10) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e10);
        }
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        d(flutterPlugin$FlutterPluginBinding.f47278c, null);
    }
}
