package T2;

import android.os.HandlerThread;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements gd.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15504a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15505b;

    public /* synthetic */ b(int i10, int i11) {
        this.f15504a = i11;
        this.f15505b = i10;
    }

    @Override // gd.s
    public final Object get() {
        switch (this.f15504a) {
            case 0:
                return new HandlerThread(c.t(this.f15505b, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(c.t(this.f15505b, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
