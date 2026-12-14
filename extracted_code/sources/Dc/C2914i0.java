package dc;

import Qk.AbstractC0744z;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.IOUtils;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.gms.maps.model.AdvancedMarkerOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.TileOverlayOptions;
import com.google.android.recaptcha.internal.I7;
import com.google.firebase.messaging.C2637g;
import de.C2951b;
import de.C2957h;
import ec.AbstractBinderC3197e;
import fk.C3318b;
import g0.AbstractC3328c;
import gk.AbstractC3405E;
import gk.C3403C;
import h1.InterfaceC3521G;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import je.InterfaceC3940a;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lc.C4150a;
import mk.C4327a;
import mk.InterfaceC4331e;
import nc.E1;
import nf.C4430a;
import od.AbstractC4497b;
import od.C4501f;
import ok.C4536a;
import ok.C4541f;
import org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationOffsetsBox;
import org.mp4parser.boxes.iso14496.part12.SampleAuxiliaryInformationSizesBox;
import q0.InterfaceC4622e;
import qk.InterfaceC4671d;
import sk.C4809e;
import vf.InterfaceC5061b;
import y.C5252J;
import y.C5278v;
import yd.C5340a;
import yd.C5341b;
import yd.C5342c;

/* renamed from: dc.i0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C2914i0 implements InterfaceC3940a, nc.U, InterfaceC4622e, InterfaceC5061b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42129a;

    /* renamed from: b, reason: collision with root package name */
    public Object f42130b;

    /* renamed from: c, reason: collision with root package name */
    public Object f42131c;

    /* renamed from: d, reason: collision with root package name */
    public Object f42132d;

    public /* synthetic */ C2914i0(int i10) {
        this.f42129a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v2, types: [byte[]] */
    public static byte[] y(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                IOUtils.copyStream(inputStream, byteArrayOutputStream);
            } catch (IOException unused) {
                AbstractC2931r0.s("Failed to read the resource from disk");
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    AbstractC2931r0.s("Error closing stream for reading resource from disk");
                    return null;
                }
            }
            try {
                inputStream.close();
                inputStream = byteArrayOutputStream.toByteArray();
                return inputStream;
            } catch (IOException unused3) {
                AbstractC2931r0.s("Error closing stream for reading resource from disk");
                return null;
            }
        } catch (Throwable th2) {
            try {
                inputStream.close();
                throw th2;
            } catch (IOException unused4) {
                AbstractC2931r0.s("Error closing stream for reading resource from disk");
                return null;
            }
        }
    }

    public h1 A() {
        Integer num = (Integer) this.f42131c;
        Preconditions.checkNotNull(num);
        Object obj = this.f42130b;
        Preconditions.checkNotNull(obj);
        return new h1(num, obj, (ArrayList) this.f42132d);
    }

    @Override // vf.InterfaceC5061b
    public String a(String str, String str2) {
        String str3 = (String) this.f42131c;
        Context context = (Context) this.f42130b;
        if (((R6.p) this.f42132d) == null) {
            this.f42132d = new R6.p(new nh.i(r0.r.a(context, str3, "agc_", "/AD91D45E3E72DB6989DDCB13287E75061FABCB933D886E6C6ABEF0939B577138"), r0.r.a(context, str3, "agc_", "/B314B3BF013DF5AC4134E880AF3D2B7C9FFBE8F0305EAC1C898145E2BCF1F21C"), r0.r.a(context, str3, "agc_", "/C767BD8FDF53E53D059BE95B09E2A71056F5F180AECC62836B287ACA5793421B"), r0.r.a(context, str3, "agc_", "/DCB3E6D4C2CF80F30D89CDBC412C964DA8381BB84668769391FBCC3E329AD0FD"), "PBKDF2WithHmacSHA1", 5000));
        }
        return ((R6.p) this.f42132d).n(r0.r.a(context, str3, "agc_", str), str2);
    }

    @Override // nc.U
    public void b(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        ((E1) this.f42132d).z(true, i10, th2, bArr, (String) this.f42131c, (ArrayList) this.f42130b, map);
    }

    public void c(C4501f c4501f, int i10, AbstractC4497b abstractC4497b) {
        ArrayList arrayList = (ArrayList) this.f42131c;
        if (arrayList == null) {
            throw new IllegalStateException("addEntry cannot be called after build()");
        }
        arrayList.add(new C5341b(c4501f, i10, abstractC4497b));
    }

    public lc.f d(MarkerOptions markerOptions) {
        if (markerOptions instanceof AdvancedMarkerOptions) {
            markerOptions.f30742q = 1;
        }
        try {
            Preconditions.checkNotNull(markerOptions, "MarkerOptions must not be null.");
            kc.g gVar = (kc.g) this.f42131c;
            Parcel H02 = gVar.H0();
            ec.r.c(H02, markerOptions);
            Parcel G02 = gVar.G0(11, H02);
            ec.f I02 = AbstractBinderC3197e.I0(G02.readStrongBinder());
            G02.recycle();
            if (I02 != null) {
                return markerOptions.f30742q == 1 ? new C4150a(I02) : new lc.f(I02);
            }
            return null;
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public lc.j e(TileOverlayOptions tileOverlayOptions) {
        ec.o mVar;
        try {
            Preconditions.checkNotNull(tileOverlayOptions, "TileOverlayOptions must not be null.");
            kc.g gVar = (kc.g) this.f42131c;
            Parcel H02 = gVar.H0();
            ec.r.c(H02, tileOverlayOptions);
            Parcel G02 = gVar.G0(13, H02);
            IBinder readStrongBinder = G02.readStrongBinder();
            int i10 = ec.n.f44016b;
            if (readStrongBinder == null) {
                mVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileOverlayDelegate");
                mVar = queryLocalInterface instanceof ec.o ? (ec.o) queryLocalInterface : new ec.m(readStrongBinder, "com.google.android.gms.maps.model.internal.ITileOverlayDelegate", 3);
            }
            G02.recycle();
            if (mVar != null) {
                return new lc.j(mVar);
            }
            return null;
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public C5342c f() {
        if (((ArrayList) this.f42131c) == null) {
            throw new IllegalStateException("cannot call build() twice");
        }
        Integer num = (Integer) this.f42132d;
        if (num != null) {
            int intValue = num.intValue();
            Iterator it = ((ArrayList) this.f42131c).iterator();
            while (it.hasNext()) {
                if (((C5341b) it.next()).f58520b == intValue) {
                }
            }
            throw new GeneralSecurityException("primary key ID is not present in entries");
        }
        C5342c c5342c = new C5342c((C5340a) this.f42130b, Collections.unmodifiableList((ArrayList) this.f42131c), (Integer) this.f42132d);
        this.f42131c = null;
        return c5342c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x0126, code lost:
    
        if (r6 != 3) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01e6, code lost:
    
        if (r2.isEmpty() == false) goto L97;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0269  */
    /* JADX WARN: Type inference failed for: r13v19, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [Qk.F] */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r1v13, types: [Qk.U] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Qk.F g(gk.t r24, ok.C4536a r25, Qk.F r26) {
        /*
            Method dump skipped, instructions count: 1044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2914i0.g(gk.t, ok.a, Qk.F):Qk.F");
    }

    @Override // je.InterfaceC3940a
    public le.p h(le.k kVar, le.p pVar, boolean z5) {
        le.r rVar = (le.r) this.f42132d;
        if (rVar == null) {
            rVar = ((I7) this.f42130b).A();
        }
        I7 i72 = (I7) this.f42131c;
        C2951b t9 = ((C2951b) ((de.M) i72.f31783b).f42361a).t((C2957h) i72.f31782a);
        le.r<le.p> y6 = t9.y(C2957h.f42393d);
        le.p pVar2 = null;
        if (y6 == null) {
            if (rVar != null) {
                y6 = t9.r(rVar);
            }
            return pVar2;
        }
        for (le.p pVar3 : y6) {
            if ((z5 ? kVar.compare(pVar, pVar3) : kVar.compare(pVar3, pVar)) > 0) {
                if (pVar2 != null) {
                    if ((z5 ? kVar.compare(pVar2, pVar3) : kVar.compare(pVar3, pVar2)) < 0) {
                    }
                }
                pVar2 = pVar3;
            }
        }
        return pVar2;
    }

    public void i(String str, Throwable th2, Object... objArr) {
        if (p()) {
            String t9 = t(str, objArr);
            if (th2 != null) {
                StringBuilder o3 = j0.f.o(t9, "\n");
                StringWriter stringWriter = new StringWriter();
                th2.printStackTrace(new PrintWriter(stringWriter));
                o3.append(stringWriter.toString());
                t9 = o3.toString();
            }
            io.sentry.O o10 = (io.sentry.O) this.f42130b;
            String str2 = (String) this.f42131c;
            System.currentTimeMillis();
            o10.b(1, str2, t9);
        }
    }

    public void j(String str, Throwable th2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(t(str, new Object[0]));
        sb2.append("\n");
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        sb2.append(stringWriter.toString());
        String sb3 = sb2.toString();
        io.sentry.O o3 = (io.sentry.O) this.f42130b;
        String str2 = (String) this.f42131c;
        System.currentTimeMillis();
        o3.b(4, str2, sb3);
    }

    public CameraPosition k() {
        try {
            kc.g gVar = (kc.g) this.f42131c;
            Parcel G02 = gVar.G0(1, gVar.H0());
            CameraPosition cameraPosition = (CameraPosition) ec.r.a(G02, CameraPosition.CREATOR);
            G02.recycle();
            return cameraPosition;
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public io.flutter.plugin.platform.y l() {
        kc.b bVar;
        try {
            kc.g gVar = (kc.g) this.f42131c;
            Parcel G02 = gVar.G0(26, gVar.H0());
            IBinder readStrongBinder = G02.readStrongBinder();
            if (readStrongBinder == null) {
                bVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IProjectionDelegate");
                bVar = queryLocalInterface instanceof kc.b ? (kc.b) queryLocalInterface : new kc.b(readStrongBinder, "com.google.android.gms.maps.internal.IProjectionDelegate", 3);
            }
            G02.recycle();
            return new io.flutter.plugin.platform.y(11, bVar);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public io.flutter.plugin.platform.y m() {
        kc.c cVar;
        try {
            if (((io.flutter.plugin.platform.y) this.f42132d) == null) {
                kc.g gVar = (kc.g) this.f42131c;
                Parcel G02 = gVar.G0(25, gVar.H0());
                IBinder readStrongBinder = G02.readStrongBinder();
                if (readStrongBinder == null) {
                    cVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    cVar = queryLocalInterface instanceof kc.c ? (kc.c) queryLocalInterface : new kc.c(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", 3);
                }
                G02.recycle();
                this.f42132d = new io.flutter.plugin.platform.y(12, cVar);
            }
            return (io.flutter.plugin.platform.y) this.f42132d;
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public void n() {
        rm.e eVar = (rm.e) this.f42131c;
        List boxes = eVar.getBoxes(SampleAuxiliaryInformationSizesBox.class);
        List boxes2 = eVar.getBoxes(SampleAuxiliaryInformationOffsetsBox.class);
        this.f42130b = null;
        this.f42132d = null;
        for (int i10 = 0; i10 < boxes.size(); i10++) {
            if ((((SampleAuxiliaryInformationSizesBox) this.f42130b) == null && ((SampleAuxiliaryInformationSizesBox) boxes.get(i10)).getAuxInfoType() == null) || "cenc".equals(((SampleAuxiliaryInformationSizesBox) boxes.get(i10)).getAuxInfoType())) {
                this.f42130b = (SampleAuxiliaryInformationSizesBox) boxes.get(i10);
            } else {
                SampleAuxiliaryInformationSizesBox sampleAuxiliaryInformationSizesBox = (SampleAuxiliaryInformationSizesBox) this.f42130b;
                if (sampleAuxiliaryInformationSizesBox == null || sampleAuxiliaryInformationSizesBox.getAuxInfoType() != null || !"cenc".equals(((SampleAuxiliaryInformationSizesBox) boxes.get(i10)).getAuxInfoType())) {
                    throw new RuntimeException("Are there two cenc labeled saiz?");
                }
                this.f42130b = (SampleAuxiliaryInformationSizesBox) boxes.get(i10);
            }
            if ((((SampleAuxiliaryInformationOffsetsBox) this.f42132d) == null && ((SampleAuxiliaryInformationOffsetsBox) boxes2.get(i10)).getAuxInfoType() == null) || "cenc".equals(((SampleAuxiliaryInformationOffsetsBox) boxes2.get(i10)).getAuxInfoType())) {
                this.f42132d = (SampleAuxiliaryInformationOffsetsBox) boxes2.get(i10);
            } else {
                SampleAuxiliaryInformationOffsetsBox sampleAuxiliaryInformationOffsetsBox = (SampleAuxiliaryInformationOffsetsBox) this.f42132d;
                if (sampleAuxiliaryInformationOffsetsBox == null || sampleAuxiliaryInformationOffsetsBox.getAuxInfoType() != null || !"cenc".equals(((SampleAuxiliaryInformationOffsetsBox) boxes2.get(i10)).getAuxInfoType())) {
                    throw new RuntimeException("Are there two cenc labeled saio?");
                }
                this.f42132d = (SampleAuxiliaryInformationOffsetsBox) boxes2.get(i10);
            }
        }
    }

    public boolean o() {
        if (((h0.O0) this.f42131c).getValue() != this.f42132d) {
            return true;
        }
        C2914i0 c2914i0 = (C2914i0) this.f42130b;
        return c2914i0 != null && c2914i0.o();
    }

    public boolean p() {
        return AbstractC3328c.d(((io.sentry.O) this.f42130b).f47864b) <= 0;
    }

    public void q(C5340a c5340a) {
        if (((ArrayList) this.f42131c) == null) {
            throw new IllegalStateException("setAnnotations cannot be called after build()");
        }
        this.f42130b = c5340a;
    }

    public void r(int i10) {
        if (((ArrayList) this.f42131c) == null) {
            throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
        }
        this.f42132d = Integer.valueOf(i10);
    }

    public void s(boolean z5) {
        try {
            kc.g gVar = (kc.g) this.f42131c;
            Parcel H02 = gVar.H0();
            int i10 = ec.r.f44017a;
            H02.writeInt(z5 ? 1 : 0);
            gVar.J0(18, H02);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public String t(String str, Object... objArr) {
        String str2 = (String) this.f42132d;
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        return str2 == null ? str : j0.f.i(str2, " - ", str);
    }

    public String toString() {
        switch (this.f42129a) {
            case 4:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.f42131c);
                sb2.append('{');
                I7 i72 = (I7) ((I7) this.f42130b).f31783b;
                String str = "";
                while (i72 != null) {
                    Object obj = i72.f31782a;
                    sb2.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    i72 = (I7) i72.f31783b;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Qk.e0 u(gk.j r8, ok.C4536a r9, boolean r10) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f42131c
            Km.f r0 = (Km.f) r0
            java.lang.Object r1 = r0.f9360b
            mk.a r1 = (mk.C4327a) r1
            java.lang.String r2 = "arrayType"
            kotlin.jvm.internal.Intrinsics.d(r8, r2)
            boolean r9 = r9.f53588d
            gk.E r2 = r8.f45504b
            boolean r3 = r2 instanceof gk.C3403C
            r4 = 0
            if (r3 == 0) goto L1a
            r3 = r2
            gk.C r3 = (gk.C3403C) r3
            goto L1b
        L1a:
            r3 = r4
        L1b:
            if (r3 == 0) goto L35
            java.lang.Class r3 = r3.f45479a
            java.lang.Class r5 = java.lang.Void.TYPE
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r5 == 0) goto L28
            goto L35
        L28:
            java.lang.String r3 = r3.getName()
            Hk.c r3 = Hk.c.b(r3)
            Xj.j r3 = r3.d()
            goto L36
        L35:
            r3 = r4
        L36:
            mk.c r5 = new mk.c
            r6 = 1
            r5.<init>(r0, r8, r6)
            r8 = 2
            if (r3 == 0) goto L74
            ak.y r10 = r1.f52093o
            Xj.h r10 = r10.i()
            Qk.F r10 = r10.p(r3)
            bk.i r0 = new bk.i
            bk.h r1 = r10.getAnnotations()
            bk.h[] r8 = new bk.InterfaceC1536h[r8]
            r2 = 0
            r8[r2] = r1
            r8[r6] = r5
            java.util.List r8 = kotlin.collections.ArraysKt.k0(r8)
            r0.<init>(r6, r8)
            Qk.z r8 = Ol.l.a0(r10, r0)
            java.lang.String r10 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"
            kotlin.jvm.internal.Intrinsics.b(r8, r10)
            Qk.F r8 = (Qk.F) r8
            if (r9 == 0) goto L6b
            return r8
        L6b:
            Qk.F r9 = r8.B(r6)
            Qk.e0 r8 = Qk.C.a(r8, r9)
            return r8
        L74:
            r0 = 6
            ok.a r8 = com.bumptech.glide.c.M(r8, r9, r4, r0)
            Qk.z r8 = r7.v(r2, r8)
            r0 = 3
            if (r9 == 0) goto L8e
            if (r10 == 0) goto L83
            r6 = r0
        L83:
            ak.y r9 = r1.f52093o
            Xj.h r9 = r9.i()
            Qk.F r8 = r9.g(r6, r8, r5)
            return r8
        L8e:
            ak.y r9 = r1.f52093o
            Xj.h r9 = r9.i()
            Qk.F r9 = r9.g(r6, r8, r5)
            ak.y r10 = r1.f52093o
            Xj.h r10 = r10.i()
            Qk.F r8 = r10.g(r0, r8, r5)
            Qk.F r8 = r8.B(r6)
            Qk.e0 r8 = Qk.C.a(r9, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2914i0.u(gk.j, ok.a, boolean):Qk.e0");
    }

    public AbstractC0744z v(InterfaceC4671d interfaceC4671d, C4536a c4536a) {
        Qk.F g8;
        C4327a c4327a = (C4327a) ((Km.f) this.f42131c).f9360b;
        if (interfaceC4671d instanceof C3403C) {
            Class cls = ((C3403C) interfaceC4671d).f45479a;
            Xj.j d7 = Intrinsics.areEqual(cls, Void.TYPE) ? null : Hk.c.b(cls.getName()).d();
            return d7 != null ? c4327a.f52093o.i().r(d7) : c4327a.f52093o.i().v();
        }
        boolean z5 = false;
        if (!(interfaceC4671d instanceof gk.t)) {
            if (interfaceC4671d instanceof gk.j) {
                return u((gk.j) interfaceC4671d, c4536a, false);
            }
            if (interfaceC4671d instanceof gk.H) {
                AbstractC3405E c2 = ((gk.H) interfaceC4671d).c();
                return c2 != null ? v(c2, c4536a) : c4327a.f52093o.i().n();
            }
            if (interfaceC4671d == null) {
                return c4327a.f52093o.i().n();
            }
            throw new UnsupportedOperationException("Unsupported type: " + interfaceC4671d);
        }
        gk.t tVar = (gk.t) interfaceC4671d;
        if (!c4536a.f53588d && c4536a.f53585a != 1) {
            z5 = true;
        }
        Type type = tVar.f45515a;
        boolean d8 = tVar.d();
        Sk.h hVar = Sk.h.UNRESOLVED_JAVA_CLASS;
        if (!d8 && !z5) {
            Qk.F g9 = g(tVar, c4536a, null);
            return g9 != null ? g9 : Sk.i.c(hVar, type.toString());
        }
        Qk.F g10 = g(tVar, c4536a.b(3), null);
        if (g10 != null && (g8 = g(tVar, c4536a.b(2), g10)) != null) {
            return d8 ? new C4541f(g10, g8) : Qk.C.a(g10, g8);
        }
        return Sk.i.c(hVar, type.toString());
    }

    public void w() {
        C5252J c5252j = (C5252J) this.f42130b;
        String str = (String) this.f42131c;
        List list = (List) c5252j.k(str);
        if (list != null) {
            list.remove((Function0) this.f42132d);
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        c5252j.m(str, list);
    }

    public void x(String str) {
        String t9 = t(str, new Object[0]);
        io.sentry.O o3 = (io.sentry.O) this.f42130b;
        String str2 = (String) this.f42131c;
        System.currentTimeMillis();
        o3.b(3, str2, t9);
    }

    public File z(String str) {
        File dir = ((Context) this.f42130b).getDir("google_tagmanager", 0);
        String valueOf = String.valueOf(str);
        return new File(dir, valueOf.length() != 0 ? "resource_".concat(valueOf) : new String("resource_"));
    }

    public /* synthetic */ C2914i0(int i10, Object obj, Object obj2, String str) {
        this.f42129a = i10;
        this.f42130b = obj;
        this.f42131c = str;
        this.f42132d = obj2;
    }

    public C2914i0(Context context, String str) {
        this.f42129a = 20;
        this.f42130b = context;
        this.f42131c = str;
    }

    public /* synthetic */ C2914i0(Object obj, Object obj2, Object obj3, int i10) {
        this.f42129a = i10;
        this.f42131c = obj;
        this.f42130b = obj2;
        this.f42132d = obj3;
    }

    public C2914i0(int i10, Object obj) {
        this.f42129a = 2;
        this.f42132d = new ArrayList();
        this.f42131c = Integer.valueOf(i10);
        this.f42130b = obj;
    }

    public C2914i0(Context context, C2111q c2111q) {
        this.f42129a = 0;
        this.f42130b = context.getApplicationContext();
        this.f42132d = c2111q;
        String str = Build.VERSION.RELEASE;
        Locale locale = Locale.getDefault();
        String str2 = null;
        if (locale != null && locale.getLanguage() != null && locale.getLanguage().length() != 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(locale.getLanguage().toLowerCase());
            if (locale.getCountry() != null && locale.getCountry().length() != 0) {
                sb2.append("-");
                sb2.append(locale.getCountry().toLowerCase());
            }
            str2 = sb2.toString();
        }
        this.f42131c = A.B.r(j0.f.p("GoogleTagManager/5.06 (Linux; U; Android ", str, "; ", str2, "; "), Build.MODEL, " Build/", Build.ID, ")");
    }

    public C2914i0(kc.g gVar) {
        this.f42129a = 9;
        new HashMap();
        new HashMap();
        this.f42131c = (kc.g) Preconditions.checkNotNull(gVar);
    }

    public C2914i0(E1 e12, String str, ArrayList arrayList) {
        this.f42129a = 14;
        this.f42131c = str;
        this.f42130b = arrayList;
        this.f42132d = e12;
    }

    public C2914i0(Context context) {
        this.f42129a = 1;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Executors.defaultThreadFactory());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
        G6.e eVar = new G6.e(context, 12);
        this.f42130b = context;
        this.f42132d = unconfigurableExecutorService;
        this.f42131c = eVar;
    }

    public C2914i0(C4809e c4809e, C3318b c3318b) {
        this.f42129a = 3;
        this.f42131c = c4809e;
        this.f42130b = c3318b;
        this.f42132d = new ConcurrentHashMap();
    }

    public C2914i0(A8.a aVar) {
        this.f42129a = 15;
        this.f42131c = aVar;
        this.f42130b = new ConcurrentHashMap();
        this.f42132d = new ConcurrentHashMap();
    }

    public C2914i0(Km.f fVar, InterfaceC4331e typeParameterResolver) {
        this.f42129a = 16;
        Intrinsics.d(typeParameterResolver, "typeParameterResolver");
        this.f42131c = fVar;
        this.f42130b = typeParameterResolver;
        this.f42132d = new Y.i(new C4430a(6));
    }

    public C2914i0(View view) {
        this.f42129a = 6;
        this.f42131c = view;
        this.f42130b = LazyKt.a(kotlin.j.f50884b, new Uj.o0(13, this));
        this.f42132d = new C3.c(view);
    }

    public C2914i0(C2907f c2907f) {
        this.f42129a = 19;
        wb.i iVar = (wb.i) c2907f.f42081f;
        Preconditions.checkNotNull(iVar);
        Clock clock = (Clock) c2907f.f42078c;
        Preconditions.checkNotNull(iVar);
        this.f42130b = new ArrayList();
        this.f42131c = new C2637g(this, clock);
        this.f42132d = c2907f;
    }

    public C2914i0(String str) {
        this.f42129a = 4;
        I7 i72 = new I7();
        this.f42130b = i72;
        this.f42132d = i72;
        this.f42131c = str;
    }

    public C2914i0(InterfaceC3521G interfaceC3521G, C2914i0 c2914i0) {
        this.f42129a = 11;
        this.f42131c = interfaceC3521G;
        this.f42130b = c2914i0;
        this.f42132d = interfaceC3521G.getValue();
    }

    public C2914i0(rm.e eVar) {
        this.f42129a = 18;
        this.f42131c = eVar;
    }

    public C2914i0() {
        this.f42129a = 5;
        this.f42131c = new C5278v(16);
        long[] jArr = y.S.f57898a;
        this.f42130b = new C5252J();
        this.f42132d = new ie.i(16);
    }
}
