package androidx.room;

import He.C0436q;
import O4.AbstractC0642i;
import O4.C0637d;
import O4.C0641h;
import O4.EnumC0634a;
import Rd.A0;
import Rj.InterfaceC0848d;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.view.View;
import android.webkit.ClientCertRequest;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.facebook.FacebookRequestError;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2609d;
import com.google.crypto.tink.shaded.protobuf.e0;
import com.google.crypto.tink.shaded.protobuf.i0;
import com.google.crypto.tink.shaded.protobuf.t0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.talabat.R;
import dl.AbstractC3024A;
import dl.C3070w;
import dl.K0;
import e2.C3170a;
import e2.C3171b;
import f2.C3252b;
import f2.C3255e;
import fl.EnumC3320a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import ld.C4153b;
import mi.C4291i;
import mi.G0;
import nc.J0;
import oe.C4510a;
import sl.InterfaceC4815a;
import tc.AbstractC4875k;
import tc.C4876l;
import tc.C4881q;
import vl.InterfaceC5072a;
import wl.C5165n0;

/* loaded from: classes.dex */
public abstract /* synthetic */ class I implements Decoder, InterfaceC5072a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22378a;

    public /* synthetic */ I(int i10) {
        this.f22378a = i10;
    }

    public static int A0(byte[] bArr, int i10, C2609d c2609d) {
        int O02 = O0(bArr, i10, c2609d);
        int i11 = c2609d.f32924a;
        if (i11 < 0) {
            throw com.google.crypto.tink.shaded.protobuf.F.d();
        }
        if (i11 > bArr.length - O02) {
            throw com.google.crypto.tink.shaded.protobuf.F.f();
        }
        if (i11 == 0) {
            c2609d.f32926c = AbstractC2615j.f32940b;
            return O02;
        }
        c2609d.f32926c = AbstractC2615j.r(O02, i11, bArr);
        return O02 + i11;
    }

    public static Float A1(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        if (F12 == 0) {
            return null;
        }
        Z1(parcel, F12, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static IBinder B1(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + F12);
        return readStrongBinder;
    }

    public static int C0(int i10, byte[] bArr) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static int C1(Parcel parcel, int i10) {
        Y1(parcel, i10, 4);
        return parcel.readInt();
    }

    public static long D0(int i10, byte[] bArr) {
        return ((bArr[i10 + 7] & 255) << 56) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    public static long D1(Parcel parcel, int i10) {
        Y1(parcel, i10, 8);
        return parcel.readLong();
    }

    public static int E0(e0 e0Var, byte[] bArr, int i10, int i11, int i12, C2609d c2609d) {
        com.google.crypto.tink.shaded.protobuf.U u = (com.google.crypto.tink.shaded.protobuf.U) e0Var;
        Object c2 = u.c();
        int E10 = u.E(c2, bArr, i10, i11, i12, c2609d);
        u.a(c2);
        c2609d.f32926c = c2;
        return E10;
    }

    public static Long E1(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        if (F12 == 0) {
            return null;
        }
        Z1(parcel, F12, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int F1(Parcel parcel, int i10) {
        return (i10 & (-65536)) != -65536 ? (char) (i10 >> 16) : parcel.readInt();
    }

    public static int G1(long j10) {
        if (j10 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return j10 < -2147483648L ? LinearLayoutManager.INVALID_OFFSET : (int) j10;
    }

    public static int H0(e0 e0Var, byte[] bArr, int i10, int i11, C2609d c2609d) {
        int i12 = i10 + 1;
        int i13 = bArr[i10];
        if (i13 < 0) {
            i12 = N0(i13, bArr, i12, c2609d);
            i13 = c2609d.f32924a;
        }
        int i14 = i12;
        if (i13 < 0 || i13 > i11 - i14) {
            throw com.google.crypto.tink.shaded.protobuf.F.f();
        }
        Object c2 = e0Var.c();
        int i15 = i14 + i13;
        e0Var.e(c2, bArr, i14, i15, c2609d);
        e0Var.a(c2);
        c2609d.f32926c = c2;
        return i15;
    }

    public static final byte[] H1(Set triggers) {
        Intrinsics.d(triggers, "triggers");
        if (triggers.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeInt(triggers.size());
                Iterator it = triggers.iterator();
                while (it.hasNext()) {
                    C0637d c0637d = (C0637d) it.next();
                    objectOutputStream.writeUTF(c0637d.a().toString());
                    objectOutputStream.writeBoolean(c0637d.b());
                }
                Unit unit = Unit.INSTANCE;
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.c(byteArray, "toByteArray(...)");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static int I0(e0 e0Var, int i10, byte[] bArr, int i11, int i12, com.google.crypto.tink.shaded.protobuf.D d7, C2609d c2609d) {
        int H02 = H0(e0Var, bArr, i11, i12, c2609d);
        d7.add(c2609d.f32926c);
        while (H02 < i12) {
            int O02 = O0(bArr, H02, c2609d);
            if (i10 != c2609d.f32924a) {
                break;
            }
            H02 = H0(e0Var, bArr, O02, i12, c2609d);
            d7.add(c2609d.f32926c);
        }
        return H02;
    }

    public static void I1(Sh.f binaryMessenger, final C4291i c4291i) {
        Sh.n gVar;
        Gl.C c2;
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        if (c4291i == null || (c2 = c4291i.f51939a) == null || (gVar = c2.e()) == null) {
            gVar = new defpackage.g(9);
        }
        Sh.n nVar = gVar;
        Object obj = null;
        Em.X x10 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.cancel", nVar, obj, 3);
        if (c4291i != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: mi.H
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    switch (i10) {
                        case 0:
                            AbstractC4266I abstractC4266I = c4291i;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj3;
                            try {
                                ((C4291i) abstractC4266I).getClass();
                                clientCertRequest.cancel();
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4266I abstractC4266I2 = c4291i;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj4;
                            try {
                                ((C4291i) abstractC4266I2).getClass();
                                clientCertRequest2.ignore();
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        default:
                            AbstractC4266I abstractC4266I3 = c4291i;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj5 = list.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj5;
                            Object obj6 = list.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj6;
                            Object obj7 = list.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj7;
                            try {
                                ((C4291i) abstractC4266I3).getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        Em.X x11 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.ignore", nVar, obj, 3);
        if (c4291i != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: mi.H
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    switch (i11) {
                        case 0:
                            AbstractC4266I abstractC4266I = c4291i;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj3;
                            try {
                                ((C4291i) abstractC4266I).getClass();
                                clientCertRequest.cancel();
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4266I abstractC4266I2 = c4291i;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj4;
                            try {
                                ((C4291i) abstractC4266I2).getClass();
                                clientCertRequest2.ignore();
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        default:
                            AbstractC4266I abstractC4266I3 = c4291i;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj5 = list.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj5;
                            Object obj6 = list.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj6;
                            Object obj7 = list.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj7;
                            try {
                                ((C4291i) abstractC4266I3).getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        Em.X x12 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.proceed", nVar, obj, 3);
        if (c4291i == null) {
            x12.q(null);
        } else {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: mi.H
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    switch (i12) {
                        case 0:
                            AbstractC4266I abstractC4266I = c4291i;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest = (ClientCertRequest) obj3;
                            try {
                                ((C4291i) abstractC4266I).getClass();
                                clientCertRequest.cancel();
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4266I abstractC4266I2 = c4291i;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest2 = (ClientCertRequest) obj4;
                            try {
                                ((C4291i) abstractC4266I2).getClass();
                                clientCertRequest2.ignore();
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        default:
                            AbstractC4266I abstractC4266I3 = c4291i;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj5 = list.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.ClientCertRequest");
                            ClientCertRequest clientCertRequest3 = (ClientCertRequest) obj5;
                            Object obj6 = list.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type java.security.PrivateKey");
                            PrivateKey privateKey = (PrivateKey) obj6;
                            Object obj7 = list.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<java.security.cert.X509Certificate>");
                            List list2 = (List) obj7;
                            try {
                                ((C4291i) abstractC4266I3).getClass();
                                clientCertRequest3.proceed(privateKey, (X509Certificate[]) list2.toArray(new X509Certificate[0]));
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                    }
                }
            });
        }
    }

    public static Object J(Task task) {
        Preconditions.checkNotMainThread();
        Preconditions.checkNotGoogleApiHandlerThread();
        Preconditions.checkNotNull(task, "Task must not be null");
        if (task.l()) {
            return X1(task);
        }
        J0 j02 = new J0(10);
        Executor executor = AbstractC4875k.f55149b;
        task.f(executor, j02);
        task.e(executor, j02);
        task.a(executor, j02);
        ((CountDownLatch) j02.f52359b).await();
        return X1(task);
    }

    public static int J0(byte[] bArr, int i10, C2609d c2609d) {
        int O02 = O0(bArr, i10, c2609d);
        int i11 = c2609d.f32924a;
        if (i11 < 0) {
            throw com.google.crypto.tink.shaded.protobuf.F.d();
        }
        if (i11 == 0) {
            c2609d.f32926c = "";
            return O02;
        }
        c2609d.f32926c = new String(bArr, O02, i11, com.google.crypto.tink.shaded.protobuf.E.f32870b);
        return O02 + i11;
    }

    public static void J1(Sh.f binaryMessenger, final G0 g02) {
        Sh.n gVar;
        Gl.C c2;
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        if (g02 == null || (c2 = g02.f52026a) == null || (gVar = c2.e()) == null) {
            gVar = new defpackage.g(9);
        }
        Sh.n nVar = gVar;
        Object obj = null;
        Em.X x10 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.scrollTo", nVar, obj, 3);
        if (g02 != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: mi.f0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    switch (i10) {
                        case 0:
                            AbstractC4288g0 abstractC4288g0 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                ((G0) abstractC4288g0).getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            return;
                        case 1:
                            AbstractC4288g0 abstractC4288g02 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                ((G0) abstractC4288g02).getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            return;
                        case 2:
                            AbstractC4288g0 abstractC4288g03 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                ((G0) abstractC4288g03).getClass();
                                J12 = kotlin.collections.o.h(new b1(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            return;
                        case 3:
                            AbstractC4288g0 abstractC4288g04 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                ((G0) abstractC4288g04).getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            return;
                        case 4:
                            AbstractC4288g0 abstractC4288g05 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                ((G0) abstractC4288g05).getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            return;
                        case 5:
                            AbstractC4288g0 abstractC4288g06 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC4261D enumC4261D = (EnumC4261D) obj15;
                            try {
                                G0 g03 = (G0) abstractC4288g06;
                                g03.getClass();
                                int ordinal = enumC4261D.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    Gl.C c4 = g03.f52026a;
                                    EnumC4261D enumC4261D2 = EnumC4261D.f51922c;
                                    c4.getClass();
                                    throw new IllegalArgumentException(enumC4261D2 + " doesn't represent a native value.");
                                }
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            return;
                        default:
                            AbstractC4288g0 abstractC4288g07 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj16 = list6.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj16;
                            Object obj17 = list6.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            try {
                                abstractC4288g07.a(view7, (List) obj17);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            return;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        Em.X x11 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.scrollBy", nVar, obj, 3);
        if (g02 != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: mi.f0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    switch (i11) {
                        case 0:
                            AbstractC4288g0 abstractC4288g0 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                ((G0) abstractC4288g0).getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            return;
                        case 1:
                            AbstractC4288g0 abstractC4288g02 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                ((G0) abstractC4288g02).getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            return;
                        case 2:
                            AbstractC4288g0 abstractC4288g03 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                ((G0) abstractC4288g03).getClass();
                                J12 = kotlin.collections.o.h(new b1(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            return;
                        case 3:
                            AbstractC4288g0 abstractC4288g04 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                ((G0) abstractC4288g04).getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            return;
                        case 4:
                            AbstractC4288g0 abstractC4288g05 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                ((G0) abstractC4288g05).getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            return;
                        case 5:
                            AbstractC4288g0 abstractC4288g06 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC4261D enumC4261D = (EnumC4261D) obj15;
                            try {
                                G0 g03 = (G0) abstractC4288g06;
                                g03.getClass();
                                int ordinal = enumC4261D.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    Gl.C c4 = g03.f52026a;
                                    EnumC4261D enumC4261D2 = EnumC4261D.f51922c;
                                    c4.getClass();
                                    throw new IllegalArgumentException(enumC4261D2 + " doesn't represent a native value.");
                                }
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            return;
                        default:
                            AbstractC4288g0 abstractC4288g07 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj16 = list6.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj16;
                            Object obj17 = list6.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            try {
                                abstractC4288g07.a(view7, (List) obj17);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            return;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        Em.X x12 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.getScrollPosition", nVar, obj, 3);
        if (g02 != null) {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: mi.f0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    switch (i12) {
                        case 0:
                            AbstractC4288g0 abstractC4288g0 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                ((G0) abstractC4288g0).getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            return;
                        case 1:
                            AbstractC4288g0 abstractC4288g02 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                ((G0) abstractC4288g02).getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            return;
                        case 2:
                            AbstractC4288g0 abstractC4288g03 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                ((G0) abstractC4288g03).getClass();
                                J12 = kotlin.collections.o.h(new b1(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            return;
                        case 3:
                            AbstractC4288g0 abstractC4288g04 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                ((G0) abstractC4288g04).getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            return;
                        case 4:
                            AbstractC4288g0 abstractC4288g05 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                ((G0) abstractC4288g05).getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            return;
                        case 5:
                            AbstractC4288g0 abstractC4288g06 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC4261D enumC4261D = (EnumC4261D) obj15;
                            try {
                                G0 g03 = (G0) abstractC4288g06;
                                g03.getClass();
                                int ordinal = enumC4261D.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    Gl.C c4 = g03.f52026a;
                                    EnumC4261D enumC4261D2 = EnumC4261D.f51922c;
                                    c4.getClass();
                                    throw new IllegalArgumentException(enumC4261D2 + " doesn't represent a native value.");
                                }
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            return;
                        default:
                            AbstractC4288g0 abstractC4288g07 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj16 = list6.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj16;
                            Object obj17 = list6.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            try {
                                abstractC4288g07.a(view7, (List) obj17);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            return;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        Em.X x13 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.setVerticalScrollBarEnabled", nVar, obj, 3);
        if (g02 != null) {
            final int i13 = 3;
            x13.q(new Sh.b() { // from class: mi.f0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    switch (i13) {
                        case 0:
                            AbstractC4288g0 abstractC4288g0 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                ((G0) abstractC4288g0).getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            return;
                        case 1:
                            AbstractC4288g0 abstractC4288g02 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                ((G0) abstractC4288g02).getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            return;
                        case 2:
                            AbstractC4288g0 abstractC4288g03 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                ((G0) abstractC4288g03).getClass();
                                J12 = kotlin.collections.o.h(new b1(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            return;
                        case 3:
                            AbstractC4288g0 abstractC4288g04 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                ((G0) abstractC4288g04).getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            return;
                        case 4:
                            AbstractC4288g0 abstractC4288g05 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                ((G0) abstractC4288g05).getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            return;
                        case 5:
                            AbstractC4288g0 abstractC4288g06 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC4261D enumC4261D = (EnumC4261D) obj15;
                            try {
                                G0 g03 = (G0) abstractC4288g06;
                                g03.getClass();
                                int ordinal = enumC4261D.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    Gl.C c4 = g03.f52026a;
                                    EnumC4261D enumC4261D2 = EnumC4261D.f51922c;
                                    c4.getClass();
                                    throw new IllegalArgumentException(enumC4261D2 + " doesn't represent a native value.");
                                }
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            return;
                        default:
                            AbstractC4288g0 abstractC4288g07 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj16 = list6.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj16;
                            Object obj17 = list6.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            try {
                                abstractC4288g07.a(view7, (List) obj17);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            return;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        Em.X x14 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.setHorizontalScrollBarEnabled", nVar, obj, 3);
        if (g02 != null) {
            final int i14 = 4;
            x14.q(new Sh.b() { // from class: mi.f0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    switch (i14) {
                        case 0:
                            AbstractC4288g0 abstractC4288g0 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                ((G0) abstractC4288g0).getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            return;
                        case 1:
                            AbstractC4288g0 abstractC4288g02 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                ((G0) abstractC4288g02).getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            return;
                        case 2:
                            AbstractC4288g0 abstractC4288g03 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                ((G0) abstractC4288g03).getClass();
                                J12 = kotlin.collections.o.h(new b1(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            return;
                        case 3:
                            AbstractC4288g0 abstractC4288g04 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                ((G0) abstractC4288g04).getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            return;
                        case 4:
                            AbstractC4288g0 abstractC4288g05 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                ((G0) abstractC4288g05).getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            return;
                        case 5:
                            AbstractC4288g0 abstractC4288g06 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC4261D enumC4261D = (EnumC4261D) obj15;
                            try {
                                G0 g03 = (G0) abstractC4288g06;
                                g03.getClass();
                                int ordinal = enumC4261D.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    Gl.C c4 = g03.f52026a;
                                    EnumC4261D enumC4261D2 = EnumC4261D.f51922c;
                                    c4.getClass();
                                    throw new IllegalArgumentException(enumC4261D2 + " doesn't represent a native value.");
                                }
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            return;
                        default:
                            AbstractC4288g0 abstractC4288g07 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj16 = list6.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj16;
                            Object obj17 = list6.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            try {
                                abstractC4288g07.a(view7, (List) obj17);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            return;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        Em.X x15 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.setOverScrollMode", nVar, obj, 3);
        if (g02 != null) {
            final int i15 = 5;
            x15.q(new Sh.b() { // from class: mi.f0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    switch (i15) {
                        case 0:
                            AbstractC4288g0 abstractC4288g0 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                ((G0) abstractC4288g0).getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            return;
                        case 1:
                            AbstractC4288g0 abstractC4288g02 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                ((G0) abstractC4288g02).getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            return;
                        case 2:
                            AbstractC4288g0 abstractC4288g03 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                ((G0) abstractC4288g03).getClass();
                                J12 = kotlin.collections.o.h(new b1(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            return;
                        case 3:
                            AbstractC4288g0 abstractC4288g04 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                ((G0) abstractC4288g04).getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            return;
                        case 4:
                            AbstractC4288g0 abstractC4288g05 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                ((G0) abstractC4288g05).getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            return;
                        case 5:
                            AbstractC4288g0 abstractC4288g06 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC4261D enumC4261D = (EnumC4261D) obj15;
                            try {
                                G0 g03 = (G0) abstractC4288g06;
                                g03.getClass();
                                int ordinal = enumC4261D.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    Gl.C c4 = g03.f52026a;
                                    EnumC4261D enumC4261D2 = EnumC4261D.f51922c;
                                    c4.getClass();
                                    throw new IllegalArgumentException(enumC4261D2 + " doesn't represent a native value.");
                                }
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            return;
                        default:
                            AbstractC4288g0 abstractC4288g07 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj16 = list6.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj16;
                            Object obj17 = list6.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            try {
                                abstractC4288g07.a(view7, (List) obj17);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            return;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        Em.X x16 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.View.setInsetListenerToSetInsetsToZero", nVar, obj, 3);
        if (g02 == null) {
            x16.q(null);
        } else {
            final int i16 = 6;
            x16.q(new Sh.b() { // from class: mi.f0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    switch (i16) {
                        case 0:
                            AbstractC4288g0 abstractC4288g0 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.view.View");
                            View view = (View) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj4).longValue();
                            Object obj5 = list.get(2);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj5).longValue();
                            try {
                                ((G0) abstractC4288g0).getClass();
                                view.scrollTo((int) longValue, (int) longValue2);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            return;
                        case 1:
                            AbstractC4288g0 abstractC4288g02 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.view.View");
                            View view2 = (View) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Long");
                            long longValue3 = ((Long) obj7).longValue();
                            Object obj8 = list2.get(2);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue4 = ((Long) obj8).longValue();
                            try {
                                ((G0) abstractC4288g02).getClass();
                                view2.scrollBy((int) longValue3, (int) longValue4);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            return;
                        case 2:
                            AbstractC4288g0 abstractC4288g03 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj9 = ((List) obj2).get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.view.View");
                            View view3 = (View) obj9;
                            try {
                                ((G0) abstractC4288g03).getClass();
                                J12 = kotlin.collections.o.h(new b1(view3.getScrollX(), view3.getScrollY()));
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            return;
                        case 3:
                            AbstractC4288g0 abstractC4288g04 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj10 = list3.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.view.View");
                            View view4 = (View) obj10;
                            Object obj11 = list3.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj11).booleanValue();
                            try {
                                ((G0) abstractC4288g04).getClass();
                                view4.setVerticalScrollBarEnabled(booleanValue);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            return;
                        case 4:
                            AbstractC4288g0 abstractC4288g05 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj12 = list4.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type android.view.View");
                            View view5 = (View) obj12;
                            Object obj13 = list4.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj13).booleanValue();
                            try {
                                ((G0) abstractC4288g05).getClass();
                                view5.setHorizontalScrollBarEnabled(booleanValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            return;
                        case 5:
                            AbstractC4288g0 abstractC4288g06 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj14 = list5.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type android.view.View");
                            View view6 = (View) obj14;
                            Object obj15 = list5.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.OverScrollMode");
                            EnumC4261D enumC4261D = (EnumC4261D) obj15;
                            try {
                                G0 g03 = (G0) abstractC4288g06;
                                g03.getClass();
                                int ordinal = enumC4261D.ordinal();
                                if (ordinal == 0) {
                                    view6.setOverScrollMode(0);
                                } else if (ordinal == 1) {
                                    view6.setOverScrollMode(1);
                                } else if (ordinal == 2) {
                                    view6.setOverScrollMode(2);
                                } else if (ordinal == 3) {
                                    Gl.C c4 = g03.f52026a;
                                    EnumC4261D enumC4261D2 = EnumC4261D.f51922c;
                                    c4.getClass();
                                    throw new IllegalArgumentException(enumC4261D2 + " doesn't represent a native value.");
                                }
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            return;
                        default:
                            AbstractC4288g0 abstractC4288g07 = g02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj16 = list6.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type android.view.View");
                            View view7 = (View) obj16;
                            Object obj17 = list6.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.webviewflutter.WindowInsetsType>");
                            try {
                                abstractC4288g07.a(view7, (List) obj17);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            return;
                    }
                }
            });
        }
    }

    public static Object K(Task task, long j10, TimeUnit timeUnit) {
        Preconditions.checkNotMainThread();
        Preconditions.checkNotGoogleApiHandlerThread();
        Preconditions.checkNotNull(task, "Task must not be null");
        Preconditions.checkNotNull(timeUnit, "TimeUnit must not be null");
        if (task.l()) {
            return X1(task);
        }
        J0 j02 = new J0(10);
        Executor executor = AbstractC4875k.f55149b;
        task.f(executor, j02);
        task.e(executor, j02);
        task.a(executor, j02);
        if (((CountDownLatch) j02.f52359b).await(j10, timeUnit)) {
            return X1(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static int K0(byte[] bArr, int i10, C2609d c2609d) {
        int O02 = O0(bArr, i10, c2609d);
        int i11 = c2609d.f32924a;
        if (i11 < 0) {
            throw com.google.crypto.tink.shaded.protobuf.F.d();
        }
        if (i11 == 0) {
            c2609d.f32926c = "";
            return O02;
        }
        c2609d.f32926c = t0.f32975a.M(O02, i11, bArr);
        return O02 + i11;
    }

    public static void K1(Parcel parcel, int i10) {
        parcel.setDataPosition(parcel.dataPosition() + F1(parcel, i10));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object L(fl.w r4, kotlin.jvm.functions.Function0 r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof fl.u
            if (r0 == 0) goto L13
            r0 = r6
            fl.u r0 = (fl.u) r0
            int r1 = r0.f44846l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f44846l = r1
            goto L18
        L13:
            fl.u r0 = new fl.u
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f44845k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f44846l
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            kotlin.jvm.functions.Function0 r4 = r0.f44844j
            r5 = r4
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.ResultKt.a(r6)     // Catch: java.lang.Throwable -> L2e
            goto L6f
        L2e:
            r4 = move-exception
            goto L75
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.a(r6)
            Aj.k r6 = r0.getContext()
            dl.o0 r2 = dl.C3059o0.f43021a
            Aj.i r6 = r6.get(r2)
            if (r6 != r4) goto L79
            r6 = r5
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6     // Catch: java.lang.Throwable -> L2e
            r0.f44844j = r6     // Catch: java.lang.Throwable -> L2e
            r0.f44846l = r3     // Catch: java.lang.Throwable -> L2e
            dl.n r6 = new dl.n     // Catch: java.lang.Throwable -> L2e
            kotlin.coroutines.Continuation r0 = Bj.g.intercepted(r0)     // Catch: java.lang.Throwable -> L2e
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L2e
            r6.s()     // Catch: java.lang.Throwable -> L2e
            Mg.m r0 = new Mg.m     // Catch: java.lang.Throwable -> L2e
            r2 = 1
            r0.<init>(r2, r6)     // Catch: java.lang.Throwable -> L2e
            fl.v r4 = (fl.v) r4     // Catch: java.lang.Throwable -> L2e
            r4.k0(r0)     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r4 = r6.r()     // Catch: java.lang.Throwable -> L2e
            Bj.h.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L6f
            return r1
        L6f:
            r5.invoke()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L75:
            r5.invoke()
            throw r4
        L79:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.I.L(fl.w, kotlin.jvm.functions.Function0, Cj.c):java.lang.Object");
    }

    public static int L0(int i10, byte[] bArr, int i11, int i12, i0 i0Var, C2609d c2609d) {
        if ((i10 >>> 3) == 0) {
            throw new com.google.crypto.tink.shaded.protobuf.F("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int Q02 = Q0(bArr, i11, c2609d);
            i0Var.c(i10, Long.valueOf(c2609d.f32925b));
            return Q02;
        }
        if (i13 == 1) {
            i0Var.c(i10, Long.valueOf(D0(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int O02 = O0(bArr, i11, c2609d);
            int i14 = c2609d.f32924a;
            if (i14 < 0) {
                throw com.google.crypto.tink.shaded.protobuf.F.d();
            }
            if (i14 > bArr.length - O02) {
                throw com.google.crypto.tink.shaded.protobuf.F.f();
            }
            if (i14 == 0) {
                i0Var.c(i10, AbstractC2615j.f32940b);
            } else {
                i0Var.c(i10, AbstractC2615j.r(O02, i14, bArr));
            }
            return O02 + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new com.google.crypto.tink.shaded.protobuf.F("Protocol message contained an invalid tag (zero).");
            }
            i0Var.c(i10, Integer.valueOf(C0(i11, bArr)));
            return i11 + 4;
        }
        i0 b7 = i0.b();
        int i15 = (i10 & (-8)) | 4;
        int i16 = 0;
        while (true) {
            if (i11 >= i12) {
                break;
            }
            int O03 = O0(bArr, i11, c2609d);
            int i17 = c2609d.f32924a;
            if (i17 == i15) {
                i16 = i17;
                i11 = O03;
                break;
            }
            i11 = L0(i17, bArr, O03, i12, b7, c2609d);
            i16 = i17;
        }
        if (i11 > i12 || i16 != i15) {
            throw com.google.crypto.tink.shaded.protobuf.F.e();
        }
        i0Var.c(i10, b7);
        return i11;
    }

    public static final Object L1(il.r rVar, boolean z5, il.r rVar2, Function2 function2) {
        Object c3070w;
        Object V10;
        try {
            if (function2 instanceof Cj.a) {
                kotlin.jvm.internal.A.e(2, function2);
                c3070w = function2.invoke(rVar2, rVar);
            } else {
                c3070w = Bj.g.wrapWithContinuationImpl(function2, rVar2, rVar);
            }
        } catch (dl.Q e10) {
            Throwable th2 = e10.f42963a;
            rVar.U(new C3070w(th2, false));
            throw th2;
        } catch (Throwable th3) {
            c3070w = new C3070w(th3, false);
        }
        if (c3070w != Bj.h.getCOROUTINE_SUSPENDED() && (V10 = rVar.V(c3070w)) != dl.J.f42942e) {
            rVar.k0();
            if (!(V10 instanceof C3070w)) {
                return dl.J.B(V10);
            }
            if (!z5) {
                Throwable th4 = ((C3070w) V10).f43043a;
                if ((th4 instanceof K0) && ((K0) th4).f42953a == rVar) {
                    if (c3070w instanceof C3070w) {
                        throw ((C3070w) c3070w).f43043a;
                    }
                    return c3070w;
                }
            }
            throw ((C3070w) V10).f43043a;
        }
        return Bj.h.getCOROUTINE_SUSPENDED();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x005c, code lost:
    
        if (r3.length() != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0063, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r3, r2) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0065, code lost:
    
        r8 = P4.y.D0(r0, r2, fh.j.f44747c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008a, code lost:
    
        if (r2.length() != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        r8 = new fh.k(fh.j.f44748d);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8 A[Catch: all -> 0x00f8, TryCatch #0 {all -> 0x00f8, blocks: (B:16:0x00aa, B:21:0x00f2, B:25:0x00db, B:26:0x00e8), top: B:15:0x00aa }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void M(android.content.Context r8) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.I.M(android.content.Context):void");
    }

    public static final int M1(O4.J state) {
        Intrinsics.d(state, "state");
        int ordinal = state.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i10 = 1;
        if (ordinal != 1) {
            i10 = 2;
            if (ordinal != 2) {
                i10 = 3;
                if (ordinal != 3) {
                    i10 = 4;
                    if (ordinal != 4) {
                        if (ordinal == 5) {
                            return 5;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
        return i10;
    }

    public static final LinkedHashSet N(byte[] bytes) {
        ObjectInputStream objectInputStream;
        Intrinsics.d(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
            } finally {
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        try {
            int readInt = objectInputStream.readInt();
            for (int i10 = 0; i10 < readInt; i10++) {
                Uri parse = Uri.parse(objectInputStream.readUTF());
                boolean readBoolean = objectInputStream.readBoolean();
                Intrinsics.checkNotNull(parse);
                linkedHashSet.add(new C0637d(readBoolean, parse));
            }
            Unit unit = Unit.INSTANCE;
            objectInputStream.close();
            Unit unit2 = Unit.INSTANCE;
            byteArrayInputStream.close();
            return linkedHashSet;
        } finally {
        }
    }

    public static int N0(int i10, byte[] bArr, int i11, C2609d c2609d) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b7 = bArr[i11];
        if (b7 >= 0) {
            c2609d.f32924a = i12 | (b7 << 7);
            return i13;
        }
        int i14 = i12 | ((b7 & Byte.MAX_VALUE) << 7);
        int i15 = i11 + 2;
        byte b8 = bArr[i13];
        if (b8 >= 0) {
            c2609d.f32924a = i14 | (b8 << 14);
            return i15;
        }
        int i16 = i14 | ((b8 & Byte.MAX_VALUE) << 14);
        int i17 = i11 + 3;
        byte b10 = bArr[i15];
        if (b10 >= 0) {
            c2609d.f32924a = i16 | (b10 << 21);
            return i17;
        }
        int i18 = i16 | ((b10 & Byte.MAX_VALUE) << 21);
        int i19 = i11 + 4;
        byte b11 = bArr[i17];
        if (b11 >= 0) {
            c2609d.f32924a = i18 | (b11 << 28);
            return i19;
        }
        int i20 = i18 | ((b11 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                c2609d.f32924a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static Qj.e N1(int i10, Qj.g gVar) {
        Intrinsics.d(gVar, "<this>");
        Q(i10 > 0, Integer.valueOf(i10));
        int i11 = gVar.f12957a;
        int i12 = gVar.f12958b;
        if (gVar.f12959c <= 0) {
            i10 = -i10;
        }
        return new Qj.e(i11, i12, i10);
    }

    public static C4881q O(Executor executor, Callable callable) {
        Preconditions.checkNotNull(executor, "Executor must not be null");
        Preconditions.checkNotNull(callable, "Callback must not be null");
        C4881q c4881q = new C4881q();
        executor.execute(new Eb.h(20, c4881q, callable));
        return c4881q;
    }

    public static int O0(byte[] bArr, int i10, C2609d c2609d) {
        int i11 = i10 + 1;
        byte b7 = bArr[i10];
        if (b7 < 0) {
            return N0(b7, bArr, i11, c2609d);
        }
        c2609d.f32924a = b7;
        return i11;
    }

    public static String O1(char c2, Locale locale) {
        String valueOf = String.valueOf(c2);
        Intrinsics.b(valueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = valueOf.toUpperCase(locale);
        Intrinsics.c(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            String valueOf2 = String.valueOf(c2);
            Intrinsics.b(valueOf2, "null cannot be cast to non-null type java.lang.String");
            String upperCase2 = valueOf2.toUpperCase(Locale.ROOT);
            Intrinsics.c(upperCase2, "toUpperCase(...)");
            if (Intrinsics.areEqual(upperCase, upperCase2)) {
                return String.valueOf(Character.toTitleCase(c2));
            }
        } else if (c2 != 329) {
            char charAt = upperCase.charAt(0);
            String substring = upperCase.substring(1);
            Intrinsics.c(substring, "substring(...)");
            String lowerCase = substring.toLowerCase(Locale.ROOT);
            Intrinsics.c(lowerCase, "toLowerCase(...)");
            return charAt + lowerCase;
        }
        return upperCase;
    }

    public static void P(int i10) {
        if (2 > i10 || i10 >= 37) {
            StringBuilder l10 = j0.f.l(i10, "radix ", " was not in valid range ");
            l10.append(new Qj.g(2, 36, 1));
            throw new IllegalArgumentException(l10.toString());
        }
    }

    public static int P0(int i10, byte[] bArr, int i11, int i12, com.google.crypto.tink.shaded.protobuf.D d7, C2609d c2609d) {
        com.google.crypto.tink.shaded.protobuf.B b7 = (com.google.crypto.tink.shaded.protobuf.B) d7;
        int O02 = O0(bArr, i11, c2609d);
        b7.n(c2609d.f32924a);
        while (O02 < i12) {
            int O03 = O0(bArr, O02, c2609d);
            if (i10 != c2609d.f32924a) {
                break;
            }
            O02 = O0(bArr, O03, c2609d);
            b7.n(c2609d.f32924a);
        }
        return O02;
    }

    public static int[] P1(Collection collection) {
        if (collection instanceof C4153b) {
            return ((C4153b) collection).f();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = array[i10];
            obj.getClass();
            iArr[i10] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static final void Q(boolean z5, Number number) {
        if (z5) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }

    public static int Q0(byte[] bArr, int i10, C2609d c2609d) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 >= 0) {
            c2609d.f32925b = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b7 = bArr[i11];
        long j11 = (j10 & 127) | ((b7 & Byte.MAX_VALUE) << 7);
        int i13 = 7;
        while (b7 < 0) {
            int i14 = i12 + 1;
            i13 += 7;
            j11 |= (r10 & Byte.MAX_VALUE) << i13;
            b7 = bArr[i12];
            i12 = i14;
        }
        c2609d.f32925b = j11;
        return i12;
    }

    public static byte[] Q1(C0641h data) {
        String str;
        Intrinsics.d(data, "data");
        HashMap hashMap = data.f11129a;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                dataOutputStream.writeInt(hashMap.size());
                for (Map.Entry entry : hashMap.entrySet()) {
                    R1(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() > 10240) {
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                Intrinsics.checkNotNull(byteArray);
                return byteArray;
            } finally {
            }
        } catch (IOException e10) {
            str = AbstractC0642i.f11130a;
            O4.y.c().b(str, "Error in Data#toByteArray: ", e10);
            return new byte[0];
        }
    }

    public static int R(long j10) {
        int i10 = (int) j10;
        P4.y.h("Out of range: %s", j10, ((long) i10) == j10);
        return i10;
    }

    public static final void R1(DataOutputStream dataOutputStream, String str, Object obj) {
        int i10;
        if (obj == null) {
            dataOutputStream.writeByte(0);
        } else if (obj instanceof Boolean) {
            dataOutputStream.writeByte(1);
            dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(((Number) obj).byteValue());
        } else if (obj instanceof Integer) {
            dataOutputStream.writeByte(3);
            dataOutputStream.writeInt(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            dataOutputStream.writeByte(4);
            dataOutputStream.writeLong(((Number) obj).longValue());
        } else if (obj instanceof Float) {
            dataOutputStream.writeByte(5);
            dataOutputStream.writeFloat(((Number) obj).floatValue());
        } else if (obj instanceof Double) {
            dataOutputStream.writeByte(6);
            dataOutputStream.writeDouble(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            dataOutputStream.writeByte(7);
            dataOutputStream.writeUTF((String) obj);
        } else {
            if (!(obj instanceof Object[])) {
                throw new IllegalArgumentException("Unsupported value type " + kotlin.jvm.internal.w.f50902a.b(obj.getClass()).v());
            }
            Object[] objArr = (Object[]) obj;
            Class<?> cls = objArr.getClass();
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            InterfaceC0848d b7 = xVar.b(cls);
            if (Intrinsics.areEqual(b7, xVar.b(Boolean[].class))) {
                i10 = 8;
            } else if (Intrinsics.areEqual(b7, xVar.b(Byte[].class))) {
                i10 = 9;
            } else if (Intrinsics.areEqual(b7, xVar.b(Integer[].class))) {
                i10 = 10;
            } else if (Intrinsics.areEqual(b7, xVar.b(Long[].class))) {
                i10 = 11;
            } else if (Intrinsics.areEqual(b7, xVar.b(Float[].class))) {
                i10 = 12;
            } else if (Intrinsics.areEqual(b7, xVar.b(Double[].class))) {
                i10 = 13;
            } else {
                if (!Intrinsics.areEqual(b7, xVar.b(String[].class))) {
                    throw new IllegalArgumentException("Unsupported value type " + xVar.b(objArr.getClass()).u());
                }
                i10 = 14;
            }
            dataOutputStream.writeByte(i10);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj2 : objArr) {
                if (i10 == 8) {
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i10 == 9) {
                    Byte b8 = obj2 instanceof Byte ? (Byte) obj2 : null;
                    dataOutputStream.writeByte(b8 != null ? b8.byteValue() : (byte) 0);
                } else if (i10 == 10) {
                    Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i10 == 11) {
                    Long l10 = obj2 instanceof Long ? (Long) obj2 : null;
                    dataOutputStream.writeLong(l10 != null ? l10.longValue() : 0L);
                } else if (i10 == 12) {
                    Float f6 = obj2 instanceof Float ? (Float) obj2 : null;
                    dataOutputStream.writeFloat(f6 != null ? f6.floatValue() : BitmapDescriptorFactory.HUE_RED);
                } else if (i10 == 13) {
                    Double d7 = obj2 instanceof Double ? (Double) obj2 : null;
                    dataOutputStream.writeDouble(d7 != null ? d7.doubleValue() : 0.0d);
                } else if (i10 == 14) {
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str2);
                }
            }
        }
        dataOutputStream.writeUTF(str);
    }

    public static double S(double d7, double d8, double d10) {
        if (d8 <= d10) {
            return d7 < d8 ? d8 : d7 > d10 ? d10 : d7;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d10 + " is less than minimum " + d8 + '.');
    }

    public static int S0(char c2) {
        int digit = Character.digit((int) c2, 10);
        if (digit >= 0) {
            return digit;
        }
        throw new IllegalArgumentException("Char " + c2 + " is not a decimal digit");
    }

    public static final X4.g S1(byte[] bytes) {
        Intrinsics.d(bytes, "bytes");
        if (Build.VERSION.SDK_INT < 28 || bytes.length == 0) {
            return new X4.g(null);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                int readInt = objectInputStream.readInt();
                int[] iArr = new int[readInt];
                for (int i10 = 0; i10 < readInt; i10++) {
                    iArr[i10] = objectInputStream.readInt();
                }
                int readInt2 = objectInputStream.readInt();
                int[] iArr2 = new int[readInt2];
                for (int i11 = 0; i11 < readInt2; i11++) {
                    iArr2[i11] = objectInputStream.readInt();
                }
                X4.g a2 = X4.e.a(iArr2, iArr);
                objectInputStream.close();
                byteArrayInputStream.close();
                return a2;
            } finally {
            }
        } finally {
        }
    }

    public static float T(float f6, float f10, float f11) {
        if (f10 <= f11) {
            return f6 < f10 ? f10 : f6 > f11 ? f11 : f6;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f11 + " is less than minimum " + f10 + '.');
    }

    public static String T0(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b7 : bArr) {
            int i10 = b7 & 255;
            sb2.append("0123456789abcdef".charAt(i10 / 16));
            sb2.append("0123456789abcdef".charAt(i10 % 16));
        }
        return sb2.toString();
    }

    public static Integer T1(String str) {
        Long P5 = jc.g.P(str);
        if (P5 == null || P5.longValue() != P5.intValue()) {
            return null;
        }
        return Integer.valueOf(P5.intValue());
    }

    public static int U(int i10, int i11, int i12) {
        if (i11 <= i12) {
            return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + '.');
    }

    public static void U0(Parcel parcel, int i10) {
        if (parcel.dataPosition() != i10) {
            throw new Jb.a(A.B.j(i10, "Overread allowed size end=", new StringBuilder(String.valueOf(i10).length() + 26)), parcel);
        }
    }

    public static Qj.g U1(int i10, int i11) {
        if (i11 > Integer.MIN_VALUE) {
            return new Qj.g(i10, i11 - 1, 1);
        }
        Qj.g gVar = Qj.g.f12964d;
        return Qj.g.f12964d;
    }

    public static long V(long j10, long j11, long j12) {
        if (j11 <= j12) {
            return j10 < j11 ? j11 : j10 > j12 ? j12 : j10;
        }
        throw new IllegalArgumentException(Rh.C.r(j0.f.n("Cannot coerce value to an empty range: maximum ", j12, " is less than minimum "), j11, '.'));
    }

    public static final boolean V0(char c2, char c4, boolean z5) {
        if (c2 == c4) {
            return true;
        }
        if (!z5) {
            return false;
        }
        char upperCase = Character.toUpperCase(c2);
        char upperCase2 = Character.toUpperCase(c4);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static int V1(Parcel parcel) {
        int readInt = parcel.readInt();
        int F12 = F1(parcel, readInt);
        char c2 = (char) readInt;
        int dataPosition = parcel.dataPosition();
        if (c2 != 20293) {
            throw new Jb.a("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(readInt))), parcel);
        }
        int i10 = F12 + dataPosition;
        if (i10 >= dataPosition && i10 <= parcel.dataSize()) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(dataPosition).length() + 32 + String.valueOf(i10).length());
        sb2.append("Size read is invalid start=");
        sb2.append(dataPosition);
        sb2.append(" end=");
        sb2.append(i10);
        throw new Jb.a(sb2.toString(), parcel);
    }

    public static void W(Context context, Mg.d dVar) {
        String string = context.getString(R.string.app_version);
        Intrinsics.c(string, "getString(...)");
        Mg.d dVar2 = Mg.d.f10280b;
        String str = (dVar == dVar2 || dVar == Mg.d.f10281c) ? "https://stg-perseus-productanalytics.deliveryhero.net" : "https://perseus-productanalytics.deliveryhero.net";
        boolean z5 = dVar == dVar2 || dVar == Mg.d.f10281c;
        String str2 = (dVar == dVar2 || dVar == Mg.d.f10281c) ? "UA-60087342-12" : "UA-60087342-6";
        boolean z6 = fh.p.f44763a;
        fh.p.a(context, new PerseusParamsConfig("", "com.talabat", "Talabat", string, "", str2, "talabat", z5, str, 100, 0L, null, null, null, null, null, false, null, null, null, null, null, 0L, 0L, 0L, null, 67107840, null));
    }

    public static final Object W0(InterfaceC1417w interfaceC1417w, String str, Cj.c cVar) {
        Object b7 = interfaceC1417w.b(str, new C0436q(9), cVar);
        return b7 == Bj.h.getCOROUTINE_SUSPENDED() ? b7 : Unit.INSTANCE;
    }

    public static C4881q W1(List list) {
        if (list == null || list.isEmpty()) {
            return Y0(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Task) it.next()) == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        C4881q c4881q = new C4881q();
        C4876l c4876l = new C4876l(list.size(), c4881q);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Task task = (Task) it2.next();
            Ib.k kVar = AbstractC4875k.f55149b;
            task.f(kVar, c4876l);
            task.e(kVar, c4876l);
            task.a(kVar, c4876l);
        }
        return c4881q;
    }

    public static C4881q X0(Exception exc) {
        C4881q c4881q = new C4881q();
        c4881q.r(exc);
        return c4881q;
    }

    public static Object X1(Task task) {
        if (task.m()) {
            return task.j();
        }
        if (((C4881q) task).f55170d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.i());
    }

    public static ArrayList Y(AbstractList requests, HttpURLConnection httpURLConnection, ya.i iVar) {
        int collectionSizeOrDefault;
        Intrinsics.d(requests, "requests");
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(requests, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = requests.iterator();
        while (it.hasNext()) {
            arrayList.add(new ya.y((ya.v) it.next(), httpURLConnection, new FacebookRequestError(iVar)));
        }
        return arrayList;
    }

    public static C4881q Y0(Object obj) {
        C4881q c4881q = new C4881q();
        c4881q.p(obj);
        return c4881q;
    }

    public static void Y1(Parcel parcel, int i10, int i11) {
        int F12 = F1(parcel, i10);
        if (F12 == i11) {
            return;
        }
        String hexString = Integer.toHexString(F12);
        int length = String.valueOf(i11).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(F12).length() + 4 + 1);
        A.B.x(sb2, "Expected size ", i11, " got ", F12);
        throw new Jb.a(Rh.C.u(sb2, " (0x", hexString, ")"), parcel);
    }

    public static Id.b Z(String str, String str2) {
        Fe.a aVar = new Fe.a(str, str2);
        Id.a b7 = Id.b.b(Fe.a.class);
        b7.f7870b = 1;
        b7.f7875g = new B5.K(6, aVar);
        return b7.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a A[Catch: ClassNotFoundException -> 0x005a, IOException -> 0x005c, TRY_LEAVE, TryCatch #6 {IOException -> 0x005c, ClassNotFoundException -> 0x005a, blocks: (B:10:0x0017, B:12:0x002e, B:15:0x0035, B:17:0x003a, B:25:0x0055, B:33:0x0060, B:34:0x0063, B:35:0x0064, B:46:0x0092, B:56:0x00b8, B:57:0x00bb, B:37:0x0069, B:39:0x0071, B:41:0x0078, B:43:0x007e, B:47:0x0096, B:48:0x00a5, B:49:0x00a6, B:50:0x00b5, B:19:0x003f, B:21:0x0045, B:53:0x00b6, B:30:0x005e), top: B:9:0x0017, inners: #0, #1, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064 A[Catch: ClassNotFoundException -> 0x005a, IOException -> 0x005c, TRY_LEAVE, TryCatch #6 {IOException -> 0x005c, ClassNotFoundException -> 0x005a, blocks: (B:10:0x0017, B:12:0x002e, B:15:0x0035, B:17:0x003a, B:25:0x0055, B:33:0x0060, B:34:0x0063, B:35:0x0064, B:46:0x0092, B:56:0x00b8, B:57:0x00bb, B:37:0x0069, B:39:0x0071, B:41:0x0078, B:43:0x007e, B:47:0x0096, B:48:0x00a5, B:49:0x00a6, B:50:0x00b5, B:19:0x003f, B:21:0x0045, B:53:0x00b6, B:30:0x005e), top: B:9:0x0017, inners: #0, #1, #2, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static O4.C0641h Z0(byte[] r7) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.I.Z0(byte[]):O4.h");
    }

    public static void Z1(Parcel parcel, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        String hexString = Integer.toHexString(i10);
        int length = String.valueOf(i11).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i10).length() + 4 + 1);
        A.B.x(sb2, "Expected size ", i11, " got ", i10);
        throw new Jb.a(Rh.C.u(sb2, " (0x", hexString, ")"), parcel);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static h2.r a0(android.content.Context r13) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto Le
            h2.b r0 = new h2.b
            r1 = 13
            r0.<init>(r1)
            goto L15
        Le:
            io.sentry.hints.j r0 = new io.sentry.hints.j
            r1 = 13
            r0.<init>(r1)
        L15:
            android.content.pm.PackageManager r1 = r13.getPackageManager()
            java.lang.String r2 = "Package manager required to locate emoji font provider"
            Rd.A0.k(r1, r2)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "androidx.content.action.LOAD_EMOJI_FONT"
            r2.<init>(r3)
            r3 = 0
            java.util.List r2 = r1.queryIntentContentProviders(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L2e:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r2.next()
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ProviderInfo r4 = r4.providerInfo
            if (r4 == 0) goto L2e
            android.content.pm.ApplicationInfo r6 = r4.applicationInfo
            if (r6 == 0) goto L2e
            int r6 = r6.flags
            r7 = 1
            r6 = r6 & r7
            if (r6 != r7) goto L2e
            goto L4b
        L4a:
            r4 = r5
        L4b:
            if (r4 != 0) goto L4f
        L4d:
            r6 = r5
            goto L80
        L4f:
            java.lang.String r7 = r4.authority     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            java.lang.String r8 = r4.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            android.content.pm.Signature[] r0 = r0.i(r1, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            r1.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            int r2 = r0.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
        L5d:
            if (r3 >= r2) goto L6b
            r4 = r0[r3]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            byte[] r4 = r4.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            r1.add(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            int r3 = r3 + 1
            goto L5d
        L6b:
            java.util.List r12 = java.util.Collections.singletonList(r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            O1.e r6 = new O1.e     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            java.lang.String r9 = "emojicompat-emoji-font"
            r10 = 0
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L79
            goto L80
        L79:
            r0 = move-exception
            java.lang.String r1 = "emoji2.text.DefaultEmojiConfig"
            android.util.Log.wtf(r1, r0)
            goto L4d
        L80:
            if (r6 != 0) goto L83
            goto L8d
        L83:
            h2.r r5 = new h2.r
            h2.q r0 = new h2.q
            r0.<init>(r13, r6)
            r5.<init>(r0)
        L8d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.I.a0(android.content.Context):h2.r");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Double[]] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Float[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Long[]] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Byte[]] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Serializable, java.lang.Boolean[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
    public static final Serializable a1(byte b7, DataInputStream dataInputStream) {
        if (b7 == 0) {
            return null;
        }
        if (b7 == 1) {
            return Boolean.valueOf(dataInputStream.readBoolean());
        }
        if (b7 == 2) {
            return Byte.valueOf(dataInputStream.readByte());
        }
        if (b7 == 3) {
            return Integer.valueOf(dataInputStream.readInt());
        }
        if (b7 == 4) {
            return Long.valueOf(dataInputStream.readLong());
        }
        if (b7 == 5) {
            return Float.valueOf(dataInputStream.readFloat());
        }
        if (b7 == 6) {
            return Double.valueOf(dataInputStream.readDouble());
        }
        if (b7 == 7) {
            return dataInputStream.readUTF();
        }
        int i10 = 0;
        if (b7 == 8) {
            int readInt = dataInputStream.readInt();
            ?? r02 = new Boolean[readInt];
            while (i10 < readInt) {
                r02[i10] = Boolean.valueOf(dataInputStream.readBoolean());
                i10++;
            }
            return r02;
        }
        if (b7 == 9) {
            int readInt2 = dataInputStream.readInt();
            ?? r03 = new Byte[readInt2];
            while (i10 < readInt2) {
                r03[i10] = Byte.valueOf(dataInputStream.readByte());
                i10++;
            }
            return r03;
        }
        if (b7 == 10) {
            int readInt3 = dataInputStream.readInt();
            ?? r04 = new Integer[readInt3];
            while (i10 < readInt3) {
                r04[i10] = Integer.valueOf(dataInputStream.readInt());
                i10++;
            }
            return r04;
        }
        if (b7 == 11) {
            int readInt4 = dataInputStream.readInt();
            ?? r05 = new Long[readInt4];
            while (i10 < readInt4) {
                r05[i10] = Long.valueOf(dataInputStream.readLong());
                i10++;
            }
            return r05;
        }
        if (b7 == 12) {
            int readInt5 = dataInputStream.readInt();
            ?? r06 = new Float[readInt5];
            while (i10 < readInt5) {
                r06[i10] = Float.valueOf(dataInputStream.readFloat());
                i10++;
            }
            return r06;
        }
        if (b7 == 13) {
            int readInt6 = dataInputStream.readInt();
            ?? r07 = new Double[readInt6];
            while (i10 < readInt6) {
                r07[i10] = Double.valueOf(dataInputStream.readDouble());
                i10++;
            }
            return r07;
        }
        if (b7 != 14) {
            throw new IllegalStateException(j0.f.f(b7, "Unsupported type "));
        }
        int readInt7 = dataInputStream.readInt();
        ?? r12 = new String[readInt7];
        while (i10 < readInt7) {
            String readUTF = dataInputStream.readUTF();
            if (Intrinsics.areEqual(readUTF, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                readUTF = null;
            }
            r12[i10] = readUTF;
            i10++;
        }
        return r12;
    }

    public static BigDecimal b0(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        int readInt = parcel.readInt();
        parcel.setDataPosition(dataPosition + F12);
        return new BigDecimal(new BigInteger(createByteArray), readInt);
    }

    public static int b1(byte b7, byte b8, byte b10, byte b11) {
        return (b7 << 24) | ((b8 & 255) << 16) | ((b10 & 255) << 8) | (b11 & 255);
    }

    public static Bundle c0(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + F12);
        return readBundle;
    }

    public static Id.b c1(String str, D3.d dVar) {
        Id.a b7 = Id.b.b(Fe.a.class);
        b7.f7870b = 1;
        b7.a(Id.j.b(Context.class));
        b7.f7875g = new Ca.c(1, str, (Object) dVar);
        return b7.b();
    }

    public static byte[] d0(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + F12);
        return createByteArray;
    }

    public static final byte[] d1(X4.g requestCompat) {
        Intrinsics.d(requestCompat, "requestCompat");
        if (Build.VERSION.SDK_INT < 28) {
            return new byte[0];
        }
        NetworkRequest networkRequest = (NetworkRequest) requestCompat.f18279a;
        if (networkRequest == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                int[] c2 = X4.h.c(networkRequest);
                int[] b7 = X4.h.b(networkRequest);
                objectOutputStream.writeInt(c2.length);
                for (int i10 : c2) {
                    objectOutputStream.writeInt(i10);
                }
                objectOutputStream.writeInt(b7.length);
                for (int i11 : b7) {
                    objectOutputStream.writeInt(i11);
                }
                Unit unit = Unit.INSTANCE;
                objectOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.c(byteArray, "toByteArray(...)");
                return byteArray;
            } finally {
            }
        } finally {
        }
    }

    public static String e1() {
        byte[] bArr = new byte[16];
        io.sentry.util.n.a().b(bArr);
        byte b7 = (byte) (bArr[6] & 15);
        bArr[6] = b7;
        bArr[6] = (byte) (b7 | 64);
        byte b8 = (byte) (bArr[8] & 63);
        bArr[8] = b8;
        bArr[8] = (byte) (b8 | 128);
        long j10 = 0;
        long j11 = 0;
        for (int i10 = 0; i10 < 8; i10++) {
            j11 = (j11 << 8) | (bArr[i10] & 255);
        }
        for (int i11 = 8; i11 < 16; i11++) {
            j10 = (j10 << 8) | (bArr[i11] & 255);
        }
        return io.sentry.util.r.b(new UUID(j11, j10));
    }

    public static byte[][] f0(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        byte[][] bArr = new byte[readInt][];
        for (int i11 = 0; i11 < readInt; i11++) {
            bArr[i11] = parcel.createByteArray();
        }
        parcel.setDataPosition(dataPosition + F12);
        return bArr;
    }

    public static Gl.w f1(String str) {
        Intrinsics.d(str, "<this>");
        Matcher matcher = Gl.w.f5991d.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException(Rh.C.i('\"', "No subtype found for: \"", str).toString());
        }
        String group = matcher.group(1);
        Intrinsics.c(group, "typeSubtype.group(1)");
        Locale US = Locale.US;
        Intrinsics.c(US, "US");
        String lowerCase = group.toLowerCase(US);
        Intrinsics.c(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        String group2 = matcher.group(2);
        Intrinsics.c(group2, "typeSubtype.group(2)");
        String lowerCase2 = group2.toLowerCase(US);
        Intrinsics.c(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = Gl.w.f5992e.matcher(str);
        int end = matcher.end();
        while (end < str.length()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                StringBuilder sb2 = new StringBuilder("Parameter is not formatted correctly: \"");
                String substring = str.substring(end);
                Intrinsics.c(substring, "this as java.lang.String).substring(startIndex)");
                sb2.append(substring);
                sb2.append("\" for: \"");
                throw new IllegalArgumentException(Rh.C.s(sb2, str, '\"').toString());
            }
            String group3 = matcher2.group(1);
            if (group3 == null) {
                end = matcher2.end();
            } else {
                String group4 = matcher2.group(2);
                if (group4 == null) {
                    group4 = matcher2.group(3);
                } else if (kotlin.text.p.m1(group4, "'", false) && kotlin.text.p.d1(group4, "'", false) && group4.length() > 2) {
                    group4 = group4.substring(1, group4.length() - 1);
                    Intrinsics.c(group4, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                arrayList.add(group3);
                arrayList.add(group4);
                end = matcher2.end();
            }
        }
        return new Gl.w(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0 A[Catch: all -> 0x00e3, Exception -> 0x00e7, TryCatch #9 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0115, B:43:0x0136, B:47:0x0148, B:49:0x014c, B:51:0x0155, B:85:0x013e, B:87:0x011f, B:89:0x012e, B:91:0x01b9, B:92:0x01c0), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0148 A[Catch: all -> 0x00e3, Exception -> 0x00e7, TryCatch #9 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0115, B:43:0x0136, B:47:0x0148, B:49:0x014c, B:51:0x0155, B:85:0x013e, B:87:0x011f, B:89:0x012e, B:91:0x01b9, B:92:0x01c0), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014c A[Catch: all -> 0x00e3, Exception -> 0x00e7, TryCatch #9 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0115, B:43:0x0136, B:47:0x0148, B:49:0x014c, B:51:0x0155, B:85:0x013e, B:87:0x011f, B:89:0x012e, B:91:0x01b9, B:92:0x01c0), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0155 A[Catch: all -> 0x00e3, Exception -> 0x00e7, TRY_LEAVE, TryCatch #9 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0115, B:43:0x0136, B:47:0x0148, B:49:0x014c, B:51:0x0155, B:85:0x013e, B:87:0x011f, B:89:0x012e, B:91:0x01b9, B:92:0x01c0), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013e A[Catch: all -> 0x00e3, Exception -> 0x00e7, TryCatch #9 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0115, B:43:0x0136, B:47:0x0148, B:49:0x014c, B:51:0x0155, B:85:0x013e, B:87:0x011f, B:89:0x012e, B:91:0x01b9, B:92:0x01c0), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b9 A[Catch: all -> 0x00e3, Exception -> 0x00e7, TRY_ENTER, TryCatch #9 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0115, B:43:0x0136, B:47:0x0148, B:49:0x014c, B:51:0x0155, B:85:0x013e, B:87:0x011f, B:89:0x012e, B:91:0x01b9, B:92:0x01c0), top: B:29:0x00c2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Na.C0607c g1(android.content.Context r15) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.I.g1(android.content.Context):Na.c");
    }

    public static final Object h1(C3252b c3252b, C3255e key, Serializable serializable) {
        Intrinsics.d(c3252b, "<this>");
        Intrinsics.d(key, "key");
        Object b7 = c3252b.b(key);
        return b7 == null ? serializable : b7;
    }

    public static int i1(int i10, int i11, int i12, int[] iArr) {
        while (i11 < i12) {
            if (iArr[i11] == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public static final EnumC0634a j1(int i10) {
        if (i10 == 0) {
            return EnumC0634a.f11096a;
        }
        if (i10 == 1) {
            return EnumC0634a.f11097b;
        }
        throw new IllegalArgumentException(Rh.C.j(i10, "Could not convert ", " to BackoffPolicy"));
    }

    public static final O4.z k1(int i10) {
        if (i10 == 0) {
            return O4.z.f11162a;
        }
        if (i10 == 1) {
            return O4.z.f11163b;
        }
        if (i10 == 2) {
            return O4.z.f11164c;
        }
        if (i10 == 3) {
            return O4.z.f11165d;
        }
        if (i10 == 4) {
            return O4.z.f11166e;
        }
        if (Build.VERSION.SDK_INT < 30 || i10 != 5) {
            throw new IllegalArgumentException(Rh.C.j(i10, "Could not convert ", " to NetworkType"));
        }
        return O4.z.f11167f;
    }

    public static final O4.H l1(int i10) {
        if (i10 == 0) {
            return O4.H.f11076a;
        }
        if (i10 == 1) {
            return O4.H.f11077b;
        }
        throw new IllegalArgumentException(Rh.C.j(i10, "Could not convert ", " to OutOfQuotaPolicy"));
    }

    public static int[] m0(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + F12);
        return createIntArray;
    }

    public static final O4.J m1(int i10) {
        if (i10 == 0) {
            return O4.J.f11079a;
        }
        if (i10 == 1) {
            return O4.J.f11080b;
        }
        if (i10 == 2) {
            return O4.J.f11081c;
        }
        if (i10 == 3) {
            return O4.J.f11082d;
        }
        if (i10 == 4) {
            return O4.J.f11083e;
        }
        if (i10 == 5) {
            return O4.J.f11084f;
        }
        throw new IllegalArgumentException(Rh.C.j(i10, "Could not convert ", " to State"));
    }

    public static boolean n1(Context context) {
        Method d02 = P4.y.d0("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (d02 != null) {
            Object g02 = P4.y.g0(null, d02, context);
            if ((g02 instanceof Integer) && Intrinsics.areEqual(g02, 0)) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList o0(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int readInt = parcel.readInt();
        for (int i11 = 0; i11 < readInt; i11++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(dataPosition + F12);
        return arrayList;
    }

    public static boolean o1(char c2) {
        return Character.isWhitespace(c2) || Character.isSpaceChar(c2);
    }

    public static al.l p1(Function2 function2) {
        al.l lVar = new al.l();
        lVar.c(Bj.g.createCoroutineUnintercepted(function2, lVar, lVar));
        return lVar;
    }

    public static Parcelable q0(Parcel parcel, int i10, Parcelable.Creator creator) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + F12);
        return parcelable;
    }

    public static final void q1(Context context) {
        String[] strArr;
        String str;
        Intrinsics.d(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        Intrinsics.c(databasePath, "getDatabasePath(...)");
        if (databasePath.exists()) {
            O4.y c2 = O4.y.c();
            String str2 = P4.s.f12321a;
            c2.getClass();
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            Intrinsics.c(databasePath2, "getDatabasePath(...)");
            File noBackupFilesDir = context.getNoBackupFilesDir();
            Intrinsics.c(noBackupFilesDir, "getNoBackupFilesDir(...)");
            strArr = P4.s.f12322b;
            int l10 = kotlin.collections.z.l(strArr.length);
            if (l10 < 16) {
                l10 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
            for (String str3 : strArr) {
                Pair pair = new Pair(new File(databasePath2.getPath() + str3), new File(noBackupFilesDir.getPath() + str3));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            for (Map.Entry entry : kotlin.collections.y.u(linkedHashMap, new Pair(databasePath2, noBackupFilesDir)).entrySet()) {
                File file = (File) entry.getKey();
                File file2 = (File) entry.getValue();
                if (file.exists()) {
                    if (file2.exists()) {
                        O4.y c4 = O4.y.c();
                        str = P4.s.f12321a;
                        c4.e(str, "Over-writing contents of " + file2);
                    }
                    if (file.renameTo(file2)) {
                        file.toString();
                        file2.toString();
                    } else {
                        file.toString();
                        file2.toString();
                    }
                    O4.y c10 = O4.y.c();
                    String str4 = P4.s.f12321a;
                    c10.getClass();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ya.y r0(ya.v r22, java.net.HttpURLConnection r23, java.lang.Object r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.I.r0(ya.v, java.net.HttpURLConnection, java.lang.Object, java.lang.Object):ya.y");
    }

    public static final int r1(O4.z networkType) {
        Intrinsics.d(networkType, "networkType");
        int ordinal = networkType.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i10 = 1;
        if (ordinal != 1) {
            i10 = 2;
            if (ordinal != 2) {
                i10 = 3;
                if (ordinal != 3) {
                    i10 = 4;
                    if (ordinal != 4) {
                        if (Build.VERSION.SDK_INT >= 30 && networkType == O4.z.f11167f) {
                            return 5;
                        }
                        throw new IllegalArgumentException("Could not convert " + networkType + " to int");
                    }
                }
            }
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList s0(java.io.InputStream r10, java.net.HttpURLConnection r11, ya.x r12) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.I.s0(java.io.InputStream, java.net.HttpURLConnection, ya.x):java.util.ArrayList");
    }

    public static Gl.w s1(String str) {
        Intrinsics.d(str, "<this>");
        try {
            return f1(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static String t0(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + F12);
        return readString;
    }

    public static Mg.d t1() {
        int collectionSizeOrDefault;
        List Q12 = StringsKt.Q1("ZW52PXByb2Q=,ZW5hYmxlX3BlcnN1ZXNfcHJvZF90cmFja2luZz10cnVl,RkxVVFRFUl9WRVJTSU9OPTMuNDEuNg==,RkxVVFRFUl9DSEFOTkVMPVt1c2VyLWJyYW5jaF0=,RkxVVFRFUl9HSVRfVVJMPXVua25vd24gc291cmNl,RkxVVFRFUl9GUkFNRVdPUktfUkVWSVNJT049ZGI1MGUyMDE2OA==,RkxVVFRFUl9FTkdJTkVfUkVWSVNJT049NDI1Y2ZiNTRkMA==,RkxVVFRFUl9EQVJUX1ZFUlNJT049My4xMS40", new String[]{","}, 0, 6);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(Q12, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = Q12.iterator();
        while (it.hasNext()) {
            byte[] decode = Base64.decode((String) it.next(), 0);
            Intrinsics.c(decode, "decode(...)");
            arrayList.add(new String(decode, kotlin.text.a.f50919a));
        }
        return !arrayList.contains("enable_persues_prod_tracking=true") ? Mg.d.f10280b : Mg.d.f10279a;
    }

    public static String[] u0(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + F12);
        return createStringArray;
    }

    public static C3171b u1(String name, Zg.a aVar, C4510a c4510a, il.d dVar, int i10) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        Function1 produceMigrations = c4510a;
        if ((i10 & 4) != 0) {
            produceMigrations = C3170a.f43904c;
        }
        if ((i10 & 8) != 0) {
            C4061e c4061e = dl.W.f42970a;
            dVar = dl.J.b(ExecutorC4060d.f50774b.plus(dl.J.d()));
        }
        Intrinsics.d(name, "name");
        Intrinsics.d(produceMigrations, "produceMigrations");
        return new C3171b(name, aVar, produceMigrations, dVar);
    }

    public static ArrayList v0(Parcel parcel, int i10) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(dataPosition + F12);
        return createStringArrayList;
    }

    public static fl.v v1(dl.G g8, Function2 function2) {
        EnumC3320a enumC3320a = EnumC3320a.f44789a;
        dl.H h6 = dl.H.f42932a;
        fl.v vVar = new fl.v(AbstractC3024A.b(g8, Aj.l.f841a), A0.a(0, enumC3320a, null, 4), true, true);
        vVar.j0(h6, vVar, function2);
        return vVar;
    }

    public static Object[] w0(Parcel parcel, int i10, Parcelable.Creator creator) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + F12);
        return createTypedArray;
    }

    public static boolean w1(Parcel parcel, int i10) {
        Y1(parcel, i10, 4);
        return parcel.readInt() != 0;
    }

    public static ArrayList x0(Parcel parcel, int i10, Parcelable.Creator creator) {
        int F12 = F1(parcel, i10);
        int dataPosition = parcel.dataPosition();
        if (F12 == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + F12);
        return createTypedArrayList;
    }

    public static byte x1(Parcel parcel, int i10) {
        Y1(parcel, i10, 4);
        return (byte) parcel.readInt();
    }

    public static byte[] y0(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Expected a string of even length");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            int digit = Character.digit(str.charAt(i11), 16);
            int digit2 = Character.digit(str.charAt(i11 + 1), 16);
            if (digit == -1 || digit2 == -1) {
                throw new IllegalArgumentException("input is not hexadecimal");
            }
            bArr[i10] = (byte) ((digit * 16) + digit2);
        }
        return bArr;
    }

    public static double y1(Parcel parcel, int i10) {
        Y1(parcel, i10, 8);
        return parcel.readDouble();
    }

    public static float z1(Parcel parcel, int i10) {
        Y1(parcel, i10, 4);
        return parcel.readFloat();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public String B() {
        Object M02 = M0();
        Intrinsics.b(M02, "null cannot be cast to non-null type kotlin.String");
        return (String) M02;
    }

    @Override // vl.InterfaceC5072a
    public boolean C(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return w();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean D() {
        return true;
    }

    @Override // vl.InterfaceC5072a
    public Object E(SerialDescriptor descriptor, int i10, InterfaceC4815a deserializer, Object obj) {
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(deserializer, "deserializer");
        if (deserializer.getDescriptor().b() || D()) {
            return A(deserializer);
        }
        return null;
    }

    @Override // vl.InterfaceC5072a
    public double F(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return t();
    }

    @Override // vl.InterfaceC5072a
    public Object G(SerialDescriptor descriptor, int i10, InterfaceC4815a deserializer, Object obj) {
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(deserializer, "deserializer");
        return A(deserializer);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public byte H() {
        Object M02 = M0();
        Intrinsics.b(M02, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) M02).byteValue();
    }

    @Override // vl.InterfaceC5072a
    public byte I(C5165n0 descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return H();
    }

    public Object M0() {
        throw new sl.h(kotlin.jvm.internal.w.f50902a.b(getClass()) + " can't retrieve untyped values");
    }

    public abstract Object R0();

    @Override // kotlinx.serialization.encoding.Decoder
    public InterfaceC5072a a(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int b(SerialDescriptor enumDescriptor) {
        Intrinsics.d(enumDescriptor, "enumDescriptor");
        Object M02 = M0();
        Intrinsics.b(M02, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) M02).intValue();
    }

    @Override // vl.InterfaceC5072a
    public void c(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
    }

    @Override // vl.InterfaceC5072a
    public long e(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return j();
    }

    @Override // vl.InterfaceC5072a
    public short f(C5165n0 descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return p();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int h() {
        Object M02 = M0();
        Intrinsics.b(M02, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) M02).intValue();
    }

    public abstract Typeface h0(Context context, H1.e eVar, Resources resources, int i10);

    @Override // vl.InterfaceC5072a
    public int i(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return h();
    }

    public abstract Typeface i0(Context context, O1.k[] kVarArr, int i10);

    @Override // kotlinx.serialization.encoding.Decoder
    public long j() {
        Object M02 = M0();
        Intrinsics.b(M02, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) M02).longValue();
    }

    @Override // vl.InterfaceC5072a
    public String k(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return B();
    }

    public Typeface k0(Context context, List list, int i10) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface l0(Context context, Resources resources, int i10, String str, int i11) {
        File d02 = za.f.d0(context);
        if (d02 == null) {
            return null;
        }
        try {
            if (za.f.z(d02, resources, i10)) {
                return Typeface.createFromFile(d02.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            d02.delete();
        }
    }

    @Override // vl.InterfaceC5072a
    public float m(C5165n0 descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return r();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Decoder n(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public short p() {
        Object M02 = M0();
        Intrinsics.b(M02, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) M02).shortValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public float r() {
        Object M02 = M0();
        Intrinsics.b(M02, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) M02).floatValue();
    }

    @Override // vl.InterfaceC5072a
    public Decoder s(C5165n0 descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return n(descriptor.g(i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public double t() {
        Object M02 = M0();
        Intrinsics.b(M02, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) M02).doubleValue();
    }

    public String toString() {
        switch (this.f22378a) {
            case 18:
                return R0().toString();
            default:
                return super.toString();
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean w() {
        Object M02 = M0();
        Intrinsics.b(M02, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) M02).booleanValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public char x() {
        Object M02 = M0();
        Intrinsics.b(M02, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) M02).charValue();
    }

    @Override // vl.InterfaceC5072a
    public char y(C5165n0 descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return x();
    }

    public I() {
        this.f22378a = 4;
        new ConcurrentHashMap();
    }
}
