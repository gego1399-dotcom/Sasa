package com.google.android.gms.internal.identity;

import Bd.o;
import Rh.C;
import Sh.j;
import a5.C1127c;
import android.app.Activity;
import android.content.ContentValues;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import coil.memory.MemoryCache$Key;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.recaptchabase.ExecuteRequest;
import com.google.android.gms.recaptchabase.InitRequest;
import com.google.firebase.messaging.C2637g;
import com.google.protobuf.A;
import com.google.protobuf.AbstractC2663k;
import com.google.protobuf.AbstractC2680t;
import com.google.protobuf.C2656g0;
import com.google.protobuf.C2658h0;
import com.google.protobuf.InterfaceC2668m0;
import com.google.protobuf.V;
import com.google.protobuf.V0;
import com.google.protobuf.Z;
import com.google.protobuf.y0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.shakebugs.shake.internal.C2738f1;
import com.shakebugs.shake.internal.InterfaceC2803w1;
import com.shakebugs.shake.internal.a7;
import com.shakebugs.shake.internal.ba;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.g7;
import com.shakebugs.shake.internal.l6;
import com.shakebugs.shake.internal.r7;
import com.shakebugs.shake.internal.s7;
import com.shakebugs.shake.internal.x7;
import com.shakebugs.shake.internal.y6;
import com.shakebugs.shake.internal.z6;
import com.shakebugs.shake.report.ReportType;
import dc.AbstractC2931r0;
import dc.C2897a0;
import dc.O;
import de.C2951b;
import de.C2957h;
import de.C2960k;
import de.C2963n;
import de.F;
import de.v;
import e5.i;
import f5.a;
import fc.AbstractC3295a;
import fc.C3297c;
import fc.e;
import fc.g;
import fe.d;
import ge.c;
import h0.AbstractC3510v;
import h1.z;
import h5.C3547b;
import h5.InterfaceC3552g;
import hi.p;
import hi.u;
import ib.C3739r;
import ib.C3740s;
import ie.h;
import j5.n;
import j5.q;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import le.r;
import n5.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.w3c.dom.Node;
import tc.C4874j;

/* renamed from: com.google.android.gms.internal.location.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public /* synthetic */ class C2111q implements RemoteCall, z6, r7, c, InterfaceC3552g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29521a;

    /* renamed from: b, reason: collision with root package name */
    public Object f29522b;

    public /* synthetic */ C2111q(int i10) {
        this.f29521a = i10;
    }

    public static C2111q c(j jVar) {
        p pVar = new p();
        jVar.a(new u(pVar));
        return new C2111q(26, pVar);
    }

    public static C2111q i(AbstractC2680t abstractC2680t) {
        C2111q c2111q = abstractC2680t.f33524c;
        return c2111q != null ? c2111q : new C2111q(abstractC2680t);
    }

    public static boolean p(int i10) {
        return (48 <= i10 && i10 <= 57) || i10 == 35 || i10 == 42;
    }

    public static boolean q(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    public static q s(i iVar, j5.j jVar, MemoryCache$Key memoryCache$Key, C3547b c3547b) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(jVar.f49877a.getResources(), c3547b.f46146a);
        Map map = c3547b.f46147b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean z5 = false;
        boolean booleanValue = bool == null ? false : bool.booleanValue();
        Bitmap.Config[] configArr = f.f52153a;
        if (iVar != null && iVar.f43991g) {
            z5 = true;
        }
        return new q(bitmapDrawable, jVar, 1, memoryCache$Key, str, booleanValue, z5);
    }

    public static String x(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    public void A(int i10, AbstractC2663k abstractC2663k) {
        ((AbstractC2680t) this.f29522b).P0(i10, abstractC2663k);
    }

    public void B(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((AbstractC2680t) this.f29522b).P0(i10, (AbstractC2663k) list.get(i11));
        }
    }

    public void C(int i10, double d7) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        abstractC2680t.getClass();
        abstractC2680t.T0(i10, Double.doubleToRawLongBits(d7));
    }

    public void D(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                double doubleValue = ((Double) list.get(i11)).doubleValue();
                abstractC2680t.getClass();
                abstractC2680t.T0(i10, Double.doubleToRawLongBits(doubleValue));
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Double) list.get(i13)).getClass();
            Logger logger = AbstractC2680t.f33522d;
            i12 += 8;
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.U0(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    public void E(int i10) {
        ((AbstractC2680t) this.f29522b).b1(i10, 4);
    }

    public void F(int i10, int i11) {
        ((AbstractC2680t) this.f29522b).V0(i10, i11);
    }

    public void G(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2680t.V0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += AbstractC2680t.o0(((Integer) list.get(i13)).intValue());
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.W0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public void H(int i10, int i11) {
        ((AbstractC2680t) this.f29522b).R0(i10, i11);
    }

    public void I(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2680t.R0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Integer) list.get(i13)).getClass();
            Logger logger = AbstractC2680t.f33522d;
            i12 += 4;
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.S0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public void J(int i10, long j10) {
        ((AbstractC2680t) this.f29522b).T0(i10, j10);
    }

    public void K(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2680t.T0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            Logger logger = AbstractC2680t.f33522d;
            i12 += 8;
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.U0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public void L(int i10, float f6) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        abstractC2680t.getClass();
        abstractC2680t.R0(i10, Float.floatToRawIntBits(f6));
    }

    public void M(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                float floatValue = ((Float) list.get(i11)).floatValue();
                abstractC2680t.getClass();
                abstractC2680t.R0(i10, Float.floatToRawIntBits(floatValue));
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Float) list.get(i13)).getClass();
            Logger logger = AbstractC2680t.f33522d;
            i12 += 4;
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.S0(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
            i11++;
        }
    }

    public void N(int i10, Object obj, y0 y0Var) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        abstractC2680t.b1(i10, 3);
        y0Var.e((InterfaceC2668m0) obj, abstractC2680t.f33524c);
        abstractC2680t.b1(i10, 4);
    }

    public void O(int i10, List list, y0 y0Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            N(i10, list.get(i11), y0Var);
        }
    }

    public void P(int i10, int i11) {
        ((AbstractC2680t) this.f29522b).V0(i10, i11);
    }

    public void Q(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2680t.V0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += AbstractC2680t.o0(((Integer) list.get(i13)).intValue());
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.W0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public void R(int i10, long j10) {
        ((AbstractC2680t) this.f29522b).e1(i10, j10);
    }

    public void S(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2680t.e1(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += AbstractC2680t.H0(((Long) list.get(i13)).longValue());
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.f1(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public void T(int i10, o oVar, C2658h0 c2658h0) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        abstractC2680t.getClass();
        for (Map.Entry entry : c2658h0.entrySet()) {
            abstractC2680t.b1(i10, 2);
            abstractC2680t.d1(C2656g0.a(oVar, entry.getKey(), entry.getValue()));
            Object key = entry.getKey();
            Object value = entry.getValue();
            A.e(abstractC2680t, (V0) oVar.f1973b, 1, key);
            A.e(abstractC2680t, (V0) oVar.f1974c, 2, value);
        }
    }

    public void U(int i10, Object obj, y0 y0Var) {
        ((AbstractC2680t) this.f29522b).X0(i10, (InterfaceC2668m0) obj, y0Var);
    }

    public void V(int i10, List list, y0 y0Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            U(i10, list.get(i11), y0Var);
        }
    }

    public void W(int i10, int i11) {
        ((AbstractC2680t) this.f29522b).R0(i10, i11);
    }

    public void X(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2680t.R0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Integer) list.get(i13)).getClass();
            Logger logger = AbstractC2680t.f33522d;
            i12 += 4;
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.S0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public void Y(int i10, long j10) {
        ((AbstractC2680t) this.f29522b).T0(i10, j10);
    }

    public void Z(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2680t.T0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            Logger logger = AbstractC2680t.f33522d;
            i12 += 8;
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.U0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.shakebugs.shake.internal.r7
    public Sensor a(int i10) {
        SensorManager sensorManager;
        sensorManager = ((s7) this.f29522b).f41094a;
        return sensorManager.getDefaultSensor(i10);
    }

    public void a0(int i10, int i11) {
        ((AbstractC2680t) this.f29522b).c1(i10, (i11 >> 31) ^ (i11 << 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) {
        switch (this.f29521a) {
            case 0:
                LocationSettingsRequest locationSettingsRequest = (LocationSettingsRequest) this.f29522b;
                Preconditions.checkArgument(true, "locationSettingsRequest can't be null");
                T t9 = (T) ((F) obj).getService();
                BinderC2112s binderC2112s = new BinderC2112s(0, (C4874j) obj2);
                Parcel I02 = t9.I0();
                AbstractC2105k.b(I02, locationSettingsRequest);
                I02.writeStrongBinder(binderC2112s);
                I02.writeString(null);
                t9.L0(63, I02);
                break;
            case 12:
                Api api = fc.f.m;
                ExecuteRequest executeRequest = (ExecuteRequest) this.f29522b;
                e eVar = new e(0, (C4874j) obj2);
                C3297c c3297c = (C3297c) ((g) obj).getService();
                c3297c.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i10 = AbstractC3295a.f44652a;
                obtain.writeStrongBinder(eVar);
                obtain.writeInt(1);
                executeRequest.writeToParcel(obtain, 0);
                c3297c.E0(2, obtain);
                break;
            default:
                Api api2 = fc.f.m;
                InitRequest initRequest = (InitRequest) this.f29522b;
                e eVar2 = new e(1, (C4874j) obj2);
                C3297c c3297c2 = (C3297c) ((g) obj).getService();
                c3297c2.getClass();
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
                int i11 = AbstractC3295a.f44652a;
                obtain2.writeStrongBinder(eVar2);
                obtain2.writeInt(1);
                initRequest.writeToParcel(obtain2, 0);
                c3297c2.E0(1, obtain2);
                break;
        }
    }

    @Override // h5.InterfaceC3552g
    public void b(int i10) {
    }

    public void b0(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                int intValue = ((Integer) list.get(i11)).intValue();
                abstractC2680t.c1(i10, (intValue >> 31) ^ (intValue << 1));
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += AbstractC2680t.y0(((Integer) list.get(i13)).intValue());
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            int intValue2 = ((Integer) list.get(i11)).intValue();
            abstractC2680t.d1((intValue2 >> 31) ^ (intValue2 << 1));
            i11++;
        }
    }

    public void c0(int i10, long j10) {
        ((AbstractC2680t) this.f29522b).e1(i10, (j10 >> 63) ^ (j10 << 1));
    }

    public hi.j d() {
        hi.j jVar = new hi.j();
        Long l10 = (Long) this.f29522b;
        if (l10 == null) {
            throw new IllegalStateException("Nonnull field \"textureId\" is null.");
        }
        jVar.f46409a = l10;
        return jVar;
    }

    public void d0(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                long longValue = ((Long) list.get(i11)).longValue();
                abstractC2680t.e1(i10, (longValue >> 63) ^ (longValue << 1));
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += AbstractC2680t.A0(((Long) list.get(i13)).longValue());
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            long longValue2 = ((Long) list.get(i11)).longValue();
            abstractC2680t.f1((longValue2 >> 63) ^ (longValue2 << 1));
            i11++;
        }
    }

    public C3740s e() {
        return new C3740s((C3739r) this.f29522b);
    }

    public void e0(int i10) {
        ((AbstractC2680t) this.f29522b).b1(i10, 3);
    }

    @Override // ge.c
    public Object f(C2957h c2957h, Object obj, Object obj2) {
        switch (this.f29521a) {
            case 8:
                return ((C2951b) obj2).f(((C2957h) this.f29522b).n(c2957h), (r) obj);
            case 10:
                v vVar = (v) obj;
                F f6 = (F) this.f29522b;
                C2963n c2963n = f6.f42345f;
                if (!c2957h.isEmpty() && vVar.g()) {
                    ie.g gVar = vVar.d().f47159a;
                    ie.g k10 = F.k(gVar);
                    f6.m(gVar);
                    c2963n.b(k10);
                    return null;
                }
                Iterator it = vVar.e().iterator();
                while (it.hasNext()) {
                    ie.g gVar2 = ((h) it.next()).f47159a;
                    ie.g k11 = F.k(gVar2);
                    f6.m(gVar2);
                    c2963n.b(k11);
                }
                return null;
            case 14:
                return !((Boolean) obj).booleanValue() ? ((c) this.f29522b).f(c2957h, null, obj2) : obj2;
            default:
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    d dVar = (d) ((Map.Entry) it2.next()).getValue();
                    if (!dVar.f44685d) {
                        ((fe.e) this.f29522b).f(new d(dVar.f44682a, dVar.f44683b, dVar.f44684c, true, dVar.f44686e));
                    }
                }
                return null;
        }
    }

    public void f0(int i10, String str) {
        ((AbstractC2680t) this.f29522b).Z0(i10, str);
    }

    public void g() {
        ((AbstractC3510v) this.f29522b).getClass();
        Intrinsics.areEqual(null, null);
    }

    public void g0(int i10, List list) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!(list instanceof Z)) {
            while (i11 < list.size()) {
                abstractC2680t.Z0(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        Z z5 = (Z) list;
        while (i11 < list.size()) {
            Object j10 = z5.j(i11);
            if (j10 instanceof String) {
                abstractC2680t.Z0(i10, (String) j10);
            } else {
                abstractC2680t.P0(i10, (AbstractC2663k) j10);
            }
            i11++;
        }
    }

    @Override // h5.InterfaceC3552g
    public C3547b h(MemoryCache$Key memoryCache$Key) {
        return null;
    }

    public void h0(int i10, int i11) {
        ((AbstractC2680t) this.f29522b).c1(i10, i11);
    }

    public void i0(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2680t.c1(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += AbstractC2680t.F0(((Integer) list.get(i13)).intValue());
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.d1(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public boolean j(String str) {
        String o3 = o(str);
        return "1".equals(o3) || Boolean.parseBoolean(o3);
    }

    public void j0(int i10, long j10) {
        ((AbstractC2680t) this.f29522b).e1(i10, j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
    
        if (r7 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0149, code lost:
    
        if (r0 != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0150, code lost:
    
        if (r7 == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0135, code lost:
    
        if (r1 <= 1) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0141, code lost:
    
        if (java.lang.Math.abs(r2 - r5) > r9) goto L91;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0157 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h5.C3547b k(j5.j r18, coil.memory.MemoryCache$Key r19, k5.f r20, int r21) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.identity.C2111q.k(j5.j, coil.memory.MemoryCache$Key, k5.f, int):h5.b");
    }

    public void k0(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2680t.e1(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += AbstractC2680t.H0(((Long) list.get(i13)).longValue());
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.f1(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public Integer l(String str) {
        String o3 = o(str);
        if (TextUtils.isEmpty(o3)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(o3));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + x(str) + "(" + o3 + ") into an int");
            return null;
        }
    }

    public void l0(O o3) {
        ((C2897a0) this.f29522b).b(new String[]{String.valueOf(o3.f41973a)});
        AbstractC2931r0.c(2);
    }

    public JSONArray m(String str) {
        String o3 = o(str);
        if (TextUtils.isEmpty(o3)) {
            return null;
        }
        try {
            return new JSONArray(o3);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + x(str) + ": " + o3 + ", falling back to default");
            return null;
        }
    }

    public void m0(O o3) {
        C2897a0 c2897a0 = (C2897a0) this.f29522b;
        Clock clock = c2897a0.f42046g;
        long j10 = o3.f41974b;
        long j11 = o3.f41973a;
        if (j10 != 0) {
            if (j10 + 14400000 < clock.currentTimeMillis()) {
                c2897a0.b(new String[]{String.valueOf(j11)});
                AbstractC2931r0.c(2);
                return;
            }
            return;
        }
        long currentTimeMillis = clock.currentTimeMillis();
        SQLiteDatabase c2 = c2897a0.c("Error opening database for getNumStoredHits.");
        if (c2 == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_first_send_time", Long.valueOf(currentTimeMillis));
        try {
            c2.update("gtm_hits", contentValues, "hit_id=?", new String[]{String.valueOf(j11)});
        } catch (SQLiteException e10) {
            String message = e10.getMessage();
            StringBuilder sb2 = new StringBuilder(C.f(70, message));
            sb2.append("Error setting HIT_FIRST_DISPATCH_TIME for hitId ");
            sb2.append(j11);
            sb2.append(": ");
            sb2.append(message);
            AbstractC2931r0.s(sb2.toString());
            c2897a0.b(new String[]{String.valueOf(j11)});
        }
    }

    public String n(Resources resources, String str, String str2) {
        String[] strArr;
        String o3 = o(str2);
        if (!TextUtils.isEmpty(o3)) {
            return o3;
        }
        String o10 = o(str2.concat("_loc_key"));
        if (TextUtils.isEmpty(o10)) {
            return null;
        }
        int identifier = resources.getIdentifier(o10, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", x(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        JSONArray m = m(str2.concat("_loc_args"));
        if (m == null) {
            strArr = null;
        } else {
            int length = m.length();
            strArr = new String[length];
            for (int i10 = 0; i10 < length; i10++) {
                strArr[i10] = m.optString(i10);
            }
        }
        if (strArr == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, strArr);
        } catch (MissingFormatArgumentException e10) {
            Log.w("NotificationParams", "Missing format argument for " + x(str2) + ": " + Arrays.toString(strArr) + " Default value will be used.", e10);
            return null;
        }
    }

    public String o(String str) {
        Bundle bundle = (Bundle) this.f29522b;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String replace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(replace)) {
                str = replace;
            }
        }
        return bundle.getString(str);
    }

    public MemoryCache$Key r(j5.j jVar, Object obj, n nVar, C1127c c1127c) {
        String str;
        Map linkedHashMap;
        jVar.getClass();
        List list = jVar.f49882f;
        List list2 = ((a5.g) this.f29522b).f19834i.f19813c;
        int size = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                int i11 = i10 + 1;
                Pair pair = (Pair) list2.get(i10);
                a aVar = (a) pair.f50799a;
                if (((Class) pair.f50800b).isAssignableFrom(obj.getClass())) {
                    switch (aVar.f44579a) {
                        case 0:
                            File file = (File) obj;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append((Object) file.getPath());
                            sb2.append(':');
                            sb2.append(file.lastModified());
                            str = sb2.toString();
                            break;
                        default:
                            Uri uri = (Uri) obj;
                            if (!Intrinsics.areEqual(uri.getScheme(), "android.resource")) {
                                str = uri.toString();
                                break;
                            } else {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(uri);
                                sb3.append('-');
                                Configuration configuration = nVar.f49902a.getResources().getConfiguration();
                                Bitmap.Config[] configArr = f.f52153a;
                                sb3.append(configuration.uiMode & 48);
                                str = sb3.toString();
                                break;
                            }
                    }
                    if (str == null) {
                    }
                }
                i10 = i11;
            } else {
                str = null;
            }
        }
        if (str == null) {
            return null;
        }
        Map map = jVar.f49894t.f49915a;
        boolean isEmpty = map.isEmpty();
        t tVar = t.f50853a;
        if (isEmpty) {
            linkedHashMap = tVar;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getValue().getClass();
                throw new ClassCastException();
            }
        }
        if (list.isEmpty() && linkedHashMap.isEmpty()) {
            return new MemoryCache$Key(str, tVar);
        }
        LinkedHashMap A9 = y.A(linkedHashMap);
        if (!list.isEmpty()) {
            if (list.size() > 0) {
                if (list.get(0) != null) {
                    throw new ClassCastException();
                }
                Intrinsics.j(0, "coil#transformation_");
                throw null;
            }
            A9.put("coil#transformation_size", nVar.f49904c.toString());
        }
        return new MemoryCache$Key(str, A9);
    }

    public void t(long j10) {
        HashMap hashMap = new HashMap();
        hashMap.put("event", "bufferingUpdate");
        hashMap.put("values", Collections.singletonList(Arrays.asList(0, Long.valueOf(j10))));
        ((p) this.f29522b).success(hashMap);
    }

    public Bundle u() {
        Bundle bundle = (Bundle) this.f29522b;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals(RemoteMessageConst.FROM)) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    public void v(C3739r c3739r) {
        this.f29522b = c3739r;
    }

    public void w(Long l10) {
        this.f29522b = l10;
    }

    public void y(int i10, boolean z5) {
        ((AbstractC2680t) this.f29522b).N0(i10, z5);
    }

    public void z(int i10, List list, boolean z5) {
        AbstractC2680t abstractC2680t = (AbstractC2680t) this.f29522b;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                abstractC2680t.N0(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        abstractC2680t.b1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Boolean) list.get(i13)).getClass();
            Logger logger = AbstractC2680t.f33522d;
            i12++;
        }
        abstractC2680t.d1(i12);
        while (i11 < list.size()) {
            abstractC2680t.M0(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public /* synthetic */ C2111q(int i10, Object obj) {
        this.f29521a = i10;
        this.f29522b = obj;
    }

    @Override // com.shakebugs.shake.internal.z6
    public void a(String str) {
        ba baVar;
        g7 g7Var;
        y6 y6Var;
        ShakeReport a2;
        l6 l6Var;
        InterfaceC2803w1 interfaceC2803w1;
        InterfaceC2803w1 interfaceC2803w12;
        y6 y6Var2;
        a7 a7Var;
        Ac.d dVar = (Ac.d) this.f29522b;
        baVar = ((C2738f1) dVar.f731d).f40489d;
        baVar.d();
        g7Var = ((C2738f1) dVar.f731d).f40490e;
        y6Var = ((C2738f1) dVar.f731d).f40487b;
        String a10 = g7Var.a((Activity) y6Var.a().get());
        a2 = ((C2738f1) dVar.f731d).a(ReportType.NON_FATAL, (Throwable) dVar.f729b, (String) dVar.f730c);
        a2.setLocalScreenshot(a10);
        a2.setLocalVideo(str);
        l6Var = ((C2738f1) dVar.f731d).f40492g;
        l6Var.a(a2);
        interfaceC2803w1 = ((C2738f1) dVar.f731d).f40488c;
        if (interfaceC2803w1.i()) {
            return;
        }
        interfaceC2803w12 = ((C2738f1) dVar.f731d).f40488c;
        if (interfaceC2803w12.b()) {
            y6Var2 = ((C2738f1) dVar.f731d).f40487b;
            if (((Activity) y6Var2.a().get()) != null) {
                a7Var = ((C2738f1) dVar.f731d).f40497l;
                a7Var.c();
            }
        }
    }

    public C2111q(Node n) {
        this.f29521a = 11;
        Intrinsics.d(n, "n");
        this.f29522b = n;
    }

    public C2111q() {
        Object c2960k;
        this.f29521a = 20;
        if (Build.VERSION.SDK_INT >= 28) {
            c2960k = new z();
        } else {
            c2960k = new C2960k(23);
        }
        this.f29522b = c2960k;
    }

    public C2111q(a5.g gVar, C2637g c2637g) {
        this.f29521a = 22;
        this.f29522b = gVar;
    }

    public C2111q(Bundle bundle) {
        this.f29521a = 1;
        this.f29522b = new Bundle(bundle);
    }

    @Override // com.shakebugs.shake.internal.r7
    public void a(x7 x7Var, Sensor sensor, int i10) {
        SensorManager sensorManager;
        sensorManager = ((s7) this.f29522b).f41094a;
        sensorManager.registerListener(x7Var, sensor, i10);
    }

    @Override // com.shakebugs.shake.internal.r7
    public void a(x7 x7Var, Sensor sensor) {
        SensorManager sensorManager;
        sensorManager = ((s7) this.f29522b).f41094a;
        sensorManager.unregisterListener(x7Var, sensor);
    }

    public C2111q(AbstractC2680t abstractC2680t) {
        this.f29521a = 2;
        V.a(abstractC2680t, "output");
        this.f29522b = abstractC2680t;
        abstractC2680t.f33524c = this;
    }

    @Override // h5.InterfaceC3552g
    public void a(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map) {
        ((C3.h) this.f29522b).f(memoryCache$Key, bitmap, map, com.bumptech.glide.c.u(bitmap));
    }

    public C2111q(Field field) {
        this.f29521a = 24;
        this.f29522b = field;
        field.setAccessible(true);
    }
}
