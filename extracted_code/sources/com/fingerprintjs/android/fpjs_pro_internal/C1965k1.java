package com.fingerprintjs.android.fpjs_pro_internal;

import android.hardware.input.InputManager;
import android.os.SystemClock;
import android.view.InputDevice;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lcom/fingerprintjs/android/fpjs_pro_internal/c;", "b", "()Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.k1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1965k1 extends Lambda implements Function0<List<? extends C1923c>> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28250d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28251e = 1;

    /* renamed from: f, reason: collision with root package name */
    public static int f28252f;

    /* renamed from: g, reason: collision with root package name */
    public static int f28253g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1970l1 f28254c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1965k1(C1970l1 c1970l1) {
        super(0);
        this.f28254c = c1970l1;
    }

    public static int D8871() {
        int i10 = f28252f;
        int i11 = i10 % 9384174;
        f28252f = i10 + 1;
        if (i11 != 0) {
            return f28253g;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f28253g = uptimeMillis;
        return uptimeMillis;
    }

    public final List<C1923c> b() {
        C1970l1 c1970l1 = this.f28254c;
        InputManager a2 = C1970l1.a(c1970l1);
        Intrinsics.checkNotNull(a2);
        int[] inputDeviceIds = a2.getInputDeviceIds();
        Intrinsics.checkNotNull(inputDeviceIds);
        ArrayList arrayList = new ArrayList(inputDeviceIds.length);
        for (int i10 : inputDeviceIds) {
            InputDevice inputDevice = C1970l1.a(c1970l1).getInputDevice(i10);
            Intrinsics.checkNotNull(inputDevice);
            String valueOf = String.valueOf(inputDevice.getVendorId());
            String name = inputDevice.getName();
            Intrinsics.checkNotNull(name);
            arrayList.add(new C1923c(name, valueOf));
        }
        f28251e = (f28250d + 33) % 128;
        return arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ List<? extends C1923c> invoke() {
        int i10 = f28251e;
        f28250d = ((i10 ^ 117) + ((i10 & 117) << 1)) % 128;
        List<C1923c> b7 = b();
        int i11 = f28251e;
        int i12 = (i11 ^ 73) + ((i11 & 73) << 1);
        f28250d = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 44 / 0;
        }
        return b7;
    }
}
