package Fi;

import D4.AbstractC0257e;
import F.Z;
import I6.C0510c;
import L.C0563f;
import L.ViewOnAttachStateChangeListenerC0559b;
import Mk.C0604d;
import ac.AbstractC1141b;
import ak.AbstractC1204w;
import ak.InterfaceC1160D;
import ak.InterfaceC1164H;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.compose.ui.platform.AndroidComposeView;
import c3.f0;
import c3.g0;
import c3.n0;
import com.adjust.sdk.Constants;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.internal.zab;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.adapter.internal.AvailableCode;
import h0.H0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mk.C4330d;
import nf.C4430a;
import q1.C4631c;
import r0.AbstractC4681f;
import tc.C4874j;
import tc.InterfaceC4873i;
import x8.AbstractC5192a;
import y.C5276t;
import z2.AbstractC5381g;
import z2.S;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes.dex */
public class N implements Mi.p, I6.r, C6.b, RemoteCall, L6.k, L2.j, Mk.e, InstallReferrerStateListener, InterfaceC4873i, f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5206a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5207b;

    public /* synthetic */ N(int i10, char c2) {
        this.f5206a = i10;
    }

    public static L.x F(N n, int i10) {
        K.s sVar = (K.s) n.f5207b;
        AbstractC4681f j10 = C4430a.j();
        Function1 e10 = j10 != null ? j10.e() : null;
        AbstractC4681f n3 = C4430a.n(j10);
        try {
            K.n nVar = (K.n) ((H0) sVar.f8752f).getValue();
            C4430a.r(j10, n3, e10);
            L.z zVar = sVar.f8760p;
            long j11 = nVar.f8718j;
            boolean z5 = sVar.f8750d;
            Z z6 = new Z(i10, nVar);
            A6.c cVar = zVar.f9510c;
            if (cVar == null) {
                return C0563f.f9463a;
            }
            com.google.android.gms.auth.api.signin.internal.i iVar = zVar.f9509b;
            L.L l10 = (L.L) cVar.f657d;
            boolean z10 = l10 instanceof ViewOnAttachStateChangeListenerC0559b;
            L.J j12 = new L.J(cVar, i10, iVar, z6);
            j12.f9428d = new C4631c(j11);
            if (!z10) {
                l10.a(j12);
            } else if (z5) {
                ViewOnAttachStateChangeListenerC0559b viewOnAttachStateChangeListenerC0559b = (ViewOnAttachStateChangeListenerC0559b) l10;
                viewOnAttachStateChangeListenerC0559b.f9448b.add(new L.O(1, j12));
                if (!viewOnAttachStateChangeListenerC0559b.f9449c) {
                    viewOnAttachStateChangeListenerC0559b.f9449c = true;
                    viewOnAttachStateChangeListenerC0559b.f9447a.post(viewOnAttachStateChangeListenerC0559b);
                }
            } else {
                ViewOnAttachStateChangeListenerC0559b viewOnAttachStateChangeListenerC0559b2 = (ViewOnAttachStateChangeListenerC0559b) l10;
                viewOnAttachStateChangeListenerC0559b2.f9448b.add(new L.O(0, j12));
                if (!viewOnAttachStateChangeListenerC0559b2.f9449c) {
                    viewOnAttachStateChangeListenerC0559b2.f9449c = true;
                    viewOnAttachStateChangeListenerC0559b2.f9447a.post(viewOnAttachStateChangeListenerC0559b2);
                }
            }
            AbstractC0257e.p(i10, "compose:lazy:schedule_prefetch:index");
            return j12;
        } catch (Throwable th2) {
            C4430a.r(j10, n3, e10);
            throw th2;
        }
    }

    public static void z(N n, N n3) {
        if (n == n3) {
            return;
        }
        if (n3 != null) {
            n3.getClass();
        }
        if (n != null) {
            n.getClass();
        }
    }

    @Override // L2.j
    public boolean A() {
        return true;
    }

    public boolean B(String str) {
        return false;
    }

    @Override // L2.j
    public long C() {
        return 0L;
    }

    @Override // L2.j
    public long D(long j10, long j11) {
        return 1L;
    }

    public InterfaceC1186e E(gk.r javaClass) {
        Intrinsics.d(javaClass, "javaClass");
        C5432c d7 = javaClass.d();
        Class cls = javaClass.f45513a;
        Class<?> declaringClass = cls.getDeclaringClass();
        gk.r rVar = declaringClass != null ? new gk.r(declaringClass) : null;
        if (rVar != null) {
            InterfaceC1186e E10 = E(rVar);
            Jk.o L02 = E10 != null ? E10.L0() : null;
            InterfaceC1188g b7 = L02 != null ? L02.b(C5435f.e(cls.getSimpleName()), ik.b.f47210h) : null;
            if (b7 instanceof InterfaceC1186e) {
                return (InterfaceC1186e) b7;
            }
        } else {
            nk.q qVar = (nk.q) CollectionsKt.L(CollectionsKt.X(((C4330d) this.f5207b).c(d7.e())));
            if (qVar != null) {
                nk.v vVar = qVar.f53272k.f53223d;
                vVar.getClass();
                return vVar.v(C5435f.e(cls.getSimpleName()), javaClass);
            }
        }
        return null;
    }

    public void G(Object obj) {
        ((Jd.i) this.f5207b).i(obj);
    }

    @Override // Mi.p
    public void G0(String name, Iterable values) {
        int collectionSizeOrDefault;
        Intrinsics.d(name, "name");
        Intrinsics.d(values, "values");
        q qVar = (q) this.f5207b;
        String e10 = AbstractC0378c.e(name, false);
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(values, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = values.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Intrinsics.d(str, "<this>");
            arrayList.add(AbstractC0378c.e(str, true));
        }
        qVar.G0(e10, arrayList);
    }

    public void H(Exception exc) {
        ((Jd.i) this.f5207b).j(exc);
    }

    @Override // I6.r
    public I6.q R0(I6.w wVar) {
        switch (this.f5206a) {
            case 6:
                return new C0510c(1, (I6.z) this.f5207b);
            default:
                return new J6.a((N) this.f5207b);
        }
    }

    @Override // L2.j
    public long a(long j10) {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        C4874j c4874j = (C4874j) obj2;
        Api api = Kb.h.m;
        Kb.d dVar = (Kb.d) ((Kb.a) obj).getService();
        zab zabVar = (zab) this.f5207b;
        dVar.getClass();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(dVar.f18701q);
        int i10 = AbstractC1141b.f19905a;
        obtain.writeInt(1);
        zabVar.writeToParcel(obtain, 0);
        try {
            dVar.f18700b.transact(1, obtain, null, 1);
            obtain.recycle();
            c4874j.b(null);
        } catch (Throwable th2) {
            obtain.recycle();
            throw th2;
        }
    }

    @Override // L6.k
    public int c() {
        return (n() << 8) | n();
    }

    @Override // Mi.p
    public Set d() {
        return ((Mi.q) AbstractC5192a.m((q) this.f5207b)).d();
    }

    @Override // L2.j
    public long e(long j10, long j11) {
        return j11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // C6.b
    public boolean f(Object obj, File file, C6.i iVar) {
        InputStream inputStream = (InputStream) obj;
        F6.f fVar = (F6.f) this.f5207b;
        byte[] bArr = (byte[]) fVar.o(65536, byte[].class);
        boolean z5 = false;
        ?? r22 = 0;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        r22 = -1;
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, read);
                    } catch (IOException unused) {
                        fileOutputStream = fileOutputStream2;
                        Log.isLoggable("StreamEncoder", 3);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        fVar.s(bArr);
                        r22 = fileOutputStream;
                        return z5;
                    } catch (Throwable th2) {
                        th = th2;
                        r22 = fileOutputStream2;
                        if (r22 != 0) {
                            try {
                                r22.close();
                            } catch (IOException unused3) {
                            }
                        }
                        fVar.s(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused4) {
                }
                fVar.s(bArr);
                z5 = true;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException unused5) {
        }
        return z5;
    }

    @Override // L2.j
    public long g(long j10, long j11) {
        return 0L;
    }

    @Override // L2.j
    public long h(long j10, long j11) {
        return -9223372036854775807L;
    }

    @Override // L2.j
    public M2.j i(long j10) {
        return (M2.j) this.f5207b;
    }

    @Override // c3.f0
    public void j(g0 g0Var) {
        P2.k kVar = (P2.k) this.f5207b;
        kVar.f12107q.j(kVar);
    }

    @Override // Mk.e
    public C0604d k(C5431b classId) {
        C0604d k10;
        Intrinsics.d(classId, "classId");
        InterfaceC1164H interfaceC1164H = (InterfaceC1164H) this.f5207b;
        C5432c g8 = classId.g();
        Intrinsics.c(g8, "classId.packageFqName");
        Iterator it = AbstractC1204w.i(interfaceC1164H, g8).iterator();
        while (it.hasNext()) {
            InterfaceC1160D interfaceC1160D = (InterfaceC1160D) it.next();
            if ((interfaceC1160D instanceof Nk.d) && (k10 = ((Nk.d) interfaceC1160D).f10853i.k(classId)) != null) {
                return k10;
            }
        }
        return null;
    }

    @Override // L6.k
    public int l(int i10, byte[] bArr) {
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10 && (i12 = ((InputStream) this.f5207b).read(bArr, i11, i10 - i11)) != -1) {
            i11 += i12;
        }
        if (i11 == 0 && i12 == -1) {
            throw new L6.j();
        }
        return i11;
    }

    @Override // L2.j
    public long m(long j10, long j11) {
        return 0L;
    }

    @Override // L6.k
    public short n() {
        int read = ((InputStream) this.f5207b).read();
        if (read != -1) {
            return (short) read;
        }
        throw new L6.j();
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerServiceDisconnected() {
    }

    @Override // com.android.installreferrer.api.InstallReferrerStateListener
    public void onInstallReferrerSetupFinished(int i10) {
        InstallReferrerClient installReferrerClient = (InstallReferrerClient) this.f5207b;
        if (i10 == 0) {
            try {
                ReferrerDetails installReferrer = installReferrerClient.getInstallReferrer();
                Intrinsics.c(installReferrer, "{\n                      referrerClient.installReferrer\n                    }");
                String installReferrer2 = installReferrer.getInstallReferrer();
                if (installReferrer2 != null && (StringsKt.w1(installReferrer2, "fb", false) || StringsKt.w1(installReferrer2, "facebook", false))) {
                    ya.o.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString(Constants.INSTALL_REFERRER, installReferrer2).apply();
                }
                ya.o.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
            } catch (RemoteException | Exception unused) {
                return;
            }
        } else if (i10 == 2) {
            ya.o.a().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
        }
        installReferrerClient.endConnection();
    }

    public void p(O2.e eVar) {
    }

    public H2.a q() {
        return null;
    }

    @Override // tc.InterfaceC4873i
    public Task r(Object obj) {
        Wd.c cVar = (Wd.c) obj;
        io.sentry.internal.debugmeta.b bVar = (io.sentry.internal.debugmeta.b) this.f5207b;
        if (cVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return androidx.room.I.Y0(null);
        }
        Od.l lVar = (Od.l) bVar.f49153c;
        Od.l.a(lVar);
        lVar.m.v(null, lVar.f11329e.f12446a);
        lVar.f11340r.d(null);
        return androidx.room.I.Y0(null);
    }

    @Override // L2.j
    public long s(long j10) {
        return 1L;
    }

    @Override // L6.k
    public long skip(long j10) {
        InputStream inputStream = (InputStream) this.f5207b;
        if (j10 < 0) {
            return 0L;
        }
        long j11 = j10;
        while (j11 > 0) {
            long skip = inputStream.skip(j11);
            if (skip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                skip = 1;
            }
            j11 -= skip;
        }
        return j10 - j11;
    }

    public O2.c t() {
        return (O2.c) this.f5207b;
    }

    public UUID u() {
        return AbstractC5381g.f58883a;
    }

    public int v() {
        return 1;
    }

    public void w() {
        P2.k kVar = (P2.k) this.f5207b;
        int i10 = kVar.f12108r - 1;
        kVar.f12108r = i10;
        if (i10 > 0) {
            return;
        }
        int i11 = 0;
        for (P2.q qVar : kVar.f12110t) {
            qVar.m();
            i11 += qVar.f12147I.f23489a;
        }
        S[] sArr = new S[i11];
        int i12 = 0;
        for (P2.q qVar2 : kVar.f12110t) {
            qVar2.m();
            int i13 = qVar2.f12147I.f23489a;
            int i14 = 0;
            while (i14 < i13) {
                qVar2.m();
                sArr[i12] = qVar2.f12147I.a(i14);
                i14++;
                i12++;
            }
        }
        kVar.f12109s = new n0(sArr);
        kVar.f12107q.o(kVar);
    }

    public R6.p x(io.sentry.internal.debugmeta.b bVar, AndroidComposeView androidComposeView) {
        int i10;
        long D10;
        long j10;
        boolean z5;
        C5276t c5276t = (C5276t) this.f5207b;
        C5276t c5276t2 = new C5276t(((List) bVar.f49152b).size());
        List list = (List) bVar.f49152b;
        int size = list.size();
        int i11 = 0;
        while (i11 < size) {
            M0.y yVar = (M0.y) list.get(i11);
            long j11 = yVar.f10042a;
            M0.x xVar = (M0.x) c5276t.b(j11);
            if (xVar == null) {
                i10 = i11;
                j10 = yVar.f10043b;
                D10 = yVar.f10045d;
                z5 = false;
            } else {
                long j12 = xVar.f10039a;
                boolean z6 = xVar.f10041c;
                i10 = i11;
                D10 = androidComposeView.D(xVar.f10040b);
                j10 = j12;
                z5 = z6;
            }
            long j13 = yVar.f10042a;
            List list2 = list;
            int i12 = size;
            c5276t2.e(j13, new M0.w(j13, yVar.f10043b, yVar.f10045d, yVar.f10046e, yVar.f10047f, j10, D10, z5, yVar.f10048g, yVar.f10050i, yVar.f10051j, yVar.f10052k));
            boolean z10 = yVar.f10046e;
            if (z10) {
                c5276t.e(j11, new M0.x(yVar.f10043b, yVar.f10044c, z10));
            } else {
                c5276t.f(j11);
            }
            i11 = i10 + 1;
            list = list2;
            size = i12;
        }
        return new R6.p(c5276t2, bVar);
    }

    public void y(O2.e eVar) {
    }

    public /* synthetic */ N(int i10, Object obj) {
        this.f5206a = i10;
        this.f5207b = obj;
    }

    public /* synthetic */ N(boolean z5, int i10, Object obj) {
        this.f5206a = i10;
    }

    public N(Pk.l lVar, Iterable samWithReceiverResolvers) {
        this.f5206a = 9;
        Intrinsics.d(samWithReceiverResolvers, "samWithReceiverResolvers");
        this.f5207b = samWithReceiverResolvers;
        String str = Pk.l.f12503d;
        new ConcurrentHashMap(3, 1.0f, 2);
    }

    public N(String str, Bundle bundle) {
        Uri b7;
        this.f5206a = 20;
        bundle = bundle == null ? new Bundle() : bundle;
        Na.A[] valuesCustom = Na.A.valuesCustom();
        ArrayList arrayList = new ArrayList(valuesCustom.length);
        for (Na.A a2 : valuesCustom) {
            arrayList.add(a2.f10597a);
        }
        if (arrayList.contains(str)) {
            HashSet hashSet = ya.o.f58431a;
            b7 = P4.y.b(String.format("%s", Arrays.copyOf(new Object[]{"fb.gg"}, 1)), Intrinsics.j(str, "/dialog/"), bundle);
        } else {
            b7 = P4.y.b(A2.k.w(), ya.o.d() + "/dialog/" + str, bundle);
        }
        this.f5207b = b7;
    }

    public N(Context context) {
        this.f5206a = 1;
        this.f5207b = new G6.e(context, 0);
    }

    public N(InstallReferrerClient installReferrerClient, tj.c cVar) {
        this.f5206a = 21;
        this.f5207b = installReferrerClient;
    }

    public N(int i10) {
        this.f5206a = 23;
    }

    public N(int i10, byte b7) {
        this.f5206a = i10;
        switch (i10) {
            case 7:
                this.f5207b = new I6.n(500L);
                break;
            case 10:
                this.f5207b = new N(7, (byte) 0);
                break;
            case 17:
                this.f5207b = new C5276t((Object) null);
                break;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                this.f5207b = new P2.d(5, 1.0f, false);
                break;
            default:
                this.f5207b = new I6.z(7);
                break;
        }
    }
}
