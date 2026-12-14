package com.fingerprintjs.android.fpjs_pro_internal;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fingerprintjs.android.fpjs_pro.InvalidProxyIntegrationHeaders;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class H2 implements InterfaceC1934e0 {

    /* renamed from: c, reason: collision with root package name */
    public static int f27172c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27173d = 1;

    /* renamed from: a, reason: collision with root package name */
    public final SensorManager f27174a;

    /* renamed from: b, reason: collision with root package name */
    public final C1932d3 f27175b;

    public H2(SensorManager sensorManager, C1932d3 c1932d3) {
        this.f27174a = sensorManager;
        this.f27175b = c1932d3;
    }

    public static Object a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        Object m66constructorimpl;
        Sensor defaultSensor;
        Sensor defaultSensor2;
        Object settopp6481;
        Object settopp64812;
        int i16;
        Object settopp64813;
        int i17 = ~i13;
        int i18 = ~i12;
        int i19 = ~(i17 | i18);
        int i20 = ~(i15 | i12);
        int i21 = i19 | i20;
        int i22 = i19 | (~(i13 | i12)) | i20;
        int i23 = (~(i12 | i13 | i15)) | (~(i18 | (~i15)));
        int i24 = ((-1404829696) * i14) + ((-798228480) * i11) + ((-1652293632) * i10) + ((-2059320060) * i23) + (i22 * (-2059320060)) + ((-176327176) * i21) + (407026429 * i15) + ((583353605 * i13) - 1319501824);
        int j10 = Re.j.j(i14, 1476006321, ((-2005657349) * i11) + i13 + i15 + i10);
        if (Re.j.k(j10, 798621696, (i14 * 72538105) + (i11 * (-1264871149)) + (i10 * 961754313) + (i23 * 36) + (i22 * 36) + (i21 * (-72)) + (i15 * 961754277) + (i13 * 961754349) + 784684277, -1437204480, ((-1043726336) * j10) + i24) == 1) {
            H2 h22 = (H2) objArr[0];
            Sensor sensor = (Sensor) objArr[1];
            int intValue = ((Number) objArr[2]).intValue();
            long longValue = ((Number) objArr[3]).longValue();
            int intValue2 = ((Number) objArr[4]).intValue();
            int i25 = (f27172c + 9) % 128;
            f27173d = i25;
            if (sensor == null) {
                f27172c = ((i25 & 65) + (i25 | 65)) % 128;
                List emptyList = CollectionsKt.emptyList();
                int i26 = f27173d;
                f27172c = ((i26 ^ 81) + ((i26 & 81) << 1)) % 128;
                return emptyList;
            }
            SensorManager sensorManager = h22.f27174a;
            if (sensorManager == null) {
                f27172c = (((i25 | 115) << 1) - (i25 ^ 115)) % 128;
                return CollectionsKt.emptyList();
            }
            CountDownLatch countDownLatch = new CountDownLatch(intValue);
            LinkedList linkedList = new LinkedList();
            G2 g22 = new G2();
            g22.f27161a = countDownLatch;
            g22.f27162b = linkedList;
            sensorManager.registerListener(g22, sensor, intValue2);
            try {
                countDownLatch.await(longValue, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
            }
            sensorManager.unregisterListener(g22);
            return linkedList;
        }
        H2 h23 = (H2) objArr[0];
        try {
            Result.Companion companion = Result.INSTANCE;
            SensorManager sensorManager2 = h23.f27174a;
            Intrinsics.checkNotNull(sensorManager2);
            defaultSensor = sensorManager2.getDefaultSensor(1);
            defaultSensor2 = h23.f27174a.getDefaultSensor(4);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            try {
                Object e10 = am.e(1763141142);
                if (e10 == null) {
                    e10 = am.c((char) (Process.myTid() >> 22), 51 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (KeyEvent.getMaxKeyCode() >> 16) + 748, 1625599920, "D8871", new Class[0]);
                }
                AbstractExecutorService abstractExecutorService = (AbstractExecutorService) ((Method) e10).invoke(null, null);
                F2 f22 = new F2();
                f22.f27147a = h23;
                f22.f27148b = defaultSensor;
                Future submit = abstractExecutorService.submit(f22);
                Intrinsics.checkNotNull(submit);
                settopp6481 = new component8(submit);
                f27172c = (f27173d + 29) % 128;
            } catch (Throwable th3) {
                settopp6481 = new setTopP6481(th3);
            }
            Object obj = settopp6481;
            try {
                try {
                    Object e11 = am.e(1763141142);
                    if (e11 == null) {
                        e11 = am.c((char) TextUtils.getOffsetAfter("", 0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 52, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 749, 1625599920, "D8871", new Class[0]);
                    }
                    AbstractExecutorService abstractExecutorService2 = (AbstractExecutorService) ((Method) e11).invoke(null, null);
                    E2 e22 = new E2();
                    e22.f27109a = h23;
                    e22.f27110b = defaultSensor2;
                    Future submit2 = abstractExecutorService2.submit(e22);
                    Intrinsics.checkNotNull(submit2);
                    settopp64812 = new component8(submit2);
                } catch (Throwable th4) {
                    Throwable cause = th4.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th4;
                }
            } catch (Throwable th5) {
                settopp64812 = new setTopP6481(th5);
            }
            if (obj instanceof component8) {
                try {
                    settopp64813 = new component8(((Future) ((component8) obj).component9).get());
                    int i27 = f27173d;
                    f27172c = ((i27 ^ 45) + ((i27 & 45) << 1)) % 128;
                } catch (Throwable th6) {
                    settopp64813 = new setTopP6481(th6);
                }
                obj = settopp64813;
                i16 = f27172c + 9;
            } else {
                if (!(obj instanceof setTopP6481)) {
                    throw new NoWhenBranchMatchedException();
                }
                i16 = f27172c + LocationRequest.PRIORITY_NO_POWER;
            }
            f27173d = i16 % 128;
            if (settopp64812 instanceof component8) {
                try {
                    settopp64812 = new component8(((Future) ((component8) settopp64812).component9).get());
                } catch (Throwable th7) {
                    settopp64812 = new setTopP6481(th7);
                }
                f27172c = (f27173d + 73) % 128;
            } else if (!(settopp64812 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
            Pair pair = new Pair(obj, settopp64812);
            m66constructorimpl = Result.m66constructorimpl(new C2012v2((List) component13.vD14832N6715((N14263A23323) pair.getFirst(), CollectionsKt.emptyList()), (List) component13.vD14832N6715((N14263A23323) pair.getSecond(), CollectionsKt.emptyList())));
            int i28 = f27173d;
            f27172c = (((i28 | 41) << 1) - (i28 ^ 41)) % 128;
            return (C2012v2) component13.vD14832N6715(bk.component5(m66constructorimpl), new C2012v2(CollectionsKt.emptyList(), CollectionsKt.emptyList()));
        } catch (Throwable th8) {
            Throwable cause2 = th8.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th8;
        }
    }

    public static final /* synthetic */ C1932d3 b(H2 h22) {
        int i10 = f27173d + 85;
        f27172c = i10 % 128;
        int i11 = i10 % 2;
        C1932d3 c1932d3 = h22.f27175b;
        if (i11 == 0) {
            return c1932d3;
        }
        throw null;
    }

    public static final /* synthetic */ List c(H2 h22, Sensor sensor, int i10, long j10, int i11) {
        f27172c = (f27173d + 11) % 128;
        List list = (List) a(new Object[]{h22, sensor, Integer.valueOf(i10), Long.valueOf(j10), Integer.valueOf(i11)}, InvalidProxyIntegrationHeaders.D8871(), InvalidProxyIntegrationHeaders.D8871(), InvalidProxyIntegrationHeaders.D8871(), -941913255, InvalidProxyIntegrationHeaders.D8871(), 941913256);
        int i12 = f27173d;
        f27172c = ((i12 ^ 63) + ((i12 & 63) << 1)) % 128;
        return list;
    }
}
