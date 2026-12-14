package za;

import Em.X;
import Gl.B;
import Gl.C;
import Na.EnumC0621q;
import O4.C0635b;
import O4.C0640g;
import O4.C0641h;
import O4.C0649p;
import O4.N;
import P4.y;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebView;
import androidx.room.I;
import androidx.work.impl.WorkDatabase;
import bl.C1543a;
import com.huawei.hms.adapter.internal.AvailableCode;
import dl.H;
import f2.C3255e;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.math.RoundingMode;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kd.AbstractC4037e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import mi.C4301n;
import mi.N0;
import p4.AbstractC4563c;
import p4.SharedPreferencesC4562b;
import vl.InterfaceC5073b;
import wl.C5149f0;
import wl.C5165n0;
import z2.E;

/* loaded from: classes.dex */
public abstract class f implements oh.d, Encoder, InterfaceC5073b {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f59094b;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59095a;

    public /* synthetic */ f(int i10) {
        this.f59095a = i10;
    }

    public static boolean A(File file, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    try {
                        break;
                    } catch (IOException unused) {
                    }
                }
            }
            fileOutputStream.close();
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return true;
        } catch (IOException e11) {
            e = e11;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            throw th;
        }
    }

    public static final long A0(int i10, bl.c unit) {
        Intrinsics.d(unit, "unit");
        if (unit.compareTo(bl.c.f23222e) > 0) {
            return B0(i10, unit);
        }
        long h6 = A2.k.h(i10, unit, bl.c.f23219b);
        io.sentry.util.g gVar = C1543a.f23213b;
        long j10 = h6 << 1;
        int i11 = bl.b.f23218a;
        return j10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static long B(long j10, long j11, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j12 = j10 / j11;
        long j13 = j10 - (j11 * j12);
        if (j13 == 0) {
            return j12;
        }
        int i10 = ((int) ((j10 ^ j11) >> 63)) | 1;
        switch (AbstractC4037e.f50652a[roundingMode.ordinal()]) {
            case 1:
                jc.g.l(j13 == 0);
                return j12;
            case 2:
                return j12;
            case 3:
                if (i10 >= 0) {
                    return j12;
                }
                return j12 + i10;
            case 4:
                return j12 + i10;
            case 5:
                if (i10 <= 0) {
                    return j12;
                }
                return j12 + i10;
            case 6:
            case 7:
            case 8:
                long abs = Math.abs(j13);
                long abs2 = abs - (Math.abs(j11) - abs);
                if (abs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j12) == 0)) {
                        return j12;
                    }
                } else if (abs2 <= 0) {
                    return j12;
                }
                return j12 + i10;
            default:
                throw new AssertionError();
        }
    }

    public static final long B0(long j10, bl.c unit) {
        Intrinsics.d(unit, "unit");
        bl.c cVar = bl.c.f23219b;
        long h6 = A2.k.h(4611686018426999999L, cVar, unit);
        if ((-h6) <= j10 && j10 <= h6) {
            long h10 = A2.k.h(j10, unit, cVar);
            io.sentry.util.g gVar = C1543a.f23213b;
            long j11 = h10 << 1;
            int i10 = bl.b.f23218a;
            return j11;
        }
        bl.c cVar2 = bl.c.f23221d;
        if (unit.compareTo(cVar2) < 0) {
            return D(I.V(A2.k.g(j10, unit, cVar2), -4611686018427387903L, 4611686018427387903L));
        }
        long D10 = Mj.a.D(j10);
        if (j10 < -9223372036854775807L) {
            j10 = -9223372036854775807L;
        }
        return D(A2.k.i(Math.abs(j10), unit) * D10);
    }

    public static final C3255e C(String name) {
        Intrinsics.d(name, "name");
        return new C3255e(name);
    }

    public static String C0(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (k0(str.charAt(i10))) {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c2 = charArray[i10];
                    if (k0(c2)) {
                        charArray[i10] = (char) (c2 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    public static final long D(long j10) {
        long j11 = (j10 << 1) + 1;
        C1543a.f23213b.getClass();
        int i10 = bl.b.f23218a;
        return j11;
    }

    public static String D0(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt >= 'a' && charAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c2 = charArray[i10];
                    if (c2 >= 'a' && c2 <= 'z') {
                        charArray[i10] = (char) (c2 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    public static final W4.o E0(List schedulers, W4.o workSpec) {
        Intrinsics.d(schedulers, "schedulers");
        Intrinsics.d(workSpec, "workSpec");
        C0641h c0641h = workSpec.f17587e;
        boolean a2 = c0641h.a("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        boolean a10 = c0641h.a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
        boolean a11 = c0641h.a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
        if (a2 || !a10 || !a11) {
            return workSpec;
        }
        String str = workSpec.f17585c;
        C0640g c0640g = new C0640g(0);
        c0640g.c(c0641h.f11129a);
        LinkedHashMap linkedHashMap = c0640g.f11127a;
        linkedHashMap.put("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str);
        C0641h c0641h2 = new C0641h(linkedHashMap);
        I.Q1(c0641h2);
        return W4.o.b(workSpec, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", c0641h2, 0, 0L, 0, 0, 0L, 0, 33554411);
    }

    public static void F0(Parcel parcel, int i10, Bundle bundle, boolean z5) {
        if (bundle == null) {
            if (z5) {
                U0(parcel, i10, 0);
            }
        } else {
            int V0 = V0(i10, parcel);
            parcel.writeBundle(bundle);
            W0(V0, parcel);
        }
    }

    public static void G0(Parcel parcel, int i10, byte[] bArr, boolean z5) {
        if (bArr == null) {
            if (z5) {
                U0(parcel, i10, 0);
            }
        } else {
            int V0 = V0(i10, parcel);
            parcel.writeByteArray(bArr);
            W0(V0, parcel);
        }
    }

    public static void H0(Parcel parcel, int i10, byte[][] bArr) {
        if (bArr == null) {
            return;
        }
        int V0 = V0(i10, parcel);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        W0(V0, parcel);
    }

    public static void I0(Parcel parcel, int i10, Float f6) {
        if (f6 == null) {
            return;
        }
        U0(parcel, i10, 4);
        parcel.writeFloat(f6.floatValue());
    }

    public static void J0(Parcel parcel, int i10, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int V0 = V0(i10, parcel);
        parcel.writeStrongBinder(iBinder);
        W0(V0, parcel);
    }

    public static void K0(Parcel parcel, int i10, int[] iArr, boolean z5) {
        if (iArr == null) {
            if (z5) {
                U0(parcel, i10, 0);
            }
        } else {
            int V0 = V0(i10, parcel);
            parcel.writeIntArray(iArr);
            W0(V0, parcel);
        }
    }

    public static void L0(Parcel parcel, int i10, List list) {
        if (list == null) {
            return;
        }
        int V0 = V0(i10, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeInt(((Integer) list.get(i11)).intValue());
        }
        W0(V0, parcel);
    }

    public static SharedPreferences N(Context context) {
        SharedPreferencesC4562b sharedPreferencesC4562b;
        Intrinsics.d(context, "context");
        SharedPreferencesC4562b sharedPreferencesC4562b2 = lh.j.f51474d;
        if (sharedPreferencesC4562b2 != null) {
            return sharedPreferencesC4562b2;
        }
        synchronized (lh.j.f51475e) {
            sharedPreferencesC4562b = lh.j.f51474d;
            if (sharedPreferencesC4562b == null) {
                String a2 = AbstractC4563c.a(AbstractC4563c.f53833a);
                Intrinsics.c(a2, "getOrCreate(...)");
                sharedPreferencesC4562b = SharedPreferencesC4562b.a(context, "tkn", a2);
                lh.j.f51474d = sharedPreferencesC4562b;
            }
        }
        return sharedPreferencesC4562b;
    }

    public static void N0(Parcel parcel, int i10, Long l10) {
        if (l10 == null) {
            return;
        }
        U0(parcel, i10, 8);
        parcel.writeLong(l10.longValue());
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:92)
        	at jadx.core.dex.visitors.regions.TernaryMod.replaceWithTernary(TernaryMod.java:340)
        	at jadx.core.dex.visitors.regions.TernaryMod.processOneBranchTernary(TernaryMod.java:272)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:77)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:57)
        */
    public static boolean O(java.lang.String r6, java.lang.String r7) {
        /*
            int r0 = r6.length()
            if (r6 != r7) goto L7
            goto L31
        L7:
            int r1 = r7.length()
            r2 = 0
            if (r0 == r1) goto Lf
            goto L30
        Lf:
            r1 = r2
        L10:
            if (r1 >= r0) goto L31
            char r3 = r6.charAt(r1)
            char r4 = r7.charAt(r1)
            if (r3 != r4) goto L1d
            goto L2d
        L1d:
            r3 = r3 | 32
            int r3 = r3 + (-97)
            char r3 = (char) r3
            r5 = 26
            if (r3 >= r5) goto L30
            r4 = r4 | 32
            int r4 = r4 + (-97)
            char r4 = (char) r4
            if (r3 != r4) goto L30
        L2d:
            int r1 = r1 + 1
            goto L10
        L30:
            return r2
        L31:
            r6 = 1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: za.f.O(java.lang.String, java.lang.String):boolean");
    }

    public static void O0(Parcel parcel, int i10, Parcelable parcelable, int i11) {
        if (parcelable == null) {
            return;
        }
        int V0 = V0(i10, parcel);
        parcelable.writeToParcel(parcel, i11);
        W0(V0, parcel);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ea, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.getClass().getSimpleName(), (java.lang.String) r9.get(r9.size() - 1)) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r9, r4) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0167, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r9, r5) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0192, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r9, r5) == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01c8, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r9, r1) == false) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList P(android.view.View r6, java.util.List r7, int r8, int r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za.f.P(android.view.View, java.util.List, int, int, java.lang.String):java.util.ArrayList");
    }

    public static void P0(Parcel parcel, int i10, String str, boolean z5) {
        if (str == null) {
            if (z5) {
                U0(parcel, i10, 0);
            }
        } else {
            int V0 = V0(i10, parcel);
            parcel.writeString(str);
            W0(V0, parcel);
        }
    }

    public static ArrayList Q(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        if (childCount > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                View childAt = viewGroup.getChildAt(i10);
                if (childAt.getVisibility() == 0) {
                    arrayList.add(childAt);
                }
                if (i11 >= childCount) {
                    break;
                }
                i10 = i11;
            }
        }
        return arrayList;
    }

    public static void Q0(Parcel parcel, int i10, String[] strArr, boolean z5) {
        if (strArr == null) {
            if (z5) {
                U0(parcel, i10, 0);
            }
        } else {
            int V0 = V0(i10, parcel);
            parcel.writeStringArray(strArr);
            W0(V0, parcel);
        }
    }

    public static final C3255e R(String name) {
        Intrinsics.d(name, "name");
        return new C3255e(name);
    }

    public static void R0(Parcel parcel, int i10, List list) {
        if (list == null) {
            return;
        }
        int V0 = V0(i10, parcel);
        parcel.writeStringList(list);
        W0(V0, parcel);
    }

    public static EnumC0621q S(int i10) {
        EnumC0621q[] valuesCustom = EnumC0621q.valuesCustom();
        int length = valuesCustom.length;
        int i11 = 0;
        while (i11 < length) {
            EnumC0621q enumC0621q = valuesCustom[i11];
            i11++;
            if (enumC0621q.f10704a == i10) {
                return enumC0621q;
            }
        }
        return EnumC0621q.Unknown;
    }

    public static void S0(Parcel parcel, int i10, Parcelable[] parcelableArr, int i11) {
        if (parcelableArr == null) {
            return;
        }
        int V0 = V0(i10, parcel);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i11);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        W0(V0, parcel);
    }

    public static long T(long j10, long j11) {
        jc.g.k(j10, "a");
        jc.g.k(j11, "b");
        if (j10 == 0) {
            return j11;
        }
        if (j11 == 0) {
            return j10;
        }
        int numberOfTrailingZeros = Long.numberOfTrailingZeros(j10);
        long j12 = j10 >> numberOfTrailingZeros;
        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(j11);
        long j13 = j11 >> numberOfTrailingZeros2;
        while (j12 != j13) {
            long j14 = j12 - j13;
            long j15 = (j14 >> 63) & j14;
            long j16 = (j14 - j15) - j15;
            j13 += j15;
            j12 = j16 >> Long.numberOfTrailingZeros(j16);
        }
        return j12 << Math.min(numberOfTrailingZeros, numberOfTrailingZeros2);
    }

    public static void T0(Parcel parcel, int i10, List list) {
        if (list == null) {
            return;
        }
        int V0 = V0(i10, parcel);
        int size = list.size();
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            Parcelable parcelable = (Parcelable) list.get(i11);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        W0(V0, parcel);
    }

    public static B U(String str) {
        if (Intrinsics.areEqual(str, "http/1.0")) {
            return B.HTTP_1_0;
        }
        if (Intrinsics.areEqual(str, "http/1.1")) {
            return B.HTTP_1_1;
        }
        if (Intrinsics.areEqual(str, "h2_prior_knowledge")) {
            return B.H2_PRIOR_KNOWLEDGE;
        }
        if (Intrinsics.areEqual(str, "h2")) {
            return B.HTTP_2;
        }
        if (Intrinsics.areEqual(str, "spdy/3.1")) {
            return B.SPDY_3;
        }
        if (Intrinsics.areEqual(str, "quic")) {
            return B.QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    public static void U0(Parcel parcel, int i10, int i11) {
        parcel.writeInt(i10 | (i11 << 16));
    }

    public static int V0(int i10, Parcel parcel) {
        parcel.writeInt(i10 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static long W(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? F1.a.d(packageInfo) : packageInfo.versionCode;
    }

    public static void W0(int i10, Parcel parcel) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i10 - 4);
        parcel.writeInt(dataPosition - i10);
        parcel.setDataPosition(dataPosition);
    }

    public static final KSerializer Z(KSerializer kSerializer) {
        Intrinsics.d(kSerializer, "<this>");
        return kSerializer.getDescriptor().b() ? kSerializer : new C5149f0(kSerializer);
    }

    public static Object b0(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return A5.e.d(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static File d0(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i10 = 0; i10 < 100; i10++) {
            File file = new File(cacheDir, str + i10);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static boolean f0(Context context) {
        io.sentry.util.a.p(context, "The application context is required.");
        return context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0;
    }

    public static int g0(int i10) {
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 8) {
            return 3;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 32) {
            return 5;
        }
        if (i10 == 64) {
            return 6;
        }
        if (i10 == 128) {
            return 7;
        }
        if (i10 == 256) {
            return 8;
        }
        if (i10 == 512) {
            return 9;
        }
        throw new IllegalArgumentException(j0.f.f(i10, "type needs to be >= FIRST and <= LAST, type="));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int h0(String str) {
        char c2;
        if (str == null) {
            return -1;
        }
        String p10 = E.p(str);
        p10.getClass();
        switch (p10.hashCode()) {
            case -2123537834:
                if (p10.equals("audio/eac3-joc")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -1662384011:
                if (p10.equals("video/mp2p")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -1662384007:
                if (p10.equals("video/mp2t")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1662095187:
                if (p10.equals("video/webm")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -1606874997:
                if (p10.equals("audio/amr-wb")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -1487656890:
                if (p10.equals("image/avif")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case -1487464693:
                if (p10.equals("image/heic")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -1487464690:
                if (p10.equals("image/heif")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -1487394660:
                if (p10.equals("image/jpeg")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -1487018032:
                if (p10.equals("image/webp")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case -1248337486:
                if (p10.equals("application/mp4")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case -1079884372:
                if (p10.equals("video/x-msvideo")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case -1004728940:
                if (p10.equals("text/vtt")) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case -879272239:
                if (p10.equals("image/bmp")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            case -879258763:
                if (p10.equals("image/png")) {
                    c2 = 14;
                    break;
                }
                c2 = 65535;
                break;
            case -387023398:
                if (p10.equals("audio/x-matroska")) {
                    c2 = 15;
                    break;
                }
                c2 = 65535;
                break;
            case -43467528:
                if (p10.equals("application/webm")) {
                    c2 = 16;
                    break;
                }
                c2 = 65535;
                break;
            case 13915911:
                if (p10.equals("video/x-flv")) {
                    c2 = 17;
                    break;
                }
                c2 = 65535;
                break;
            case 187078296:
                if (p10.equals("audio/ac3")) {
                    c2 = 18;
                    break;
                }
                c2 = 65535;
                break;
            case 187078297:
                if (p10.equals("audio/ac4")) {
                    c2 = 19;
                    break;
                }
                c2 = 65535;
                break;
            case 187078669:
                if (p10.equals("audio/amr")) {
                    c2 = 20;
                    break;
                }
                c2 = 65535;
                break;
            case 187090232:
                if (p10.equals("audio/mp4")) {
                    c2 = 21;
                    break;
                }
                c2 = 65535;
                break;
            case 187091926:
                if (p10.equals("audio/ogg")) {
                    c2 = 22;
                    break;
                }
                c2 = 65535;
                break;
            case 187099443:
                if (p10.equals("audio/wav")) {
                    c2 = 23;
                    break;
                }
                c2 = 65535;
                break;
            case 1331848029:
                if (p10.equals("video/mp4")) {
                    c2 = 24;
                    break;
                }
                c2 = 65535;
                break;
            case 1503095341:
                if (p10.equals("audio/3gpp")) {
                    c2 = 25;
                    break;
                }
                c2 = 65535;
                break;
            case 1504578661:
                if (p10.equals("audio/eac3")) {
                    c2 = 26;
                    break;
                }
                c2 = 65535;
                break;
            case 1504619009:
                if (p10.equals("audio/flac")) {
                    c2 = 27;
                    break;
                }
                c2 = 65535;
                break;
            case 1504824762:
                if (p10.equals("audio/midi")) {
                    c2 = 28;
                    break;
                }
                c2 = 65535;
                break;
            case 1504831518:
                if (p10.equals("audio/mpeg")) {
                    c2 = 29;
                    break;
                }
                c2 = 65535;
                break;
            case 1505118770:
                if (p10.equals("audio/webm")) {
                    c2 = 30;
                    break;
                }
                c2 = 65535;
                break;
            case 2039520277:
                if (p10.equals("video/x-matroska")) {
                    c2 = 31;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
        }
        return -1;
    }

    public static int i0(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public static final C3255e j0(String name) {
        Intrinsics.d(name, "name");
        return new C3255e(name);
    }

    public static boolean k0(char c2) {
        return c2 >= 'A' && c2 <= 'Z';
    }

    public static v1.m l0(Aj.k context, Function2 function2) {
        H h6 = H.f42932a;
        Intrinsics.d(context, "context");
        return Vb.c.B(new C0649p(context, h6, function2));
    }

    public static final C3255e m0(String name) {
        Intrinsics.d(name, "name");
        return new C3255e(name);
    }

    public static MappedByteBuffer n0(Context context, Uri uri) {
        ParcelFileDescriptor openFileDescriptor;
        try {
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
        } catch (IOException unused) {
        }
        if (openFileDescriptor == null) {
            if (openFileDescriptor != null) {
                openFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                openFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x01ca, code lost:
    
        if (r8 == r24.length()) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01d2, code lost:
    
        if (r24.charAt(r8) != 'S') goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01d4, code lost:
    
        r2 = (r13 * 1000000000) + r14;
        r4 = r10;
        r13 = bl.c.f23222e;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01e4, code lost:
    
        switch(r13.ordinal()) {
            case 0: goto L137;
            case 1: goto L136;
            case 2: goto L135;
            case 3: goto L134;
            case 4: goto L133;
            case 5: goto L132;
            case 6: goto L131;
            default: goto L212;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01ff, code lost:
    
        r13 = 0.0864d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0228, code lost:
    
        r13 = Mj.a.S(r2 * r13) * r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0205, code lost:
    
        r13 = 0.0036d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x020b, code lost:
    
        r13 = 6.0E-5d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0211, code lost:
    
        r13 = 1.0E-6d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0217, code lost:
    
        r13 = 1.0E-9d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x021d, code lost:
    
        r13 = 1.0E-12d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0223, code lost:
    
        r13 = 1.0E-15d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x01fe, code lost:
    
        throw new java.lang.IllegalStateException(("Unknown unit: " + r13).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0117, code lost:
    
        throw new java.lang.IllegalArgumentException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0101, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e0, code lost:
    
        if (r8 >= r24.length()) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e2, code lost:
    
        r4 = r24.charAt(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e8, code lost:
    
        if ('0' > r4) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ec, code lost:
    
        if (r4 >= ':') goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ee, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f5, code lost:
    
        if (r8 == r24.length()) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f9, code lost:
    
        if (r3 == '+') goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fd, code lost:
    
        if (r3 == '-') goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ff, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0105, code lost:
    
        if (r8 == (r20 + r3)) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0107, code lost:
    
        r18 = r7.f23240a;
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x019f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0169 A[LOOP:5: B:77:0x0167->B:78:0x0169, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a6 A[LOOP:7: B:90:0x01a4->B:91:0x01a6, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long q0(java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: za.f.q0(java.lang.String):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009b A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:12:0x0026, B:14:0x0029, B:17:0x009b, B:23:0x0037, B:45:0x006f, B:47:0x0072, B:48:0x0084, B:51:0x007d, B:37:0x005c, B:39:0x005f, B:34:0x0096, B:27:0x0085, B:29:0x0088), top: B:3:0x0003, inners: #3, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized za.o r0() {
        /*
            java.lang.Class<za.f> r0 = za.f.class
            monitor-enter(r0)
            android.content.Context r1 = ya.o.a()     // Catch: java.lang.Throwable -> L33
            r2 = 0
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.FileInputStream r3 = r1.openFileInput(r3)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50 java.io.FileNotFoundException -> L53
            java.lang.String r4 = "context.openFileInput(PERSISTED_EVENTS_FILENAME)"
            kotlin.jvm.internal.Intrinsics.c(r3, r4)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50 java.io.FileNotFoundException -> L53
            gi.F r4 = new gi.F     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50 java.io.FileNotFoundException -> L53
            java.io.BufferedInputStream r5 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50 java.io.FileNotFoundException -> L53
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50 java.io.FileNotFoundException -> L53
            r3 = 1
            r4.<init>(r3, r5)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50 java.io.FileNotFoundException -> L53
            java.lang.Object r3 = r4.readObject()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42 java.io.FileNotFoundException -> L85
            if (r3 == 0) goto L44
            za.o r3 = (za.o) r3     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42 java.io.FileNotFoundException -> L85
            P4.y.B(r4)     // Catch: java.lang.Throwable -> L33
            java.lang.String r2 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r2)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            r1.delete()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L36
            goto L3e
        L33:
            r1 = move-exception
            goto La2
        L36:
            r1 = move-exception
            java.lang.String r2 = "za.f"
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            android.util.Log.w(r2, r4, r1)     // Catch: java.lang.Throwable -> L33
        L3e:
            r2 = r3
            goto L99
        L40:
            r2 = move-exception
            goto L6f
        L42:
            r3 = move-exception
            goto L55
        L44:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42 java.io.FileNotFoundException -> L85
            java.lang.String r5 = "null cannot be cast to non-null type com.facebook.appevents.PersistedEvents"
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42 java.io.FileNotFoundException -> L85
            throw r3     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42 java.io.FileNotFoundException -> L85
        L4c:
            r3 = move-exception
            r4 = r2
            r2 = r3
            goto L6f
        L50:
            r3 = move-exception
            r4 = r2
            goto L55
        L53:
            r4 = r2
            goto L85
        L55:
            java.lang.String r5 = "za.f"
            java.lang.String r6 = "Got unexpected exception while reading events: "
            android.util.Log.w(r5, r6, r3)     // Catch: java.lang.Throwable -> L40
            P4.y.B(r4)     // Catch: java.lang.Throwable -> L33
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r3)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L69
            r1.delete()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L69
            goto L99
        L69:
            r1 = move-exception
            java.lang.String r3 = "za.f"
        L6c:
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            goto L96
        L6f:
            P4.y.B(r4)     // Catch: java.lang.Throwable -> L33
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r3)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L7c
            r1.delete()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L7c
            goto L84
        L7c:
            r1 = move-exception
            java.lang.String r3 = "za.f"
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            android.util.Log.w(r3, r4, r1)     // Catch: java.lang.Throwable -> L33
        L84:
            throw r2     // Catch: java.lang.Throwable -> L33
        L85:
            P4.y.B(r4)     // Catch: java.lang.Throwable -> L33
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r3)     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L92
            r1.delete()     // Catch: java.lang.Throwable -> L33 java.lang.Exception -> L92
            goto L99
        L92:
            r1 = move-exception
            java.lang.String r3 = "za.f"
            goto L6c
        L96:
            android.util.Log.w(r3, r4, r1)     // Catch: java.lang.Throwable -> L33
        L99:
            if (r2 != 0) goto La0
            za.o r2 = new za.o     // Catch: java.lang.Throwable -> L33
            r2.<init>()     // Catch: java.lang.Throwable -> L33
        La0:
            monitor-exit(r0)
            return r2
        La2:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L33
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: za.f.r0():za.o");
    }

    public static long s0(long j10, long j11) {
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(~j11) + Long.numberOfLeadingZeros(j11) + Long.numberOfLeadingZeros(~j10) + Long.numberOfLeadingZeros(j10);
        if (numberOfLeadingZeros > 65) {
            return j10 * j11;
        }
        long j12 = ((j10 ^ j11) >>> 63) + Long.MAX_VALUE;
        if (!((numberOfLeadingZeros < 64) | ((j11 == Long.MIN_VALUE) & (j10 < 0)))) {
            long j13 = j10 * j11;
            if (j10 == 0 || j13 / j10 == j11) {
                return j13;
            }
        }
        return j12;
    }

    public static final void t0(o oVar) {
        ObjectOutputStream objectOutputStream;
        Context a2 = ya.o.a();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(a2.openFileOutput("AppEventsLogger.persistedevents", 0)));
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            objectOutputStream.writeObject(oVar);
            y.B(objectOutputStream);
        } catch (Throwable th3) {
            th = th3;
            objectOutputStream2 = objectOutputStream;
            try {
                Log.w("za.f", "Got unexpected exception while persisting events: ", th);
                try {
                    a2.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception unused) {
                }
            } finally {
                y.B(objectOutputStream2);
            }
        }
    }

    public static final long u(long j10, long j11) {
        if (j10 != 4611686018427387903L && j10 != -4611686018427387903L) {
            return (j11 == 4611686018427387903L || j11 == -4611686018427387903L) ? j11 : I.V(j10 + j11, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j11 || j11 >= 4611686018427387903L) && (j11 ^ j10) < 0) {
            return 9223372036854759646L;
        }
        return j10;
    }

    public static void u0(Sh.f binaryMessenger, final C4301n c4301n) {
        Sh.n gVar;
        C c2;
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        if (c4301n == null || (c2 = c4301n.f51948a) == null || (gVar = c2.e()) == null) {
            gVar = new defpackage.g(9);
        }
        Sh.n nVar = gVar;
        Object obj = null;
        X x10 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.CookieManager.instance", nVar, obj, 3);
        if (c4301n != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: mi.K
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    switch (i10) {
                        case 0:
                            AbstractC4269L abstractC4269L = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((C4301n) abstractC4269L).f51948a.f5825c).a(((Long) obj3).longValue(), CookieManager.getInstance());
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4269L abstractC4269L2 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                ((C4301n) abstractC4269L2).getClass();
                                cookieManager.setCookie(str, str2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            ai.i iVar = new ai.i(j10, 8);
                            ((C4301n) c4301n).getClass();
                            ((CookieManager) obj7).removeAllCookies(new C4299m(0, iVar));
                            break;
                        case 3:
                            AbstractC4269L abstractC4269L3 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj8 = list2.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj8;
                            Object obj9 = list2.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj9;
                            Object obj10 = list2.get(2);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                ((C4301n) abstractC4269L3).getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, booleanValue);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        default:
                            AbstractC4269L abstractC4269L4 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj11 = list3.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager3 = (CookieManager) obj11;
                            Object obj12 = list3.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj12;
                            try {
                                ((C4301n) abstractC4269L4).getClass();
                                J13 = kotlin.collections.o.h(cookieManager3.getCookie(str3));
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setCookie", nVar, obj, 3);
        if (c4301n != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: mi.K
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    switch (i11) {
                        case 0:
                            AbstractC4269L abstractC4269L = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((C4301n) abstractC4269L).f51948a.f5825c).a(((Long) obj3).longValue(), CookieManager.getInstance());
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4269L abstractC4269L2 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                ((C4301n) abstractC4269L2).getClass();
                                cookieManager.setCookie(str, str2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            ai.i iVar = new ai.i(j10, 8);
                            ((C4301n) c4301n).getClass();
                            ((CookieManager) obj7).removeAllCookies(new C4299m(0, iVar));
                            break;
                        case 3:
                            AbstractC4269L abstractC4269L3 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj8 = list2.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj8;
                            Object obj9 = list2.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj9;
                            Object obj10 = list2.get(2);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                ((C4301n) abstractC4269L3).getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, booleanValue);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        default:
                            AbstractC4269L abstractC4269L4 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj11 = list3.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager3 = (CookieManager) obj11;
                            Object obj12 = list3.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj12;
                            try {
                                ((C4301n) abstractC4269L4).getClass();
                                J13 = kotlin.collections.o.h(cookieManager3.getCookie(str3));
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.CookieManager.removeAllCookies", nVar, obj, 3);
        if (c4301n != null) {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: mi.K
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    switch (i12) {
                        case 0:
                            AbstractC4269L abstractC4269L = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((C4301n) abstractC4269L).f51948a.f5825c).a(((Long) obj3).longValue(), CookieManager.getInstance());
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4269L abstractC4269L2 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                ((C4301n) abstractC4269L2).getClass();
                                cookieManager.setCookie(str, str2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            ai.i iVar = new ai.i(j10, 8);
                            ((C4301n) c4301n).getClass();
                            ((CookieManager) obj7).removeAllCookies(new C4299m(0, iVar));
                            break;
                        case 3:
                            AbstractC4269L abstractC4269L3 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj8 = list2.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj8;
                            Object obj9 = list2.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj9;
                            Object obj10 = list2.get(2);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                ((C4301n) abstractC4269L3).getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, booleanValue);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        default:
                            AbstractC4269L abstractC4269L4 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj11 = list3.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager3 = (CookieManager) obj11;
                            Object obj12 = list3.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj12;
                            try {
                                ((C4301n) abstractC4269L4).getClass();
                                J13 = kotlin.collections.o.h(cookieManager3.getCookie(str3));
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.CookieManager.setAcceptThirdPartyCookies", nVar, obj, 3);
        if (c4301n != null) {
            final int i13 = 3;
            x13.q(new Sh.b() { // from class: mi.K
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    switch (i13) {
                        case 0:
                            AbstractC4269L abstractC4269L = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((C4301n) abstractC4269L).f51948a.f5825c).a(((Long) obj3).longValue(), CookieManager.getInstance());
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4269L abstractC4269L2 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                ((C4301n) abstractC4269L2).getClass();
                                cookieManager.setCookie(str, str2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            ai.i iVar = new ai.i(j10, 8);
                            ((C4301n) c4301n).getClass();
                            ((CookieManager) obj7).removeAllCookies(new C4299m(0, iVar));
                            break;
                        case 3:
                            AbstractC4269L abstractC4269L3 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj8 = list2.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj8;
                            Object obj9 = list2.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj9;
                            Object obj10 = list2.get(2);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                ((C4301n) abstractC4269L3).getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, booleanValue);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        default:
                            AbstractC4269L abstractC4269L4 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj11 = list3.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager3 = (CookieManager) obj11;
                            Object obj12 = list3.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj12;
                            try {
                                ((C4301n) abstractC4269L4).getClass();
                                J13 = kotlin.collections.o.h(cookieManager3.getCookie(str3));
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.CookieManager.getCookies", nVar, obj, 3);
        if (c4301n == null) {
            x14.q(null);
        } else {
            final int i14 = 4;
            x14.q(new Sh.b() { // from class: mi.K
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    switch (i14) {
                        case 0:
                            AbstractC4269L abstractC4269L = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((C4301n) abstractC4269L).f51948a.f5825c).a(((Long) obj3).longValue(), CookieManager.getInstance());
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4269L abstractC4269L2 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager = (CookieManager) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj5;
                            Object obj6 = list.get(2);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                ((C4301n) abstractC4269L2).getClass();
                                cookieManager.setCookie(str, str2);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.CookieManager");
                            ai.i iVar = new ai.i(j10, 8);
                            ((C4301n) c4301n).getClass();
                            ((CookieManager) obj7).removeAllCookies(new C4299m(0, iVar));
                            break;
                        case 3:
                            AbstractC4269L abstractC4269L3 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj8 = list2.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager2 = (CookieManager) obj8;
                            Object obj9 = list2.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj9;
                            Object obj10 = list2.get(2);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj10).booleanValue();
                            try {
                                ((C4301n) abstractC4269L3).getClass();
                                cookieManager2.setAcceptThirdPartyCookies(webView, booleanValue);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        default:
                            AbstractC4269L abstractC4269L4 = c4301n;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj11 = list3.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.CookieManager");
                            CookieManager cookieManager3 = (CookieManager) obj11;
                            Object obj12 = list3.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj12;
                            try {
                                ((C4301n) abstractC4269L4).getClass();
                                J13 = kotlin.collections.o.h(cookieManager3.getCookie(str3));
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                    }
                }
            });
        }
    }

    public static void v(Appendable appendable, Object obj, Function1 function1) {
        Intrinsics.d(appendable, "<this>");
        if (function1 != null) {
            appendable.append((CharSequence) function1.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(obj.toString());
        }
    }

    public static void v0(Sh.f binaryMessenger, final N0 n02) {
        Sh.n gVar;
        C c2;
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        if (n02 == null || (c2 = n02.f52043a) == null || (gVar = c2.e()) == null) {
            gVar = new defpackage.g(9);
        }
        Sh.n nVar = gVar;
        Object obj = null;
        X x10 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.pigeon_defaultConstructor", nVar, obj, 3);
        if (n02 != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: mi.i0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    switch (i10) {
                        case 0:
                            AbstractC4294j0 abstractC4294j0 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((N0) abstractC4294j0).f52043a.f5825c).a(((Long) obj3).longValue(), new M0((N0) abstractC4294j0));
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4294j0 abstractC4294j02 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m02 = (M0) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((N0) abstractC4294j02).getClass();
                                m02.e(booleanValue);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4294j0 abstractC4294j03 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m03 = (M0) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj7).booleanValue();
                            try {
                                ((N0) abstractC4294j03).getClass();
                                m03.a(booleanValue2);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4294j0 abstractC4294j04 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj8 = list3.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m04 = (M0) obj8;
                            Object obj9 = list3.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((N0) abstractC4294j04).getClass();
                                m04.b(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4294j0 abstractC4294j05 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m05 = (M0) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((N0) abstractC4294j05).getClass();
                                m05.c(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        default:
                            AbstractC4294j0 abstractC4294j06 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj12 = list5.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m06 = (M0) obj12;
                            Object obj13 = list5.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((N0) abstractC4294j06).getClass();
                                m06.d(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnShowFileChooser", nVar, obj, 3);
        if (n02 != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: mi.i0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    switch (i11) {
                        case 0:
                            AbstractC4294j0 abstractC4294j0 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((N0) abstractC4294j0).f52043a.f5825c).a(((Long) obj3).longValue(), new M0((N0) abstractC4294j0));
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4294j0 abstractC4294j02 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m02 = (M0) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((N0) abstractC4294j02).getClass();
                                m02.e(booleanValue);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4294j0 abstractC4294j03 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m03 = (M0) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj7).booleanValue();
                            try {
                                ((N0) abstractC4294j03).getClass();
                                m03.a(booleanValue2);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4294j0 abstractC4294j04 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj8 = list3.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m04 = (M0) obj8;
                            Object obj9 = list3.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((N0) abstractC4294j04).getClass();
                                m04.b(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4294j0 abstractC4294j05 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m05 = (M0) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((N0) abstractC4294j05).getClass();
                                m05.c(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        default:
                            AbstractC4294j0 abstractC4294j06 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj12 = list5.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m06 = (M0) obj12;
                            Object obj13 = list5.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((N0) abstractC4294j06).getClass();
                                m06.d(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnConsoleMessage", nVar, obj, 3);
        if (n02 != null) {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: mi.i0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    switch (i12) {
                        case 0:
                            AbstractC4294j0 abstractC4294j0 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((N0) abstractC4294j0).f52043a.f5825c).a(((Long) obj3).longValue(), new M0((N0) abstractC4294j0));
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4294j0 abstractC4294j02 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m02 = (M0) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((N0) abstractC4294j02).getClass();
                                m02.e(booleanValue);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4294j0 abstractC4294j03 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m03 = (M0) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj7).booleanValue();
                            try {
                                ((N0) abstractC4294j03).getClass();
                                m03.a(booleanValue2);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4294j0 abstractC4294j04 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj8 = list3.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m04 = (M0) obj8;
                            Object obj9 = list3.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((N0) abstractC4294j04).getClass();
                                m04.b(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4294j0 abstractC4294j05 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m05 = (M0) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((N0) abstractC4294j05).getClass();
                                m05.c(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        default:
                            AbstractC4294j0 abstractC4294j06 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj12 = list5.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m06 = (M0) obj12;
                            Object obj13 = list5.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((N0) abstractC4294j06).getClass();
                                m06.d(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsAlert", nVar, obj, 3);
        if (n02 != null) {
            final int i13 = 3;
            x13.q(new Sh.b() { // from class: mi.i0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    switch (i13) {
                        case 0:
                            AbstractC4294j0 abstractC4294j0 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((N0) abstractC4294j0).f52043a.f5825c).a(((Long) obj3).longValue(), new M0((N0) abstractC4294j0));
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4294j0 abstractC4294j02 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m02 = (M0) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((N0) abstractC4294j02).getClass();
                                m02.e(booleanValue);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4294j0 abstractC4294j03 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m03 = (M0) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj7).booleanValue();
                            try {
                                ((N0) abstractC4294j03).getClass();
                                m03.a(booleanValue2);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4294j0 abstractC4294j04 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj8 = list3.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m04 = (M0) obj8;
                            Object obj9 = list3.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((N0) abstractC4294j04).getClass();
                                m04.b(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4294j0 abstractC4294j05 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m05 = (M0) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((N0) abstractC4294j05).getClass();
                                m05.c(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        default:
                            AbstractC4294j0 abstractC4294j06 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj12 = list5.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m06 = (M0) obj12;
                            Object obj13 = list5.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((N0) abstractC4294j06).getClass();
                                m06.d(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsConfirm", nVar, obj, 3);
        if (n02 != null) {
            final int i14 = 4;
            x14.q(new Sh.b() { // from class: mi.i0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    switch (i14) {
                        case 0:
                            AbstractC4294j0 abstractC4294j0 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((N0) abstractC4294j0).f52043a.f5825c).a(((Long) obj3).longValue(), new M0((N0) abstractC4294j0));
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4294j0 abstractC4294j02 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m02 = (M0) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((N0) abstractC4294j02).getClass();
                                m02.e(booleanValue);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4294j0 abstractC4294j03 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m03 = (M0) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj7).booleanValue();
                            try {
                                ((N0) abstractC4294j03).getClass();
                                m03.a(booleanValue2);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4294j0 abstractC4294j04 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj8 = list3.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m04 = (M0) obj8;
                            Object obj9 = list3.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((N0) abstractC4294j04).getClass();
                                m04.b(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4294j0 abstractC4294j05 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m05 = (M0) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((N0) abstractC4294j05).getClass();
                                m05.c(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        default:
                            AbstractC4294j0 abstractC4294j06 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj12 = list5.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m06 = (M0) obj12;
                            Object obj13 = list5.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((N0) abstractC4294j06).getClass();
                                m06.d(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.setSynchronousReturnValueForOnJsPrompt", nVar, obj, 3);
        if (n02 == null) {
            x15.q(null);
        } else {
            final int i15 = 5;
            x15.q(new Sh.b() { // from class: mi.i0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    switch (i15) {
                        case 0:
                            AbstractC4294j0 abstractC4294j0 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((N0) abstractC4294j0).f52043a.f5825c).a(((Long) obj3).longValue(), new M0((N0) abstractC4294j0));
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4294j0 abstractC4294j02 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m02 = (M0) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((N0) abstractC4294j02).getClass();
                                m02.e(booleanValue);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4294j0 abstractC4294j03 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m03 = (M0) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj7).booleanValue();
                            try {
                                ((N0) abstractC4294j03).getClass();
                                m03.a(booleanValue2);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4294j0 abstractC4294j04 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj8 = list3.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m04 = (M0) obj8;
                            Object obj9 = list3.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                ((N0) abstractC4294j04).getClass();
                                m04.b(booleanValue3);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4294j0 abstractC4294j05 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m05 = (M0) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                ((N0) abstractC4294j05).getClass();
                                m05.c(booleanValue4);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        default:
                            AbstractC4294j0 abstractC4294j06 = n02;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj12 = list5.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.WebChromeClientProxyApi.WebChromeClientImpl");
                            M0 m06 = (M0) obj12;
                            Object obj13 = list5.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                ((N0) abstractC4294j06).getClass();
                                m06.d(booleanValue5);
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                    }
                }
            });
        }
    }

    public static final C3255e w(String name) {
        Intrinsics.d(name, "name");
        return new C3255e(name);
    }

    public static int w0(int i10) {
        return (int) (Integer.rotateLeft((int) (i10 * (-862048943)), 15) * 461845907);
    }

    public static final void x(WorkDatabase workDatabase, C0635b configuration, P4.p pVar) {
        int i10;
        Intrinsics.d(workDatabase, "workDatabase");
        Intrinsics.d(configuration, "configuration");
        ArrayList f02 = CollectionsKt.f0(pVar);
        int i11 = 0;
        while (!f02.isEmpty()) {
            List list = ((P4.p) CollectionsKt.m0(f02)).f12314e;
            Intrinsics.c(list, "getWork(...)");
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i10 = 0;
            } else {
                Iterator it = list2.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (((N) it.next()).f11091b.f17592j.b() && (i10 = i10 + 1) < 0) {
                        CollectionsKt.B0();
                        throw null;
                    }
                }
            }
            i11 += i10;
        }
        if (i11 == 0) {
            return;
        }
        int intValue = ((Number) A2.k.O(workDatabase.g().f17614a, true, false, new W4.p(1))).intValue();
        int i12 = configuration.f11108j;
        if (intValue + i11 > i12) {
            throw new IllegalArgumentException(Rh.C.k(i11, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.", j0.f.k(i12, intValue, "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", ";\nalready enqueued count: ", ";\ncurrent enqueue operation count: ")));
        }
    }

    public static int x0(Object obj) {
        return w0(obj == null ? 0 : obj.hashCode());
    }

    public static long y(long j10, long j11) {
        long j12 = j10 + j11;
        jc.g.j(j10, j11, ((j10 ^ j11) < 0) | ((j10 ^ j12) >= 0));
        return j12;
    }

    public static final C3255e y0(String name) {
        Intrinsics.d(name, "name");
        return new C3255e(name);
    }

    public static boolean z(File file, Resources resources, int i10) {
        InputStream inputStream;
        try {
            inputStream = resources.openRawResource(i10);
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
        try {
            boolean A9 = A(file, inputStream);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
            return A9;
        } catch (Throwable th3) {
            th = th3;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public static final C3255e z0(String name) {
        Intrinsics.d(name, "name");
        return new C3255e(name);
    }

    public void E(SerialDescriptor descriptor, int i10, boolean z5) {
        Intrinsics.d(descriptor, "descriptor");
        G(descriptor, i10);
        o(z5);
    }

    public void F(SerialDescriptor descriptor, int i10, double d7) {
        Intrinsics.d(descriptor, "descriptor");
        G(descriptor, i10);
        e(d7);
    }

    public abstract void G(SerialDescriptor serialDescriptor, int i10);

    public Encoder H(C5165n0 descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        G(descriptor, i10);
        return i(descriptor.g(i10));
    }

    public void I(int i10, int i11, SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        G(descriptor, i10);
        r(i11);
    }

    public void J(SerialDescriptor descriptor, int i10, long j10) {
        Intrinsics.d(descriptor, "descriptor");
        G(descriptor, i10);
        j(j10);
    }

    public void K(SerialDescriptor descriptor, int i10, sl.i serializer, Object obj) {
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(serializer, "serializer");
        G(descriptor, i10);
        l(obj, serializer);
    }

    public void L(SerialDescriptor descriptor, int i10, String value) {
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(value, "value");
        G(descriptor, i10);
        t(value);
    }

    public void M(Object value) {
        Intrinsics.d(value, "value");
        StringBuilder sb2 = new StringBuilder("Non-serializable ");
        Class<?> cls = value.getClass();
        x xVar = w.f50902a;
        sb2.append(xVar.b(cls));
        sb2.append(" is not supported by ");
        sb2.append(xVar.b(getClass()));
        sb2.append(" encoder");
        throw new sl.h(sb2.toString());
    }

    public abstract void M0(int i10, int i11, byte[] bArr);

    public abstract Object V(String str);

    public abstract String X();

    public boolean Y() {
        return Boolean.TRUE.equals(V("noResult"));
    }

    public InterfaceC5073b a(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        return this;
    }

    public abstract oh.d a0();

    @Override // oh.d
    public void b(Object obj, String str) {
        a0().b(obj, str);
    }

    public void c(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
    }

    public nh.q c0() {
        return new nh.q((String) V("sql"), (List) V("arguments"));
    }

    public void e(double d7) {
        M(Double.valueOf(d7));
    }

    public abstract boolean e0();

    public void f(byte b7) {
        M(Byte.valueOf(b7));
    }

    public void g(SerialDescriptor descriptor, int i10, sl.i serializer, Object obj) {
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(serializer, "serializer");
        G(descriptor, i10);
        if (serializer.getDescriptor().b()) {
            l(obj, serializer);
        } else if (obj == null) {
            m();
        } else {
            l(obj, serializer);
        }
    }

    public void h(SerialDescriptor enumDescriptor, int i10) {
        Intrinsics.d(enumDescriptor, "enumDescriptor");
        M(Integer.valueOf(i10));
    }

    public abstract Encoder i(SerialDescriptor serialDescriptor);

    public void j(long j10) {
        M(Long.valueOf(j10));
    }

    public void n(short s6) {
        M(Short.valueOf(s6));
    }

    public void o(boolean z5) {
        M(Boolean.valueOf(z5));
    }

    public abstract void o0(Throwable th2);

    public void p(float f6) {
        M(Float.valueOf(f6));
    }

    public abstract void p0(X x10);

    public void q(char c2) {
        M(Character.valueOf(c2));
    }

    public void r(int i10) {
        M(Integer.valueOf(i10));
    }

    @Override // oh.d
    public void success(Object obj) {
        a0().success(obj);
    }

    public void t(String value) {
        Intrinsics.d(value, "value");
        M(value);
    }

    public String toString() {
        switch (this.f59095a) {
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return X() + " " + ((String) V("sql")) + " " + ((List) V("arguments"));
            default:
                return super.toString();
        }
    }
}
