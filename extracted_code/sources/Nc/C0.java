package nc;

import android.net.Uri;
import ch.C1604a;
import com.google.android.gms.internal.measurement.InterfaceC2168f3;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class C0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52252a = 2;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f52253b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f52254c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f52255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f52256e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f52257f;

    public C0(C1604a c1604a, boolean z5, Uri uri, String str, String str2) {
        this.f52255d = z5;
        this.f52256e = uri;
        this.f52253b = str;
        this.f52254c = str2;
        this.f52257f = c1604a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b9 A[Catch: RuntimeException -> 0x0095, TRY_ENTER, TryCatch #0 {RuntimeException -> 0x0095, blocks: (B:15:0x00b9, B:17:0x00c4, B:20:0x00d1, B:22:0x00d7, B:23:0x00f1, B:24:0x00fa, B:26:0x0100, B:29:0x0119, B:30:0x0128, B:33:0x0120, B:34:0x0138, B:36:0x013e, B:38:0x0144, B:40:0x014a, B:42:0x0150, B:44:0x0158, B:46:0x0160, B:48:0x0166, B:51:0x0175, B:57:0x0044, B:59:0x004a, B:61:0x0054, B:63:0x005a, B:65:0x0060, B:67:0x0066, B:69:0x006e, B:71:0x0076, B:73:0x007e, B:75:0x0086, B:76:0x009c, B:78:0x00aa), top: B:56:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0100 A[Catch: RuntimeException -> 0x0095, TryCatch #0 {RuntimeException -> 0x0095, blocks: (B:15:0x00b9, B:17:0x00c4, B:20:0x00d1, B:22:0x00d7, B:23:0x00f1, B:24:0x00fa, B:26:0x0100, B:29:0x0119, B:30:0x0128, B:33:0x0120, B:34:0x0138, B:36:0x013e, B:38:0x0144, B:40:0x014a, B:42:0x0150, B:44:0x0158, B:46:0x0160, B:48:0x0166, B:51:0x0175, B:57:0x0044, B:59:0x004a, B:61:0x0054, B:63:0x005a, B:65:0x0060, B:67:0x0066, B:69:0x006e, B:71:0x0076, B:73:0x007e, B:75:0x0086, B:76:0x009c, B:78:0x00aa), top: B:56:0x0044 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C0.run():void");
    }

    public C0(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC2168f3 interfaceC2168f3, String str, String str2, boolean z5) {
        this.f52256e = interfaceC2168f3;
        this.f52253b = str;
        this.f52254c = str2;
        this.f52255d = z5;
        this.f52257f = appMeasurementDynamiteService;
    }

    public C0(O0 o02, AtomicReference atomicReference, String str, String str2, boolean z5) {
        this.f52256e = atomicReference;
        this.f52253b = str;
        this.f52254c = str2;
        this.f52255d = z5;
        Objects.requireNonNull(o02);
        this.f52257f = o02;
    }
}
