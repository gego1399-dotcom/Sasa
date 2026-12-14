package com.fingerprintjs.android.fpjs_pro_internal;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lcom/fingerprintjs/android/fpjs_pro_internal/x2;", "b", "()Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class C2 extends Lambda implements Function0<List<? extends C2020x2>> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27030d;

    /* renamed from: e, reason: collision with root package name */
    public static int f27031e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D2 f27032c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2(D2 d22) {
        super(0);
        this.f27032c = d22;
    }

    public static int vD14832N6715() {
        int i10 = f27030d;
        int i11 = i10 % 6758084;
        f27030d = i10 + 1;
        if (i11 != 0) {
            return f27031e;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f27031e = elapsedRealtime;
        return elapsedRealtime;
    }

    public final List<C2020x2> b() {
        int collectionSizeOrDefault;
        int i10 = D2.f27047c;
        int i11 = (i10 ^ 19) + ((i10 & 19) << 1);
        int i12 = i11 % 128;
        D2.f27046b = i12;
        int i13 = i11 % 2;
        D2 d22 = this.f27032c;
        if (i13 != 0) {
            SensorManager sensorManager = d22.f27048a;
            throw null;
        }
        SensorManager sensorManager2 = d22.f27048a;
        int i14 = i12 + 15;
        D2.f27047c = i14 % 128;
        if (i14 % 2 == 0) {
            throw null;
        }
        Intrinsics.checkNotNull(sensorManager2);
        List<Sensor> sensorList = sensorManager2.getSensorList(-1);
        Intrinsics.checkNotNull(sensorList);
        List<Sensor> list = sensorList;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (Sensor sensor : list) {
            Intrinsics.checkNotNull(sensor);
            String name = sensor.getName();
            Intrinsics.checkNotNull(name);
            String vendor = sensor.getVendor();
            Intrinsics.checkNotNull(vendor);
            arrayList.add(new C2020x2(name, vendor));
        }
        return arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ List<? extends C2020x2> invoke() {
        Ve.a.c();
        System.identityHashCode(this);
        return b();
    }
}
