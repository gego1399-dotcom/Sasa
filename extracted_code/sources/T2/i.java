package T2;

import android.media.MediaCodecInfo;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements w {

    /* renamed from: a, reason: collision with root package name */
    public static final i f15542a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final i f15543b = new i();

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint c(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public List a(String str, boolean z5, boolean z6) {
        return x.e(str, z5, z6);
    }

    @Override // T2.w
    public int b(Object obj) {
        String str = ((o) obj).f15548a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }
}
