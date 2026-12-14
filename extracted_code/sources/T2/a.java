package T2;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import i3.C3674j;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements MediaCodec.OnFrameRenderedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15502a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3674j f15503b;

    public /* synthetic */ a(l lVar, C3674j c3674j, int i10) {
        this.f15502a = i10;
        this.f15503b = c3674j;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
        switch (this.f15502a) {
            case 0:
                C3674j c3674j = this.f15503b;
                Handler handler = c3674j.f46723a;
                if (Build.VERSION.SDK_INT >= 30) {
                    c3674j.a(j10);
                    break;
                } else {
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j10 >> 32), (int) j10));
                    break;
                }
            default:
                C3674j c3674j2 = this.f15503b;
                Handler handler2 = c3674j2.f46723a;
                if (Build.VERSION.SDK_INT >= 30) {
                    c3674j2.a(j10);
                    break;
                } else {
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j10 >> 32), (int) j10));
                    break;
                }
        }
    }
}
