package A8;

import A.B;
import Ak.AbstractC0105b;
import Ak.AbstractC0117n;
import Ak.C0113j;
import Ak.C0119p;
import B.V0;
import B9.q;
import C2.P;
import Ek.g;
import Ek.j;
import Ek.y;
import G2.r;
import I3.k;
import Mk.InterfaceC0601a;
import Mk.InterfaceC0603c;
import Mk.t;
import Mk.u;
import Mk.v;
import Pk.l;
import Qk.AbstractC0744z;
import Rd.A0;
import Rj.InterfaceC0848d;
import T2.o;
import Y.i;
import ak.AbstractC1204w;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import ak.InterfaceC1206y;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Surface;
import androidx.appcompat.widget.C1255u;
import androidx.appcompat.widget.Q0;
import androidx.appcompat.widget.X0;
import androidx.lifecycle.C1351z;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.measurement.AbstractC2173f8;
import com.google.android.gms.internal.measurement.AbstractC2332v8;
import com.google.android.gms.internal.measurement.J6;
import com.google.android.gms.internal.measurement.M2;
import com.google.android.gms.internal.measurement.P6;
import com.google.android.gms.internal.measurement.U7;
import com.google.android.gms.internal.measurement.V7;
import com.google.common.util.concurrent.ListenableFuture;
import com.talabat.R;
import dc.AbstractC2931r0;
import dc.AbstractC2935t0;
import dc.C2890I;
import dc.C2892K;
import dc.C2908f0;
import dc.C2912h0;
import dc.C2914i0;
import dk.C3001A;
import dl.AbstractC3026C;
import dl.J;
import fk.C3317a;
import fk.C3318b;
import g0.AbstractC3328c;
import gk.AbstractC3410e;
import gl.C3442d;
import h1.AbstractC3533l;
import io.sentry.L0;
import io.sentry.SentryLevel;
import io.sentry.SentryLogEvent;
import io.sentry.SentryOptions;
import io.sentry.Y0;
import io.sentry.android.core.D0;
import io.sentry.j1;
import io.sentry.transport.n;
import j0.f;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import jk.AbstractC3959A;
import jm.EnumC3996a;
import kl.C4061e;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lm.C4179a;
import md.AbstractC4242s;
import md.AbstractRunnableC4227c;
import md.D;
import md.InterfaceC4223A;
import md.InterfaceC4249z;
import md.N;
import md.Y;
import md.Z;
import md.a0;
import md.c0;
import nk.C4449i;
import q8.AbstractC4648a;
import r2.AbstractC4687a;
import r8.C4700a;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import sk.C4805a;
import sk.C4806b;
import sk.C4807c;
import sk.C4809e;
import sk.C4811g;
import sk.p;
import u8.C4910c;
import u8.C4912e;
import u8.C4913f;
import uk.C4988g;
import uk.C4993l;
import uk.C5000t;
import uk.C5005y;
import uk.EnumC4990i;
import uk.G;
import uk.Q;
import uk.W;
import v8.InterfaceC5029a;
import wk.AbstractC5125d;
import wk.InterfaceC5126e;
import y4.C5316i;
import yk.e;
import yk.h;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes3.dex */
public class a implements InterfaceC4723b, io.sentry.logger.a, InterfaceC0601a, InterfaceC0603c, InterfaceC5029a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f689a;

    /* renamed from: b, reason: collision with root package name */
    public Object f690b;

    /* renamed from: c, reason: collision with root package name */
    public Object f691c;

    /* renamed from: d, reason: collision with root package name */
    public Object f692d;

    /* renamed from: e, reason: collision with root package name */
    public Object f693e;

    /* renamed from: f, reason: collision with root package name */
    public Object f694f;

    /* renamed from: g, reason: collision with root package name */
    public Object f695g;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i10) {
        this.f689a = i10;
        this.f691c = obj;
        this.f692d = obj2;
        this.f693e = obj3;
        this.f694f = obj4;
        this.f695g = obj5;
        this.f690b = obj6;
    }

    public static /* synthetic */ List A(a aVar, v vVar, p pVar, Boolean bool, boolean z5, int i10) {
        boolean z6 = (i10 & 4) == 0;
        if ((i10 & 16) != 0) {
            bool = null;
        }
        return aVar.z(vVar, pVar, z6, false, bool, (i10 & 32) != 0 ? false : z5);
    }

    public static p D(AbstractC0105b proto, InterfaceC5126e nameResolver, k typeTable, int i10, boolean z5) {
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(typeTable, "typeTable");
        AbstractC3533l.p(i10, "kind");
        if (proto instanceof C4993l) {
            C0113j c0113j = h.f58562a;
            e a2 = h.a((C4993l) proto, nameResolver, typeTable);
            if (a2 != null) {
                return C5316i.d(a2);
            }
        } else if (proto instanceof C5005y) {
            C0113j c0113j2 = h.f58562a;
            e d7 = h.d((C5005y) proto, nameResolver, typeTable);
            if (d7 != null) {
                return C5316i.d(d7);
            }
        } else if (proto instanceof G) {
            C0119p propertySignature = xk.k.f57762d;
            Intrinsics.c(propertySignature, "propertySignature");
            xk.e eVar = (xk.e) AbstractC4687a.f((AbstractC0117n) proto, propertySignature);
            if (eVar != null) {
                int d8 = AbstractC3328c.d(i10);
                if (d8 == 1) {
                    return q7.b.d((G) proto, nameResolver, typeTable, true, true, z5);
                }
                if (d8 == 2) {
                    if ((eVar.f57716b & 4) != 4) {
                        return null;
                    }
                    xk.c cVar = eVar.f57719e;
                    Intrinsics.c(cVar, "signature.getter");
                    return new p(nameResolver.getString(cVar.f57703c).concat(nameResolver.getString(cVar.f57704d)));
                }
                if (d8 != 3 || (eVar.f57716b & 8) != 8) {
                    return null;
                }
                xk.c cVar2 = eVar.f57720f;
                Intrinsics.c(cVar2, "signature.setter");
                return new p(nameResolver.getString(cVar2.f57703c).concat(nameResolver.getString(cVar2.f57704d)));
            }
        }
        return null;
    }

    public static LayerDrawable F(Q0 q02, Context context, int i10) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
        Drawable c2 = q02.c(context, R.drawable.abc_star_black_48dp);
        Drawable c4 = q02.c(context, R.drawable.abc_star_half_black_48dp);
        if ((c2 instanceof BitmapDrawable) && c2.getIntrinsicWidth() == dimensionPixelSize && c2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) c2;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            c2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c2.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((c4 instanceof BitmapDrawable) && c4.getIntrinsicWidth() == dimensionPixelSize && c4.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) c4;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            c4.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c4.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void V(Drawable drawable, int i10, PorterDuff.Mode mode) {
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = C1255u.f20605b;
        }
        mutate.setColorFilter(C1255u.c(i10, mode));
    }

    public static void b(a aVar, CheckoutErrorCode checkoutErrorCode, String str, String str2, List list, String str3, Integer num, String str4, int i10) {
        String str5 = (i10 & 4) != 0 ? null : str2;
        String str6 = (i10 & 16) != 0 ? null : str3;
        Integer num2 = (i10 & 32) != 0 ? null : num;
        String str7 = (i10 & 64) == 0 ? str4 : null;
        K8.c cVar = (K8.c) aVar.f695g;
        K8.b bVar = (K8.b) aVar.f690b;
        K8.c.b(cVar, new CheckoutError.Request(str, checkoutErrorCode, new CheckoutErrorDetails.Request(bVar.f9096a, bVar.f9097b, bVar.f9098c, str5, list, str6, num2)), str7, 4);
    }

    public static r i(DataInputStream dataInputStream) {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i10 = 0; i10 < readInt; i10++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 < 0) {
                throw new IOException(f.f(readInt2, "Invalid value size: "));
            }
            int min = Math.min(readInt2, 10485760);
            byte[] bArr = P.f2294b;
            int i11 = 0;
            while (i11 != readInt2) {
                int i12 = i11 + min;
                bArr = Arrays.copyOf(bArr, i12);
                dataInputStream.readFully(bArr, i11, min);
                min = Math.min(readInt2 - i12, 10485760);
                i11 = i12;
            }
            hashMap.put(readUTF, bArr);
        }
        return new r(hashMap);
    }

    public static void k(r rVar, DataOutputStream dataOutputStream) {
        Set<Map.Entry> entrySet = rVar.f5530b.entrySet();
        dataOutputStream.writeInt(entrySet.size());
        for (Map.Entry entry : entrySet) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public static final g l(a aVar, C5435f c5435f, Object obj) {
        g b7 = Ek.h.b((C3001A) aVar.f693e, obj);
        if (b7 != null) {
            return b7;
        }
        String message = "Unsupported annotation argument: " + c5435f;
        Intrinsics.d(message, "message");
        return new j(message);
    }

    public static boolean m(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList s(Context context, int i10) {
        int c2 = X0.c(context, R.attr.colorControlHighlight);
        int b7 = X0.b(context, R.attr.colorButtonNormal);
        int[] iArr = X0.f20464b;
        int[] iArr2 = X0.f20466d;
        int b8 = I1.a.b(c2, i10);
        return new ColorStateList(new int[][]{iArr, iArr2, X0.f20465c, X0.f20468f}, new int[]{b7, b8, I1.a.b(c2, i10), i10});
    }

    public static a u(o oVar, MediaFormat mediaFormat, androidx.media3.common.b bVar, MediaCrypto mediaCrypto, T2.j jVar) {
        return new a(oVar, mediaFormat, bVar, (Object) null, mediaCrypto, jVar, 3);
    }

    public static a y(o oVar, MediaFormat mediaFormat, androidx.media3.common.b bVar, Surface surface, MediaCrypto mediaCrypto) {
        return new a(oVar, mediaFormat, bVar, surface, mediaCrypto, (Object) null, 3);
    }

    public void B() {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f693e;
        ArrayList arrayList = new ArrayList(100);
        do {
            SentryLogEvent sentryLogEvent = (SentryLogEvent) concurrentLinkedQueue.poll();
            if (sentryLogEvent != null) {
                arrayList.add(sentryLogEvent);
            }
            if (concurrentLinkedQueue.isEmpty()) {
                break;
            }
        } while (arrayList.size() < 100);
        if (arrayList.isEmpty()) {
            return;
        }
        L0 l02 = (L0) this.f692d;
        j1 j1Var = new j1(arrayList);
        l02.getClass();
        try {
            l02.u(l02.l(j1Var), null);
        } catch (IOException e10) {
            l02.f47850b.getLogger().h(SentryLevel.WARNING, e10, "Capturing logs failed.", new Object[0]);
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            n nVar = (n) ((Zg.a) this.f690b).f19319b;
            int i11 = n.f49577a;
            nVar.releaseShared(1);
        }
    }

    public G2.n C(String str) {
        return (G2.n) ((HashMap) this.f691c).get(str);
    }

    public G2.n E(String str) {
        HashMap hashMap = (HashMap) this.f691c;
        G2.n nVar = (G2.n) hashMap.get(str);
        if (nVar != null) {
            return nVar;
        }
        SparseArray sparseArray = (SparseArray) this.f692d;
        int size = sparseArray.size();
        int i10 = 0;
        int keyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (keyAt < 0) {
            while (i10 < size && i10 == sparseArray.keyAt(i10)) {
                i10++;
            }
            keyAt = i10;
        }
        G2.n nVar2 = new G2.n(keyAt, str, r.f5528c);
        hashMap.put(str, nVar2);
        sparseArray.put(keyAt, str);
        ((SparseBooleanArray) this.f694f).put(keyAt, true);
        ((G2.p) this.f695g).d(nVar2);
        return nVar2;
    }

    public fk.c G(v container, boolean z5, boolean z6, Boolean bool, boolean z10) {
        t tVar;
        EnumC4990i enumC4990i;
        C3318b c3318b = (C3318b) this.f691c;
        Intrinsics.d(container, "container");
        InterfaceC1170N interfaceC1170N = (InterfaceC1170N) container.f10430d;
        EnumC4990i enumC4990i2 = EnumC4990i.INTERFACE;
        if (z5) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
            }
            if (container instanceof t) {
                t tVar2 = (t) container;
                if (tVar2.f10424h == enumC4990i2) {
                    return AbstractC4648a.c(c3318b, tVar2.f10423g.d(C5435f.e("DefaultImpls")), (yk.f) this.f690b);
                }
            }
            if (bool.booleanValue() && (container instanceof u)) {
                C4811g c4811g = interfaceC1170N instanceof C4811g ? (C4811g) interfaceC1170N : null;
                Hk.b bVar = c4811g != null ? c4811g.f54923b : null;
                if (bVar != null) {
                    String e10 = bVar.e();
                    Intrinsics.c(e10, "facadeClassName.internalName");
                    return AbstractC4648a.c(c3318b, C5431b.j(new C5432c(kotlin.text.p.j1(e10, '/', '.'))), (yk.f) this.f690b);
                }
            }
        }
        if (z6 && (container instanceof t)) {
            t tVar3 = (t) container;
            if (tVar3.f10424h == EnumC4990i.COMPANION_OBJECT && (tVar = tVar3.f10422f) != null && ((enumC4990i = tVar.f10424h) == EnumC4990i.CLASS || enumC4990i == EnumC4990i.ENUM_CLASS || (z10 && (enumC4990i == enumC4990i2 || enumC4990i == EnumC4990i.ANNOTATION_CLASS)))) {
                InterfaceC1170N interfaceC1170N2 = (InterfaceC1170N) tVar.f10430d;
                sk.o oVar = interfaceC1170N2 instanceof sk.o ? (sk.o) interfaceC1170N2 : null;
                if (oVar != null) {
                    return oVar.f54936a;
                }
                return null;
            }
        }
        if (!(container instanceof u) || !(interfaceC1170N instanceof C4811g)) {
            return null;
        }
        C4811g c4811g2 = (C4811g) interfaceC1170N;
        fk.c cVar = c4811g2.f54924c;
        return cVar == null ? AbstractC4648a.c(c3318b, c4811g2.a(), (yk.f) this.f690b) : cVar;
    }

    public ColorStateList H(Context context, int i10) {
        if (i10 == R.drawable.abc_edit_text_material) {
            return F1.b.e(context, R.color.abc_tint_edittext);
        }
        if (i10 == 2131230837) {
            return F1.b.e(context, R.color.abc_tint_switch_track);
        }
        if (i10 != R.drawable.abc_switch_thumb_material) {
            if (i10 == R.drawable.abc_btn_default_mtrl_shape) {
                return s(context, X0.c(context, R.attr.colorButtonNormal));
            }
            if (i10 == R.drawable.abc_btn_borderless_material) {
                return s(context, 0);
            }
            if (i10 == R.drawable.abc_btn_colored_material) {
                return s(context, X0.c(context, R.attr.colorAccent));
            }
            if (i10 == 2131230832 || i10 == R.drawable.abc_spinner_textfield_background_material) {
                return F1.b.e(context, R.color.abc_tint_spinner);
            }
            if (m(i10, (int[]) this.f692d)) {
                return X0.d(context, R.attr.colorControlNormal);
            }
            if (m(i10, (int[]) this.f695g)) {
                return F1.b.e(context, R.color.abc_tint_default);
            }
            if (m(i10, (int[]) this.f690b)) {
                return F1.b.e(context, R.color.abc_tint_btn_checkable);
            }
            if (i10 == R.drawable.abc_seekbar_thumb_material) {
                return F1.b.e(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList d7 = X0.d(context, R.attr.colorSwitchThumbNormal);
        if (d7 == null || !d7.isStateful()) {
            iArr[0] = X0.f20464b;
            iArr2[0] = X0.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = X0.f20467e;
            iArr2[1] = X0.c(context, R.attr.colorControlActivated);
            iArr[2] = X0.f20468f;
            iArr2[2] = X0.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = X0.f20464b;
            iArr[0] = iArr3;
            iArr2[0] = d7.getColorForState(iArr3, 0);
            iArr[1] = X0.f20467e;
            iArr2[1] = X0.c(context, R.attr.colorControlActivated);
            iArr[2] = X0.f20468f;
            iArr2[2] = d7.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void I(long j10) {
        G2.p pVar;
        SparseArray sparseArray = (SparseArray) this.f692d;
        HashMap hashMap = (HashMap) this.f691c;
        G2.p pVar2 = (G2.p) this.f695g;
        pVar2.c(j10);
        G2.p pVar3 = (G2.p) this.f690b;
        if (pVar3 != null) {
            pVar3.c(j10);
        }
        if (pVar2.a() || (pVar = (G2.p) this.f690b) == null || !pVar.a()) {
            pVar2.g(hashMap, sparseArray);
        } else {
            ((G2.p) this.f690b).g(hashMap, sparseArray);
            pVar2.e(hashMap);
        }
        G2.p pVar4 = (G2.p) this.f690b;
        if (pVar4 != null) {
            pVar4.delete();
            this.f690b = null;
        }
    }

    public boolean J(C5431b c5431b) {
        fk.c c2;
        if (c5431b.f() != null && Intrinsics.areEqual(c5431b.i().b(), "Container") && (c2 = AbstractC4648a.c((C3318b) this.f691c, c5431b, (yk.f) this.f690b)) != null) {
            LinkedHashSet linkedHashSet = Wj.a.f18033a;
            Class klass = c2.f44780a;
            Intrinsics.d(klass, "klass");
            Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
            Intrinsics.c(declaredAnnotations, "klass.declaredAnnotations");
            boolean z5 = false;
            for (Annotation annotation : declaredAnnotations) {
                Intrinsics.c(annotation, "annotation");
                if (Intrinsics.areEqual(AbstractC3410e.a(A2.k.A(A2.k.r(annotation))), AbstractC3959A.f50156b)) {
                    z5 = true;
                }
            }
            if (z5) {
                return true;
            }
        }
        return false;
    }

    public q K(C5431b c5431b, InterfaceC1170N interfaceC1170N, List result) {
        Intrinsics.d(result, "result");
        InterfaceC1186e f6 = AbstractC1204w.f((C3001A) this.f693e, c5431b, (V0) this.f694f);
        q qVar = new q();
        qVar.f1754c = this;
        qVar.f1755d = f6;
        qVar.f1756e = c5431b;
        qVar.f1757f = result;
        qVar.f1758g = interfaceC1170N;
        qVar.f1752a = this;
        qVar.f1753b = new HashMap();
        return qVar;
    }

    public q L(C5431b c5431b, C3317a c3317a, List result) {
        Intrinsics.d(result, "result");
        if (Wj.a.f18033a.contains(c5431b)) {
            return null;
        }
        return K(c5431b, c3317a, result);
    }

    public Object M(v vVar, G g8, int i10, AbstractC0744z abstractC0744z, Function2 function2) {
        Object invoke;
        fk.c G5 = G(vVar, true, true, AbstractC5125d.f57090A.e(g8.f56004d), h.e(g8));
        if (G5 == null) {
            if (vVar instanceof t) {
                InterfaceC1170N interfaceC1170N = (InterfaceC1170N) ((t) vVar).f10430d;
                sk.o oVar = interfaceC1170N instanceof sk.o ? (sk.o) interfaceC1170N : null;
                if (oVar != null) {
                    G5 = oVar.f54936a;
                }
            }
            G5 = null;
        }
        if (G5 != null) {
            yk.f fVar = (yk.f) G5.f44781b.f10459d;
            yk.f version = C4809e.f54917e;
            Intrinsics.d(version, "version");
            p D10 = D(g8, (InterfaceC5126e) vVar.f10428b, (k) vVar.f10429c, i10, fVar.a(version.f57085b, version.f57086c, version.f57087d));
            if (D10 != null && (invoke = function2.invoke(((Pk.e) this.f692d).invoke(G5), D10)) != null) {
                if (Xj.r.a(abstractC0744z)) {
                    invoke = (g) invoke;
                    if (invoke instanceof Ek.d) {
                        return new y(((Number) ((Ek.d) invoke).f4298a).byteValue());
                    }
                    if (invoke instanceof Ek.v) {
                        return new y(((Number) ((Ek.v) invoke).f4298a).shortValue());
                    }
                    if (invoke instanceof Ek.k) {
                        return new y(((Number) ((Ek.k) invoke).f4298a).intValue());
                    }
                    if (invoke instanceof Ek.t) {
                        return new y(((Number) ((Ek.t) invoke).f4298a).longValue());
                    }
                }
                return invoke;
            }
        }
        return null;
    }

    public List N(v vVar, G g8, int i10) {
        p d7;
        p d8;
        k kVar = (k) vVar.f10429c;
        InterfaceC5126e interfaceC5126e = (InterfaceC5126e) vVar.f10428b;
        Boolean e10 = AbstractC5125d.f57090A.e(g8.f56004d);
        boolean e11 = h.e(g8);
        if (i10 == 1) {
            d8 = q7.b.d(g8, interfaceC5126e, kVar, (r12 & 8) == 0, (r12 & 16) == 0, true);
            return d8 == null ? CollectionsKt.emptyList() : A(this, vVar, d8, e10, e11, 8);
        }
        d7 = q7.b.d(g8, interfaceC5126e, kVar, (r12 & 8) == 0, (r12 & 16) == 0, true);
        if (d7 == null) {
            return CollectionsKt.emptyList();
        }
        return StringsKt.w1(d7.f54937a, "$delegate", false) != (i10 == 3) ? CollectionsKt.emptyList() : z(vVar, d7, true, true, e10, e11);
    }

    public void O(String str) {
        SparseArray sparseArray = (SparseArray) this.f692d;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f694f;
        HashMap hashMap = (HashMap) this.f691c;
        G2.n nVar = (G2.n) hashMap.get(str);
        if (nVar != null && nVar.f5520c.isEmpty() && nVar.f5521d.isEmpty()) {
            hashMap.remove(str);
            int i10 = nVar.f5518a;
            boolean z5 = sparseBooleanArray.get(i10);
            ((G2.p) this.f695g).f(nVar, z5);
            if (z5) {
                sparseArray.remove(i10);
                sparseBooleanArray.delete(i10);
            } else {
                sparseArray.put(i10, null);
                ((SparseBooleanArray) this.f693e).put(i10, true);
            }
        }
    }

    public void P(boolean z5) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f695g;
        if (z5) {
            atomicBoolean.set(true);
        } else if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        try {
            ((Y0) this.f694f).schedule(new g3.n(12, this), z5 ? 0 : 5000);
        } catch (RejectedExecutionException e10) {
            atomicBoolean.set(false);
            ((SentryOptions) this.f691c).getLogger().j(SentryLevel.WARNING, "Logs batch processor flush task rejected", e10);
        }
    }

    public void Q(String str) {
        this.f691c = str;
    }

    public void R(String str) {
        this.f692d = str;
    }

    public void S(String str) {
        this.f693e = str;
    }

    public void T(String str) {
        this.f695g = str;
    }

    public void U(String str) {
        this.f694f = str;
    }

    public void W(String str) {
        this.f690b = str;
    }

    public void X() {
        ((G2.p) this.f695g).b((HashMap) this.f691c);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f693e;
        int size = sparseBooleanArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((SparseArray) this.f692d).remove(sparseBooleanArray.keyAt(i10));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.f694f).clear();
    }

    public AbstractC4242s Y() {
        AtomicLong atomicLong;
        long j10;
        final int i10;
        ListenableFuture listenableFuture;
        Executor executor = D.f51784a;
        Z z5 = (Z) this.f690b;
        if (z5.isDone()) {
            return z5;
        }
        do {
            atomicLong = (AtomicLong) this.f692d;
            j10 = atomicLong.get();
            i10 = (int) (j10 >>> 32);
        } while (!atomicLong.compareAndSet(j10, ((((int) j10) + 1) & 4294967295L) | (i10 << 32)));
        AtomicReference atomicReference = (AtomicReference) this.f694f;
        Z z6 = new Z();
        ListenableFuture listenableFuture2 = (ListenableFuture) atomicReference.getAndSet(z6);
        if (listenableFuture2 == null) {
            M2 a2 = AbstractC2332v8.a(new C3.h(i10, 7, this));
            c0 c0Var = new c0();
            c0Var.f51829i = new a0(c0Var, a2);
            executor.execute(c0Var);
            listenableFuture = c0Var;
        } else {
            InterfaceC4223A interfaceC4223A = new InterfaceC4223A() { // from class: com.google.android.gms.internal.measurement.T7
                @Override // md.InterfaceC4223A
                public final /* synthetic */ ListenableFuture apply(Object obj) {
                    return A8.a.this.a0(i10);
                }
            };
            int i11 = AbstractC2332v8.f30472a;
            listenableFuture = AbstractRunnableC4227c.q(listenableFuture2, Throwable.class, new P6(4, AbstractC2173f8.a(), interfaceC4223A), (Y) this.f695g);
        }
        z6.n(listenableFuture);
        U7 u72 = new U7(this, i10);
        z6.z(new Ac.d(7, this, z6, u72, false), executor);
        return u72;
    }

    public C2890I Z(String str, String str2, String str3) {
        Context context = (Context) this.f691c;
        return new C2890I((Context) this.f691c, str, str2, str3, new C2908f0(context, (sc.n) this.f695g, (sc.h) this.f690b, str), (dc.V0) this.f692d, (ExecutorService) this.f693e, (ScheduledExecutorService) this.f694f, (sc.n) this.f695g, DefaultClock.getInstance(), new C2892K(context, str));
    }

    @Override // Mk.InterfaceC0603c
    public ArrayList a(W proto, InterfaceC5126e nameResolver) {
        int collectionSizeOrDefault;
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        Object i10 = proto.i(xk.k.f57766h);
        Intrinsics.c(i10, "proto.getExtension(JvmPr….typeParameterAnnotation)");
        Iterable<C4988g> iterable = (Iterable) i10;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (C4988g it : iterable) {
            Intrinsics.c(it, "it");
            arrayList.add(((i) this.f695g).E0(it, nameResolver));
        }
        return arrayList;
    }

    public AbstractC4242s a0(int i10) {
        D d7;
        AtomicLong atomicLong = (AtomicLong) this.f692d;
        if (((int) (atomicLong.get() >>> 32)) > i10) {
            N n = N.f51801h;
            return n != null ? n : new N();
        }
        V7 v72 = new V7(i10);
        while (true) {
            AtomicReference atomicReference = (AtomicReference) this.f693e;
            V7 v73 = (V7) atomicReference.get();
            if (v73 != null && v73.f30027h > i10) {
                N n3 = N.f51801h;
                return n3 != null ? n3 : new N();
            }
            while (!atomicReference.compareAndSet(v73, v72)) {
                if (atomicReference.get() != v73) {
                    break;
                }
            }
            if (((int) (atomicLong.get() >>> 32)) > i10) {
                v72.cancel(true);
                while (!atomicReference.compareAndSet(v72, null) && atomicReference.get() == v72) {
                }
                return v72;
            }
            J6 j62 = (J6) this.f691c;
            InterfaceC4249z interfaceC4249z = (InterfaceC4249z) j62.f29760b;
            if (interfaceC4249z == null || (d7 = (D) j62.f29761c) == null) {
                v72.n((Z) this.f690b);
                return v72;
            }
            M2 a2 = AbstractC2332v8.a(interfaceC4249z);
            c0 c0Var = new c0();
            c0Var.f51829i = new a0(c0Var, a2);
            d7.execute(c0Var);
            v72.n(c0Var);
            return v72;
        }
    }

    @Override // Mk.InterfaceC0601a
    public Object c(v container, G proto, AbstractC0744z abstractC0744z) {
        Intrinsics.d(container, "container");
        Intrinsics.d(proto, "proto");
        return M(container, proto, 3, abstractC0744z, C4806b.f54911c);
    }

    @Override // io.sentry.logger.a
    public void close(boolean z5) {
        Y0 y02 = (Y0) this.f694f;
        if (z5) {
            P(true);
            y02.submit(new D0(3, this));
        } else {
            y02.a(((SentryOptions) this.f691c).getShutdownTimeoutMillis());
            while (!((ConcurrentLinkedQueue) this.f693e).isEmpty()) {
                B();
            }
        }
    }

    @Override // Mk.InterfaceC0603c
    public List d(v vVar, G proto) {
        Intrinsics.d(proto, "proto");
        return N(vVar, proto, 3);
    }

    @Override // io.sentry.logger.a
    public void flush(long j10) {
        P(true);
        try {
            Zg.a aVar = (Zg.a) this.f690b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            aVar.getClass();
            ((n) aVar.f19319b).tryAcquireSharedNanos(1, timeUnit.toNanos(j10));
        } catch (InterruptedException e10) {
            ((SentryOptions) this.f691c).getLogger().j(SentryLevel.ERROR, "Failed to flush log events", e10);
            Thread.currentThread().interrupt();
        }
    }

    @Override // v8.InterfaceC5029a
    public void g() {
        C4912e c4912e = (C4912e) this.f690b;
        if (c4912e == null) {
            return;
        }
        this.f690b = null;
        J.x((dl.G) this.f691c, (AbstractC3026C) this.f693e, null, new C4913f(c4912e, this, null, 1), 2);
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f689a) {
            case 0:
                String publicKey = (String) ((C4724c) this.f691c).f54621a;
                String mobileSessionId = (String) ((C4724c) this.f692d).f54621a;
                K8.d paymentSessionDetails = (K8.d) ((C4724c) this.f693e).f54621a;
                Context context = (Context) ((C4724c) this.f694f).f54621a;
                E8.a sendLogsUseCase = (E8.a) ((InterfaceC4725d) this.f690b).get();
                boolean booleanValue = ((Boolean) ((C4724c) this.f695g).f54621a).booleanValue();
                Intrinsics.d(publicKey, "publicKey");
                Intrinsics.d(mobileSessionId, "mobileSessionId");
                Intrinsics.d(paymentSessionDetails, "paymentSessionDetails");
                Intrinsics.d(context, "context");
                Intrinsics.d(sendLogsUseCase, "sendLogsUseCase");
                return new C4910c(publicKey, mobileSessionId, paymentSessionDetails, context, sendLogsUseCase, booleanValue);
            default:
                boolean booleanValue2 = ((Boolean) ((b) this.f695g).get()).booleanValue();
                B9.c styleProvider = (B9.c) ((InterfaceC4725d) this.f690b).get();
                P9.g gVar = new P9.g();
                Function1 function1 = (Function1) ((C4724c) this.f691c).f54621a;
                K8.a logDetails = (K8.a) ((C4724c) this.f692d).f54621a;
                K8.c logger = (K8.c) ((C4724c) this.f693e).f54621a;
                F9.c cVar = (F9.c) ((C4724c) this.f694f).f54621a;
                Intrinsics.d(styleProvider, "styleProvider");
                Intrinsics.d(logDetails, "logDetails");
                Intrinsics.d(logger, "logger");
                return new J9.v(booleanValue2, styleProvider, gVar, function1, logger, logDetails, cVar != null ? cVar.f5010g : false);
        }
    }

    @Override // Mk.InterfaceC0603c
    public List h(v vVar, G proto) {
        Intrinsics.d(proto, "proto");
        return N(vVar, proto, 2);
    }

    @Override // Mk.InterfaceC0603c
    public List j(v container, C5000t c5000t) {
        Intrinsics.d(container, "container");
        String string = ((InterfaceC5126e) container.f10428b).getString(c5000t.f56381d);
        String desc = yk.b.b(((t) container).f10423g.c());
        Intrinsics.d(desc, "desc");
        return A(this, container, new p(string + '#' + desc), null, false, 60);
    }

    public di.k n() {
        di.k kVar = new di.k();
        kVar.f42683a = (String) this.f691c;
        String str = (String) this.f692d;
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"email\" is null.");
        }
        kVar.f42684b = str;
        String str2 = (String) this.f693e;
        if (str2 == null) {
            throw new IllegalStateException("Nonnull field \"id\" is null.");
        }
        kVar.f42685c = str2;
        kVar.f42686d = (String) this.f694f;
        kVar.f42687e = (String) this.f695g;
        kVar.f42688f = (String) this.f690b;
        return kVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if ((r11 & 64) == 64) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r11.f10425i != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        if ((r11 & 64) == 64) goto L11;
     */
    @Override // Mk.InterfaceC0603c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List o(Mk.v r10, Ak.AbstractC0105b r11, int r12, int r13, uk.Z r14) {
        /*
            r9 = this;
            java.lang.String r14 = "callableProto"
            kotlin.jvm.internal.Intrinsics.d(r11, r14)
            java.lang.String r14 = "kind"
            h1.AbstractC3533l.p(r12, r14)
            java.lang.Object r14 = r10.f10428b
            wk.e r14 = (wk.InterfaceC5126e) r14
            java.lang.Object r0 = r10.f10429c
            I3.k r0 = (I3.k) r0
            r1 = 0
            sk.p r12 = D(r11, r14, r0, r12, r1)
            if (r12 == 0) goto L92
            boolean r14 = r11 instanceof uk.C5005y
            r0 = 32
            r2 = 64
            r3 = 1
            if (r14 == 0) goto L30
            uk.y r11 = (uk.C5005y) r11
            int r11 = r11.f56424c
            r14 = r11 & 32
            if (r14 != r0) goto L2b
            goto L2e
        L2b:
            r11 = r11 & r2
            if (r11 != r2) goto L55
        L2e:
            r1 = r3
            goto L55
        L30:
            boolean r14 = r11 instanceof uk.G
            if (r14 == 0) goto L41
            uk.G r11 = (uk.G) r11
            int r11 = r11.f56003c
            r14 = r11 & 32
            if (r14 != r0) goto L3d
            goto L40
        L3d:
            r11 = r11 & r2
            if (r11 != r2) goto L55
        L40:
            goto L2e
        L41:
            boolean r14 = r11 instanceof uk.C4993l
            if (r14 == 0) goto L7a
            r11 = r10
            Mk.t r11 = (Mk.t) r11
            uk.i r14 = r11.f10424h
            uk.i r0 = uk.EnumC4990i.ENUM_CLASS
            if (r14 != r0) goto L50
            r1 = 2
            goto L55
        L50:
            boolean r11 = r11.f10425i
            if (r11 == 0) goto L55
            goto L2e
        L55:
            int r13 = r13 + r1
            sk.p r5 = new sk.p
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = r12.f54937a
            r11.append(r12)
            r11.append(r2)
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            r5.<init>(r11)
            r7 = 0
            r8 = 60
            r6 = 0
            r3 = r9
            r4 = r10
            java.util.List r10 = A(r3, r4, r5, r6, r7, r8)
            return r10
        L7a:
            java.lang.UnsupportedOperationException r10 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Unsupported message: "
            r12.<init>(r13)
            java.lang.Class r11 = r11.getClass()
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            r10.<init>(r11)
            throw r10
        L92:
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: A8.a.o(Mk.v, Ak.b, int, int, uk.Z):java.util.List");
    }

    @Override // Mk.InterfaceC0603c
    public List p(v vVar, AbstractC0105b proto, int i10) {
        Intrinsics.d(proto, "proto");
        AbstractC3533l.p(i10, "kind");
        if (i10 == 2) {
            return N(vVar, (G) proto, 1);
        }
        p D10 = D(proto, (InterfaceC5126e) vVar.f10428b, (k) vVar.f10429c, i10, false);
        return D10 == null ? CollectionsKt.emptyList() : A(this, vVar, D10, null, false, 60);
    }

    @Override // Mk.InterfaceC0603c
    public ArrayList q(Q proto, InterfaceC5126e nameResolver) {
        int collectionSizeOrDefault;
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        Object i10 = proto.i(xk.k.f57764f);
        Intrinsics.c(i10, "proto.getExtension(JvmProtoBuf.typeAnnotation)");
        Iterable<C4988g> iterable = (Iterable) i10;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (C4988g it : iterable) {
            Intrinsics.c(it, "it");
            arrayList.add(((i) this.f695g).E0(it, nameResolver));
        }
        return arrayList;
    }

    @Override // v8.InterfaceC5029a
    public void r() {
        if (((C4912e) this.f690b) != null) {
            return;
        }
        C4912e c4912e = new C4912e(this);
        this.f690b = c4912e;
        J.x((dl.G) this.f691c, (AbstractC3026C) this.f693e, null, new C4913f(c4912e, this, null, 0), 2);
    }

    @Override // Mk.InterfaceC0603c
    public List t(v vVar, AbstractC0105b proto, int i10) {
        Intrinsics.d(proto, "proto");
        AbstractC3533l.p(i10, "kind");
        p D10 = D(proto, (InterfaceC5126e) vVar.f10428b, (k) vVar.f10429c, i10, false);
        return D10 != null ? A(this, vVar, new p(B.q(new StringBuilder(), D10.f54937a, "@0")), null, false, 60) : CollectionsKt.emptyList();
    }

    @Override // Mk.InterfaceC0603c
    public ArrayList v(t container) {
        Intrinsics.d(container, "container");
        InterfaceC1170N interfaceC1170N = (InterfaceC1170N) container.f10430d;
        sk.o oVar = interfaceC1170N instanceof sk.o ? (sk.o) interfaceC1170N : null;
        fk.c cVar = oVar != null ? oVar.f54936a : null;
        if (cVar == null) {
            throw new IllegalStateException(("Class for loading annotations is not found: " + container.f10423g.b()).toString());
        }
        ArrayList arrayList = new ArrayList(1);
        Class klass = cVar.f44780a;
        Intrinsics.d(klass, "klass");
        Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
        Intrinsics.c(declaredAnnotations, "klass.declaredAnnotations");
        for (Annotation annotation : declaredAnnotations) {
            Intrinsics.c(annotation, "annotation");
            Class A9 = A2.k.A(A2.k.r(annotation));
            q L10 = L(AbstractC3410e.a(A9), new C3317a(annotation), arrayList);
            if (L10 != null) {
                android.support.v4.media.session.a.D(L10, annotation, A9);
            }
        }
        return arrayList;
    }

    @Override // Mk.InterfaceC0601a
    public Object w(v container, G proto, AbstractC0744z abstractC0744z) {
        Intrinsics.d(container, "container");
        Intrinsics.d(proto, "proto");
        return M(container, proto, 2, abstractC0744z, C4807c.f54912c);
    }

    @Override // v8.InterfaceC5029a
    public C3442d x() {
        return (C3442d) this.f695g;
    }

    public List z(v vVar, p pVar, boolean z5, boolean z6, Boolean bool, boolean z10) {
        List list;
        fk.c G5 = G(vVar, z5, z6, bool, z10);
        if (G5 == null) {
            if (vVar instanceof t) {
                InterfaceC1170N interfaceC1170N = (InterfaceC1170N) ((t) vVar).f10430d;
                sk.o oVar = interfaceC1170N instanceof sk.o ? (sk.o) interfaceC1170N : null;
                if (oVar != null) {
                    G5 = oVar.f54936a;
                }
            }
            G5 = null;
        }
        return (G5 == null || (list = (List) ((C4805a) ((Pk.e) this.f692d).invoke(G5)).f54908a.get(pVar)) == null) ? CollectionsKt.emptyList() : list;
    }

    public a(Tc.e eVar, b bVar, InterfaceC4725d interfaceC4725d, C4724c c4724c, C4724c c4724c2, C4724c c4724c3, C4724c c4724c4) {
        this.f689a = 1;
        this.f695g = bVar;
        this.f690b = interfaceC4725d;
        this.f691c = c4724c;
        this.f692d = c4724c2;
        this.f693e = c4724c3;
        this.f694f = c4724c4;
    }

    public a(Tc.e eVar, C4724c c4724c, C4724c c4724c2, C4724c c4724c3, C4724c c4724c4, InterfaceC4725d interfaceC4725d, C4724c c4724c5) {
        this.f689a = 0;
        this.f691c = c4724c;
        this.f692d = c4724c2;
        this.f693e = c4724c3;
        this.f694f = c4724c4;
        this.f690b = interfaceC4725d;
        this.f695g = c4724c5;
    }

    public a(Context context, sc.n nVar, sc.h hVar) {
        this.f689a = 7;
        dc.V0 v02 = new dc.V0(context);
        ExecutorService R5 = AbstractC2931r0.R(context);
        ScheduledExecutorService scheduledExecutorService = AbstractC2935t0.f42261a;
        this.f691c = ((Context) Preconditions.checkNotNull(context)).getApplicationContext();
        this.f695g = (sc.n) Preconditions.checkNotNull(nVar);
        this.f690b = (sc.h) Preconditions.checkNotNull(hVar);
        this.f692d = (dc.V0) Preconditions.checkNotNull(v02);
        this.f693e = (ExecutorService) Preconditions.checkNotNull(R5);
        this.f694f = (ScheduledExecutorService) Preconditions.checkNotNull(scheduledExecutorService);
    }

    public a(InterfaceC4249z interfaceC4249z) {
        this.f689a = 6;
        long j10 = LinearLayoutManager.INVALID_OFFSET;
        this.f692d = new AtomicLong((j10 & 4294967295L) | (j10 << 32));
        this.f693e = new AtomicReference(null);
        this.f694f = new AtomicReference(null);
        D d7 = D.f51784a;
        this.f695g = new Y(d7);
        Z z5 = new Z();
        this.f690b = z5;
        J6 j62 = new J6();
        j62.f29760b = interfaceC4249z;
        j62.f29761c = d7;
        this.f691c = j62;
        z5.z(j62, d7);
    }

    public a(C4700a createPaymentContextUseCase, String publicKey, String sessionSecret, Ve.a aVar, C4910c logger, K8.b bVar) {
        this.f689a = 4;
        Intrinsics.d(createPaymentContextUseCase, "createPaymentContextUseCase");
        Intrinsics.d(publicKey, "publicKey");
        Intrinsics.d(sessionSecret, "sessionSecret");
        Intrinsics.d(logger, "logger");
        this.f691c = createPaymentContextUseCase;
        this.f692d = publicKey;
        this.f693e = sessionSecret;
        this.f694f = aVar;
        this.f695g = logger;
        this.f690b = bVar;
    }

    public a(C3001A c3001a, V0 v02, l lVar, C3318b c3318b) {
        this.f689a = 13;
        this.f689a = 13;
        this.f691c = c3318b;
        this.f692d = lVar.c(new C4449i(4, this));
        this.f693e = c3001a;
        this.f694f = v02;
        this.f695g = new i((InterfaceC1206y) c3001a, v02);
        this.f690b = yk.f.f58555g;
    }

    public a(ie.i logger, pm.a scope, InterfaceC0848d clazz, mm.a aVar, C4179a c4179a) {
        this.f689a = 11;
        Intrinsics.d(logger, "logger");
        Intrinsics.d(scope, "scope");
        Intrinsics.d(clazz, "clazz");
        this.f691c = logger;
        this.f692d = scope;
        this.f693e = clazz;
        this.f694f = aVar;
        this.f695g = c4179a;
        this.f690b = "t:'" + qm.a.a(clazz) + "' - q:'" + aVar + '\'';
    }

    public a(dl.G scope) {
        this.f689a = 14;
        C1351z lifecycle = ProcessLifecycleOwner.f21678i.f21684f;
        C4061e c4061e = dl.W.f42970a;
        el.c mainDispatcher = il.o.f47249a.f44245e;
        Intrinsics.d(scope, "scope");
        Intrinsics.d(lifecycle, "lifecycle");
        Intrinsics.d(mainDispatcher, "mainDispatcher");
        this.f691c = scope;
        this.f692d = lifecycle;
        this.f693e = mainDispatcher;
        fl.i a2 = A0.a(-1, null, null, 6);
        this.f694f = a2;
        this.f695g = new C3442d(a2, false);
    }

    public a(SentryOptions sentryOptions, L0 l02) {
        this.f689a = 12;
        Y0 y02 = new Y0(sentryOptions);
        this.f695g = new AtomicBoolean(false);
        this.f690b = new Zg.a(24);
        this.f691c = sentryOptions;
        this.f692d = l02;
        this.f693e = new ConcurrentLinkedQueue();
        this.f694f = y02;
    }

    public a(int i10) {
        this.f689a = i10;
        switch (i10) {
            case 9:
                break;
            case 10:
                EnumC3996a enumC3996a = EnumC3996a.f50273a;
                this.f691c = new ie.i(10);
                this.f692d = new C2912h0(this);
                this.f693e = new nm.a(this);
                this.f694f = new C2914i0(this);
                this.f695g = new io.flutter.plugin.platform.y(this);
                this.f690b = new Ih.g(this);
                new HashMap();
                break;
            default:
                this.f691c = new int[]{2131230847, 2131230845, 2131230771};
                this.f692d = new int[]{2131230795, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.f693e = new int[]{2131230844, 2131230846, 2131230788, R.drawable.abc_text_cursor_material, 2131230841, 2131230842, 2131230843};
                this.f694f = new int[]{2131230820, R.drawable.abc_cab_background_internal_bg, 2131230819};
                this.f695g = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                this.f690b = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                break;
        }
    }

    public a(E2.b bVar, File file) {
        this.f689a = 2;
        this.f691c = new HashMap();
        this.f692d = new SparseArray();
        this.f693e = new SparseBooleanArray();
        this.f694f = new SparseBooleanArray();
        G2.o oVar = bVar != null ? new G2.o(bVar) : null;
        File file2 = new File(file, "cached_content_index.exi");
        D0.a aVar = new D0.a();
        aVar.f3051b = null;
        aVar.f3052c = null;
        i iVar = new i();
        iVar.f18534a = file2;
        iVar.f18535b = new File(file2.getPath() + ".bak");
        aVar.f3053d = iVar;
        if (oVar != null) {
            this.f695g = oVar;
            this.f690b = aVar;
        } else {
            String str = P.f2293a;
            this.f695g = aVar;
            this.f690b = oVar;
        }
    }
}
