package Eh;

import Cm.l;
import Em.X;
import Rh.J;
import Sh.f;
import android.app.Activity;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.google.android.gms.tasks.Task;
import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import tc.InterfaceC4880p;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4286a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4287b;

    /* renamed from: c, reason: collision with root package name */
    public Object f4288c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4289d;

    public c(int i10) {
        this.f4286a = i10;
        switch (i10) {
            case 4:
                this.f4288c = new Object();
                break;
        }
    }

    public static String a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    public static void d(f fVar, final c cVar) {
        a aVar = a.f4283a;
        Object obj = null;
        X x10 = new X(fVar, "dev.flutter.pigeon.flutter_vibrate.VibrateApi.canVibrate", aVar, obj, 3);
        if (cVar != null) {
            final int i10 = 0;
            x10.q(new Sh.b(cVar) { // from class: Eh.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f4285b;

                {
                    this.f4285b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i10) {
                        case 0:
                            c cVar2 = this.f4285b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(cVar2.f4287b));
                            } catch (Throwable th2) {
                                arrayList = l.N(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            c cVar3 = this.f4285b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                cVar3.e((Long) ((ArrayList) obj2).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th3) {
                                arrayList2 = l.N(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            c cVar4 = this.f4285b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                cVar4.b(1);
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = l.N(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            c cVar5 = this.f4285b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                cVar5.b(3);
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = l.N(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            c cVar6 = this.f4285b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar6.b(16);
                                } else {
                                    cVar6.e(50L);
                                }
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = l.N(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            c cVar7 = this.f4285b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar7.b(17);
                                } else {
                                    cVar7.e(250L);
                                }
                                arrayList6.add(0, null);
                            } catch (Throwable th7) {
                                arrayList6 = l.N(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            c cVar8 = this.f4285b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar8.b(17);
                                } else {
                                    cVar8.e(500L);
                                }
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = l.N(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            c cVar9 = this.f4285b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                cVar9.b(0);
                                arrayList8.add(0, null);
                            } catch (Throwable th9) {
                                arrayList8 = l.N(th9);
                            }
                            j10.k(arrayList8);
                            break;
                        case 8:
                            c cVar10 = this.f4285b;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                cVar10.b(1);
                                arrayList9.add(0, null);
                            } catch (Throwable th10) {
                                arrayList9 = l.N(th10);
                            }
                            j10.k(arrayList9);
                            break;
                        default:
                            c cVar11 = this.f4285b;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                cVar11.b(4);
                                arrayList10.add(0, null);
                            } catch (Throwable th11) {
                                arrayList10 = l.N(th11);
                            }
                            j10.k(arrayList10);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(fVar, "dev.flutter.pigeon.flutter_vibrate.VibrateApi.vibrate", aVar, obj, 3);
        if (cVar != null) {
            final int i11 = 1;
            x11.q(new Sh.b(cVar) { // from class: Eh.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f4285b;

                {
                    this.f4285b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i11) {
                        case 0:
                            c cVar2 = this.f4285b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(cVar2.f4287b));
                            } catch (Throwable th2) {
                                arrayList = l.N(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            c cVar3 = this.f4285b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                cVar3.e((Long) ((ArrayList) obj2).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th3) {
                                arrayList2 = l.N(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            c cVar4 = this.f4285b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                cVar4.b(1);
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = l.N(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            c cVar5 = this.f4285b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                cVar5.b(3);
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = l.N(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            c cVar6 = this.f4285b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar6.b(16);
                                } else {
                                    cVar6.e(50L);
                                }
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = l.N(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            c cVar7 = this.f4285b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar7.b(17);
                                } else {
                                    cVar7.e(250L);
                                }
                                arrayList6.add(0, null);
                            } catch (Throwable th7) {
                                arrayList6 = l.N(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            c cVar8 = this.f4285b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar8.b(17);
                                } else {
                                    cVar8.e(500L);
                                }
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = l.N(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            c cVar9 = this.f4285b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                cVar9.b(0);
                                arrayList8.add(0, null);
                            } catch (Throwable th9) {
                                arrayList8 = l.N(th9);
                            }
                            j10.k(arrayList8);
                            break;
                        case 8:
                            c cVar10 = this.f4285b;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                cVar10.b(1);
                                arrayList9.add(0, null);
                            } catch (Throwable th10) {
                                arrayList9 = l.N(th10);
                            }
                            j10.k(arrayList9);
                            break;
                        default:
                            c cVar11 = this.f4285b;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                cVar11.b(4);
                                arrayList10.add(0, null);
                            } catch (Throwable th11) {
                                arrayList10 = l.N(th11);
                            }
                            j10.k(arrayList10);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(fVar, "dev.flutter.pigeon.flutter_vibrate.VibrateApi.impact", aVar, obj, 3);
        if (cVar != null) {
            final int i12 = 2;
            x12.q(new Sh.b(cVar) { // from class: Eh.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f4285b;

                {
                    this.f4285b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i12) {
                        case 0:
                            c cVar2 = this.f4285b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(cVar2.f4287b));
                            } catch (Throwable th2) {
                                arrayList = l.N(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            c cVar3 = this.f4285b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                cVar3.e((Long) ((ArrayList) obj2).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th3) {
                                arrayList2 = l.N(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            c cVar4 = this.f4285b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                cVar4.b(1);
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = l.N(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            c cVar5 = this.f4285b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                cVar5.b(3);
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = l.N(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            c cVar6 = this.f4285b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar6.b(16);
                                } else {
                                    cVar6.e(50L);
                                }
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = l.N(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            c cVar7 = this.f4285b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar7.b(17);
                                } else {
                                    cVar7.e(250L);
                                }
                                arrayList6.add(0, null);
                            } catch (Throwable th7) {
                                arrayList6 = l.N(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            c cVar8 = this.f4285b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar8.b(17);
                                } else {
                                    cVar8.e(500L);
                                }
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = l.N(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            c cVar9 = this.f4285b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                cVar9.b(0);
                                arrayList8.add(0, null);
                            } catch (Throwable th9) {
                                arrayList8 = l.N(th9);
                            }
                            j10.k(arrayList8);
                            break;
                        case 8:
                            c cVar10 = this.f4285b;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                cVar10.b(1);
                                arrayList9.add(0, null);
                            } catch (Throwable th10) {
                                arrayList9 = l.N(th10);
                            }
                            j10.k(arrayList9);
                            break;
                        default:
                            c cVar11 = this.f4285b;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                cVar11.b(4);
                                arrayList10.add(0, null);
                            } catch (Throwable th11) {
                                arrayList10 = l.N(th11);
                            }
                            j10.k(arrayList10);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(fVar, "dev.flutter.pigeon.flutter_vibrate.VibrateApi.selection", aVar, obj, 3);
        if (cVar != null) {
            final int i13 = 3;
            x13.q(new Sh.b(cVar) { // from class: Eh.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f4285b;

                {
                    this.f4285b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i13) {
                        case 0:
                            c cVar2 = this.f4285b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(cVar2.f4287b));
                            } catch (Throwable th2) {
                                arrayList = l.N(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            c cVar3 = this.f4285b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                cVar3.e((Long) ((ArrayList) obj2).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th3) {
                                arrayList2 = l.N(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            c cVar4 = this.f4285b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                cVar4.b(1);
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = l.N(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            c cVar5 = this.f4285b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                cVar5.b(3);
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = l.N(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            c cVar6 = this.f4285b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar6.b(16);
                                } else {
                                    cVar6.e(50L);
                                }
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = l.N(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            c cVar7 = this.f4285b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar7.b(17);
                                } else {
                                    cVar7.e(250L);
                                }
                                arrayList6.add(0, null);
                            } catch (Throwable th7) {
                                arrayList6 = l.N(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            c cVar8 = this.f4285b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar8.b(17);
                                } else {
                                    cVar8.e(500L);
                                }
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = l.N(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            c cVar9 = this.f4285b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                cVar9.b(0);
                                arrayList8.add(0, null);
                            } catch (Throwable th9) {
                                arrayList8 = l.N(th9);
                            }
                            j10.k(arrayList8);
                            break;
                        case 8:
                            c cVar10 = this.f4285b;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                cVar10.b(1);
                                arrayList9.add(0, null);
                            } catch (Throwable th10) {
                                arrayList9 = l.N(th10);
                            }
                            j10.k(arrayList9);
                            break;
                        default:
                            c cVar11 = this.f4285b;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                cVar11.b(4);
                                arrayList10.add(0, null);
                            } catch (Throwable th11) {
                                arrayList10 = l.N(th11);
                            }
                            j10.k(arrayList10);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(fVar, "dev.flutter.pigeon.flutter_vibrate.VibrateApi.success", aVar, obj, 3);
        if (cVar != null) {
            final int i14 = 4;
            x14.q(new Sh.b(cVar) { // from class: Eh.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f4285b;

                {
                    this.f4285b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i14) {
                        case 0:
                            c cVar2 = this.f4285b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(cVar2.f4287b));
                            } catch (Throwable th2) {
                                arrayList = l.N(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            c cVar3 = this.f4285b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                cVar3.e((Long) ((ArrayList) obj2).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th3) {
                                arrayList2 = l.N(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            c cVar4 = this.f4285b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                cVar4.b(1);
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = l.N(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            c cVar5 = this.f4285b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                cVar5.b(3);
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = l.N(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            c cVar6 = this.f4285b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar6.b(16);
                                } else {
                                    cVar6.e(50L);
                                }
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = l.N(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            c cVar7 = this.f4285b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar7.b(17);
                                } else {
                                    cVar7.e(250L);
                                }
                                arrayList6.add(0, null);
                            } catch (Throwable th7) {
                                arrayList6 = l.N(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            c cVar8 = this.f4285b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar8.b(17);
                                } else {
                                    cVar8.e(500L);
                                }
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = l.N(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            c cVar9 = this.f4285b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                cVar9.b(0);
                                arrayList8.add(0, null);
                            } catch (Throwable th9) {
                                arrayList8 = l.N(th9);
                            }
                            j10.k(arrayList8);
                            break;
                        case 8:
                            c cVar10 = this.f4285b;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                cVar10.b(1);
                                arrayList9.add(0, null);
                            } catch (Throwable th10) {
                                arrayList9 = l.N(th10);
                            }
                            j10.k(arrayList9);
                            break;
                        default:
                            c cVar11 = this.f4285b;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                cVar11.b(4);
                                arrayList10.add(0, null);
                            } catch (Throwable th11) {
                                arrayList10 = l.N(th11);
                            }
                            j10.k(arrayList10);
                            break;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(fVar, "dev.flutter.pigeon.flutter_vibrate.VibrateApi.warning", aVar, obj, 3);
        if (cVar != null) {
            final int i15 = 5;
            x15.q(new Sh.b(cVar) { // from class: Eh.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f4285b;

                {
                    this.f4285b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i15) {
                        case 0:
                            c cVar2 = this.f4285b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(cVar2.f4287b));
                            } catch (Throwable th2) {
                                arrayList = l.N(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            c cVar3 = this.f4285b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                cVar3.e((Long) ((ArrayList) obj2).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th3) {
                                arrayList2 = l.N(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            c cVar4 = this.f4285b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                cVar4.b(1);
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = l.N(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            c cVar5 = this.f4285b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                cVar5.b(3);
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = l.N(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            c cVar6 = this.f4285b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar6.b(16);
                                } else {
                                    cVar6.e(50L);
                                }
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = l.N(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            c cVar7 = this.f4285b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar7.b(17);
                                } else {
                                    cVar7.e(250L);
                                }
                                arrayList6.add(0, null);
                            } catch (Throwable th7) {
                                arrayList6 = l.N(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            c cVar8 = this.f4285b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar8.b(17);
                                } else {
                                    cVar8.e(500L);
                                }
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = l.N(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            c cVar9 = this.f4285b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                cVar9.b(0);
                                arrayList8.add(0, null);
                            } catch (Throwable th9) {
                                arrayList8 = l.N(th9);
                            }
                            j10.k(arrayList8);
                            break;
                        case 8:
                            c cVar10 = this.f4285b;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                cVar10.b(1);
                                arrayList9.add(0, null);
                            } catch (Throwable th10) {
                                arrayList9 = l.N(th10);
                            }
                            j10.k(arrayList9);
                            break;
                        default:
                            c cVar11 = this.f4285b;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                cVar11.b(4);
                                arrayList10.add(0, null);
                            } catch (Throwable th11) {
                                arrayList10 = l.N(th11);
                            }
                            j10.k(arrayList10);
                            break;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        X x16 = new X(fVar, "dev.flutter.pigeon.flutter_vibrate.VibrateApi.error", aVar, obj, 3);
        if (cVar != null) {
            final int i16 = 6;
            x16.q(new Sh.b(cVar) { // from class: Eh.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f4285b;

                {
                    this.f4285b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i16) {
                        case 0:
                            c cVar2 = this.f4285b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(cVar2.f4287b));
                            } catch (Throwable th2) {
                                arrayList = l.N(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            c cVar3 = this.f4285b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                cVar3.e((Long) ((ArrayList) obj2).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th3) {
                                arrayList2 = l.N(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            c cVar4 = this.f4285b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                cVar4.b(1);
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = l.N(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            c cVar5 = this.f4285b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                cVar5.b(3);
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = l.N(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            c cVar6 = this.f4285b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar6.b(16);
                                } else {
                                    cVar6.e(50L);
                                }
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = l.N(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            c cVar7 = this.f4285b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar7.b(17);
                                } else {
                                    cVar7.e(250L);
                                }
                                arrayList6.add(0, null);
                            } catch (Throwable th7) {
                                arrayList6 = l.N(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            c cVar8 = this.f4285b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar8.b(17);
                                } else {
                                    cVar8.e(500L);
                                }
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = l.N(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            c cVar9 = this.f4285b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                cVar9.b(0);
                                arrayList8.add(0, null);
                            } catch (Throwable th9) {
                                arrayList8 = l.N(th9);
                            }
                            j10.k(arrayList8);
                            break;
                        case 8:
                            c cVar10 = this.f4285b;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                cVar10.b(1);
                                arrayList9.add(0, null);
                            } catch (Throwable th10) {
                                arrayList9 = l.N(th10);
                            }
                            j10.k(arrayList9);
                            break;
                        default:
                            c cVar11 = this.f4285b;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                cVar11.b(4);
                                arrayList10.add(0, null);
                            } catch (Throwable th11) {
                                arrayList10 = l.N(th11);
                            }
                            j10.k(arrayList10);
                            break;
                    }
                }
            });
        } else {
            x16.q(null);
        }
        X x17 = new X(fVar, "dev.flutter.pigeon.flutter_vibrate.VibrateApi.heavy", aVar, obj, 3);
        if (cVar != null) {
            final int i17 = 7;
            x17.q(new Sh.b(cVar) { // from class: Eh.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f4285b;

                {
                    this.f4285b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i17) {
                        case 0:
                            c cVar2 = this.f4285b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(cVar2.f4287b));
                            } catch (Throwable th2) {
                                arrayList = l.N(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            c cVar3 = this.f4285b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                cVar3.e((Long) ((ArrayList) obj2).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th3) {
                                arrayList2 = l.N(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            c cVar4 = this.f4285b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                cVar4.b(1);
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = l.N(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            c cVar5 = this.f4285b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                cVar5.b(3);
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = l.N(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            c cVar6 = this.f4285b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar6.b(16);
                                } else {
                                    cVar6.e(50L);
                                }
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = l.N(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            c cVar7 = this.f4285b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar7.b(17);
                                } else {
                                    cVar7.e(250L);
                                }
                                arrayList6.add(0, null);
                            } catch (Throwable th7) {
                                arrayList6 = l.N(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            c cVar8 = this.f4285b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar8.b(17);
                                } else {
                                    cVar8.e(500L);
                                }
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = l.N(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            c cVar9 = this.f4285b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                cVar9.b(0);
                                arrayList8.add(0, null);
                            } catch (Throwable th9) {
                                arrayList8 = l.N(th9);
                            }
                            j10.k(arrayList8);
                            break;
                        case 8:
                            c cVar10 = this.f4285b;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                cVar10.b(1);
                                arrayList9.add(0, null);
                            } catch (Throwable th10) {
                                arrayList9 = l.N(th10);
                            }
                            j10.k(arrayList9);
                            break;
                        default:
                            c cVar11 = this.f4285b;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                cVar11.b(4);
                                arrayList10.add(0, null);
                            } catch (Throwable th11) {
                                arrayList10 = l.N(th11);
                            }
                            j10.k(arrayList10);
                            break;
                    }
                }
            });
        } else {
            x17.q(null);
        }
        X x18 = new X(fVar, "dev.flutter.pigeon.flutter_vibrate.VibrateApi.medium", aVar, obj, 3);
        if (cVar != null) {
            final int i18 = 8;
            x18.q(new Sh.b(cVar) { // from class: Eh.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f4285b;

                {
                    this.f4285b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i18) {
                        case 0:
                            c cVar2 = this.f4285b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(cVar2.f4287b));
                            } catch (Throwable th2) {
                                arrayList = l.N(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            c cVar3 = this.f4285b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                cVar3.e((Long) ((ArrayList) obj2).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th3) {
                                arrayList2 = l.N(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            c cVar4 = this.f4285b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                cVar4.b(1);
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = l.N(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            c cVar5 = this.f4285b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                cVar5.b(3);
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = l.N(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            c cVar6 = this.f4285b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar6.b(16);
                                } else {
                                    cVar6.e(50L);
                                }
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = l.N(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            c cVar7 = this.f4285b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar7.b(17);
                                } else {
                                    cVar7.e(250L);
                                }
                                arrayList6.add(0, null);
                            } catch (Throwable th7) {
                                arrayList6 = l.N(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            c cVar8 = this.f4285b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar8.b(17);
                                } else {
                                    cVar8.e(500L);
                                }
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = l.N(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            c cVar9 = this.f4285b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                cVar9.b(0);
                                arrayList8.add(0, null);
                            } catch (Throwable th9) {
                                arrayList8 = l.N(th9);
                            }
                            j10.k(arrayList8);
                            break;
                        case 8:
                            c cVar10 = this.f4285b;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                cVar10.b(1);
                                arrayList9.add(0, null);
                            } catch (Throwable th10) {
                                arrayList9 = l.N(th10);
                            }
                            j10.k(arrayList9);
                            break;
                        default:
                            c cVar11 = this.f4285b;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                cVar11.b(4);
                                arrayList10.add(0, null);
                            } catch (Throwable th11) {
                                arrayList10 = l.N(th11);
                            }
                            j10.k(arrayList10);
                            break;
                    }
                }
            });
        } else {
            x18.q(null);
        }
        X x19 = new X(fVar, "dev.flutter.pigeon.flutter_vibrate.VibrateApi.light", aVar, obj, 3);
        if (cVar == null) {
            x19.q(null);
        } else {
            final int i19 = 9;
            x19.q(new Sh.b(cVar) { // from class: Eh.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f4285b;

                {
                    this.f4285b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i19) {
                        case 0:
                            c cVar2 = this.f4285b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(cVar2.f4287b));
                            } catch (Throwable th2) {
                                arrayList = l.N(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            c cVar3 = this.f4285b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                cVar3.e((Long) ((ArrayList) obj2).get(0));
                                arrayList2.add(0, null);
                            } catch (Throwable th3) {
                                arrayList2 = l.N(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            c cVar4 = this.f4285b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                cVar4.b(1);
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = l.N(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            c cVar5 = this.f4285b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                cVar5.b(3);
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = l.N(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            c cVar6 = this.f4285b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar6.b(16);
                                } else {
                                    cVar6.e(50L);
                                }
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = l.N(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            c cVar7 = this.f4285b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar7.b(17);
                                } else {
                                    cVar7.e(250L);
                                }
                                arrayList6.add(0, null);
                            } catch (Throwable th7) {
                                arrayList6 = l.N(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            c cVar8 = this.f4285b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                if (Build.VERSION.SDK_INT >= 30) {
                                    cVar8.b(17);
                                } else {
                                    cVar8.e(500L);
                                }
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = l.N(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            c cVar9 = this.f4285b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                cVar9.b(0);
                                arrayList8.add(0, null);
                            } catch (Throwable th9) {
                                arrayList8 = l.N(th9);
                            }
                            j10.k(arrayList8);
                            break;
                        case 8:
                            c cVar10 = this.f4285b;
                            ArrayList arrayList9 = new ArrayList();
                            try {
                                cVar10.b(1);
                                arrayList9.add(0, null);
                            } catch (Throwable th10) {
                                arrayList9 = l.N(th10);
                            }
                            j10.k(arrayList9);
                            break;
                        default:
                            c cVar11 = this.f4285b;
                            ArrayList arrayList10 = new ArrayList();
                            try {
                                cVar11.b(4);
                                arrayList10.add(0, null);
                            } catch (Throwable th11) {
                                arrayList10 = l.N(th11);
                            }
                            j10.k(arrayList10);
                            break;
                    }
                }
            });
        }
    }

    public void b(int i10) {
        Activity activity = (Activity) this.f4289d;
        if (activity != null) {
            activity.getWindow().getDecorView().performHapticFeedback(i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.gson.internal.n c(com.google.gson.reflect.TypeToken r10) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Eh.c.c(com.google.gson.reflect.TypeToken):com.google.gson.internal.n");
    }

    public void e(Long l10) {
        if (this.f4287b) {
            ((Vibrator) this.f4288c).vibrate(VibrationEffect.createOneShot(l10.longValue(), -1));
        }
    }

    public void f(InterfaceC4880p interfaceC4880p) {
        synchronized (this.f4288c) {
            try {
                if (((ArrayDeque) this.f4289d) == null) {
                    this.f4289d = new ArrayDeque();
                }
                ((ArrayDeque) this.f4289d).add(interfaceC4880p);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void g(Task task) {
        InterfaceC4880p interfaceC4880p;
        Object obj = this.f4288c;
        synchronized (obj) {
            if (((ArrayDeque) this.f4289d) != null && !this.f4287b) {
                this.f4287b = true;
                while (true) {
                    synchronized (obj) {
                        try {
                            interfaceC4880p = (InterfaceC4880p) ((ArrayDeque) this.f4289d).poll();
                            if (interfaceC4880p == null) {
                                this.f4287b = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    interfaceC4880p.a(task);
                }
            }
        }
    }

    public String toString() {
        switch (this.f4286a) {
            case 2:
                return ((Map) this.f4288c).toString();
            default:
                return super.toString();
        }
    }

    public c(String str, String str2, boolean z5) {
        this.f4286a = 1;
        this.f4289d = str;
        this.f4288c = str2;
        this.f4287b = z5;
    }

    public c(Vibrator vibrator) {
        this.f4286a = 0;
        this.f4288c = vibrator;
        this.f4287b = vibrator.hasVibrator();
    }

    public c(Map map, boolean z5, List list) {
        this.f4286a = 2;
        this.f4288c = map;
        this.f4287b = z5;
        this.f4289d = list;
    }
}
