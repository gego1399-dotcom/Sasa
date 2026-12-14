package q9;

import C2.AbstractC0226t;
import android.app.job.JobParameters;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattServer;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.LongSparseArray;
import android.view.ViewGroup;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper;
import com.braze.ui.inappmessage.DefaultInAppMessageViewWrapper$open$2;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import f4.C3271a;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kg.C4043c;
import kg.C4044d;
import kg.EnumC4045e;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import o2.C4479d;
import og.InterfaceC4519a;
import qg.C4663a;
import rg.C4720a;
import rg.C4721b;
import ug.h0;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54336a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f54337b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f54338c;

    public /* synthetic */ j(int i10, Object obj, Object obj2) {
        this.f54336a = i10;
        this.f54337b = obj;
        this.f54338c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f54336a;
        Object obj = this.f54338c;
        Object obj2 = this.f54337b;
        switch (i10) {
            case 0:
                ((n) obj2).f54346c.invoke((String) obj);
                return;
            case 1:
                int i11 = JobInfoSchedulerService.f28569a;
                ((JobInfoSchedulerService) obj2).jobFinished((JobParameters) obj, false);
                return;
            case 2:
                C3271a c3271a = (C3271a) obj2;
                C4663a c4663a = (C4663a) c3271a.f44542c;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    try {
                        kotlin.jvm.internal.k g8 = c3271a.g();
                        C4044d c4044d = (C4044d) c3271a.f44541b;
                        Pair C9 = g8.C(c4044d, c3271a);
                        InterfaceC4519a interfaceC4519a = (InterfaceC4519a) C9.f50799a;
                        C4043c c4043c = new C4043c(c4044d, (MediaFormat) C9.f50800b);
                        c3271a.f44543d = c4043c;
                        Intrinsics.checkNotNull(c4043c);
                        c4043c.f50678a.startRecording();
                        c3271a.f44544e = interfaceC4519a;
                        Intrinsics.checkNotNull(interfaceC4519a);
                        interfaceC4519a.c();
                        c3271a.e();
                        countDownLatch.countDown();
                        while (c3271a.b()) {
                            if (((InterfaceC4519a) c3271a.f44544e) != null && ((AtomicBoolean) c3271a.f44546g).get()) {
                                c4663a.f54393a.a(EnumC4045e.f50700b);
                                ((Semaphore) c3271a.f44547h).acquire();
                            } else {
                                C4043c c4043c2 = (C4043c) c3271a.f44543d;
                                Intrinsics.checkNotNull(c4043c2);
                                byte[] a2 = c4043c2.a();
                                if (a2.length != 0) {
                                    InterfaceC4519a interfaceC4519a2 = (InterfaceC4519a) c3271a.f44544e;
                                    Intrinsics.checkNotNull(interfaceC4519a2);
                                    interfaceC4519a2.b(a2);
                                }
                            }
                        }
                    } catch (Exception e10) {
                        c4663a.h(e10);
                    }
                    countDownLatch.countDown();
                    c3271a.h();
                    return;
                } catch (Throwable th2) {
                    countDownLatch.countDown();
                    c3271a.h();
                    throw th2;
                }
            case 3:
                byte[] bArr = (byte[]) obj;
                Sh.h hVar = ((C4720a) obj2).f54612a;
                if (hVar != null) {
                    hVar.success(bArr);
                    return;
                }
                return;
            case 4:
                EnumC4045e enumC4045e = (EnumC4045e) obj;
                Sh.h hVar2 = ((C4721b) obj2).f54614a;
                if (hVar2 != null) {
                    hVar2.success(Integer.valueOf(enumC4045e.f50704a));
                    return;
                }
                return;
            case 5:
                Exception exc = (Exception) obj;
                Sh.h hVar3 = ((C4721b) obj2).f54614a;
                if (hVar3 != null) {
                    hVar3.error("-1", exc.getMessage(), exc);
                    return;
                }
                return;
            case 6:
                DefaultInAppMessageViewWrapper$open$2.onLayoutChange$lambda$1((DefaultInAppMessageViewWrapper) obj2, (ViewGroup) obj);
                return;
            case 7:
                ((io.flutter.plugin.common.a) obj2).success(((ByteArrayOutputStream) obj).toByteArray());
                return;
            case 8:
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                BluetoothGattServer bluetoothGattServer = ((h0) obj2).f55673h;
                if (bluetoothGattServer != null) {
                    bluetoothGattServer.connect(bluetoothDevice, true);
                    return;
                }
                return;
            case 9:
                Bundle extras = (Bundle) obj;
                ((C4479d) obj2).getClass();
                Intrinsics.d(extras, "extras");
                return;
            default:
                AbstractC0226t.c((v0.c) obj2, (LongSparseArray) obj);
                return;
        }
    }
}
