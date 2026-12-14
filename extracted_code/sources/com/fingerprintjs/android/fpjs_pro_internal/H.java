package com.fingerprintjs.android.fpjs_pro_internal;

import android.hardware.Camera;
import android.os.Process;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Lcom/fingerprintjs/android/fpjs_pro_internal/q3;", "d", "()Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class H extends Lambda implements Function0<List<? extends q3>> {

    /* renamed from: c, reason: collision with root package name */
    public static int f27165c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27166d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static int f27167e;

    /* renamed from: f, reason: collision with root package name */
    public static int f27168f;

    public static int b() {
        int i10 = f27167e;
        int i11 = i10 % 6687349;
        f27167e = i10 + 1;
        if (i11 != 0) {
            return f27168f;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f27168f = elapsedCpuTime;
        return elapsedCpuTime;
    }

    public final List<q3> d() {
        int i10 = f27166d;
        f27165c = ((i10 ^ 75) + ((i10 & 75) << 1)) % 128;
        int i11 = I.f27186c;
        I.f27187d = ((i11 ^ 53) + ((i11 & 53) << 1)) % 128;
        int numberOfCameras = Camera.getNumberOfCameras();
        LinkedList linkedList = new LinkedList();
        I.f27187d = (I.f27186c + 55) % 128;
        int i12 = 0;
        while (i12 < numberOfCameras) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            Camera.getCameraInfo(i12, cameraInfo);
            linkedList.add(new q3(String.valueOf(i12), (String) I.a(new Object[]{Integer.valueOf(cameraInfo.facing)}, -539443855, C1932d3.a(), 539443856, C1932d3.a(), C1932d3.a(), C1932d3.a()), String.valueOf(cameraInfo.orientation)));
            i12++;
            I.f27186c = (I.f27187d + 45) % 128;
        }
        C1932d3.a();
        C1932d3.a();
        int i13 = f27166d + 15;
        f27165c = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 79 / 0;
        }
        return linkedList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ List<? extends q3> invoke() {
        int i10 = f27166d + 15;
        f27165c = i10 % 128;
        if (i10 % 2 != 0) {
            d();
            throw null;
        }
        List<q3> d7 = d();
        f27166d = (f27165c + 121) % 128;
        return d7;
    }
}
