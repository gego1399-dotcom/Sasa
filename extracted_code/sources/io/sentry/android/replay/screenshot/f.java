package io.sentry.android.replay.screenshot;

import B.a1;
import Em.X;
import Rh.C;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import io.sentry.SentryLevel;
import io.sentry.android.core.w0;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ug.U;
import ug.d0;
import ug.h0;

/* loaded from: classes4.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48892a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f48893b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f48894c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f48895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f48896e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f48897f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f48898g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f48899h;

    public /* synthetic */ f(i iVar, a1[] a1VarArr, int i10, int i11, View view, io.sentry.android.replay.viewhierarchy.g gVar, boolean z5) {
        this.f48896e = iVar;
        this.f48897f = a1VarArr;
        this.f48893b = i10;
        this.f48895d = i11;
        this.f48898g = view;
        this.f48899h = gVar;
        this.f48894c = z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11;
        ScreenshotRecorderConfig screenshotRecorderConfig;
        int i12 = this.f48892a;
        int i13 = 0;
        boolean z5 = this.f48894c;
        Object obj = this.f48899h;
        Object obj2 = this.f48898g;
        Object obj3 = this.f48897f;
        Object obj4 = this.f48896e;
        switch (i12) {
            case 0:
                i iVar = (i) obj4;
                a1[] a1VarArr = (a1[]) obj3;
                int i14 = this.f48893b;
                int i15 = this.f48895d;
                View view = (View) obj2;
                io.sentry.android.replay.viewhierarchy.g gVar = (io.sentry.android.replay.viewhierarchy.g) obj;
                try {
                    AtomicBoolean atomicBoolean = iVar.n;
                    ScreenshotRecorderConfig screenshotRecorderConfig2 = iVar.f48905c;
                    if (!atomicBoolean.get() && !iVar.f48910h.isRecycled()) {
                        int length = a1VarArr.length;
                        while (i13 < length) {
                            a1 a1Var = a1VarArr[i13];
                            if (a1Var != null) {
                                Bitmap bitmap = (Bitmap) a1Var.f1120d;
                                if (!bitmap.isRecycled()) {
                                    i10 = i15;
                                    i11 = length;
                                    screenshotRecorderConfig = screenshotRecorderConfig2;
                                    com.bumptech.glide.d.l((Canvas) iVar.f48917q.getValue(), (Paint) iVar.f48916p.getValue(), iVar.f48918r, iVar.f48919s, (Bitmap) a1Var.f1120d, a1Var.f1118b, a1Var.f1119c, i14, i10, screenshotRecorderConfig2.getScaleFactorX(), screenshotRecorderConfig2.getScaleFactorY());
                                    bitmap.recycle();
                                    i13++;
                                    screenshotRecorderConfig2 = screenshotRecorderConfig;
                                    i15 = i10;
                                    length = i11;
                                }
                            }
                            i10 = i15;
                            i11 = length;
                            screenshotRecorderConfig = screenshotRecorderConfig2;
                            i13++;
                            screenshotRecorderConfig2 = screenshotRecorderConfig;
                            i15 = i10;
                            length = i11;
                        }
                        iVar.d(view, gVar, z5);
                        iVar.h();
                        return;
                    }
                    iVar.f48904b.getLogger().n(SentryLevel.DEBUG, "PixelCopyStrategy is closed, skipping compositing", new Object[0]);
                    int length2 = a1VarArr.length;
                    while (i13 < length2) {
                        a1 a1Var2 = a1VarArr[i13];
                        if (a1Var2 != null) {
                            Bitmap bitmap2 = (Bitmap) a1Var2.f1120d;
                            if (!bitmap2.isRecycled()) {
                                bitmap2.recycle();
                            }
                        }
                        i13++;
                    }
                    iVar.h();
                    return;
                } catch (Throwable th2) {
                    iVar.h();
                    throw th2;
                }
            default:
                h0 h0Var = (h0) obj4;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj3;
                byte[] bArr = (byte[]) obj;
                U u = h0Var.f55670e;
                String address = bluetoothDevice.getAddress();
                Intrinsics.c(address, "getAddress(...)");
                String uuid = ((BluetoothGattCharacteristic) obj2).getUuid().toString();
                Intrinsics.c(uuid, "toString(...)");
                long j10 = this.f48893b;
                d0 d0Var = new d0(z5, h0Var, bluetoothDevice, this.f48895d);
                u.getClass();
                String str = u.f55600b;
                String p10 = C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralCallback.onWriteRequest", str.length() > 0 ? ".".concat(str) : "");
                Sh.f fVar = u.f55599a;
                Lazy lazy = U.f55598c;
                new X(fVar, p10, A2.k.u(), null, 3).p(CollectionsKt.listOf(address, uuid, Long.valueOf(j10), bArr), new w0(13, d0Var, p10));
                return;
        }
    }

    public /* synthetic */ f(h0 h0Var, BluetoothDevice bluetoothDevice, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10, byte[] bArr, boolean z5, int i11) {
        this.f48896e = h0Var;
        this.f48897f = bluetoothDevice;
        this.f48898g = bluetoothGattCharacteristic;
        this.f48893b = i10;
        this.f48899h = bArr;
        this.f48894c = z5;
        this.f48895d = i11;
    }
}
