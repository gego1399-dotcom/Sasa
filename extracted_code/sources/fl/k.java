package fl;

import com.huawei.hms.android.HwBuildEx;
import dl.InterfaceC3054m;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final q f44819a = new q(-1, null, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final int f44820b = il.h.j(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* renamed from: c, reason: collision with root package name */
    public static final int f44821c = il.h.j(HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* renamed from: d, reason: collision with root package name */
    public static final Od.w f44822d = new Od.w("BUFFERED", 3);

    /* renamed from: e, reason: collision with root package name */
    public static final Od.w f44823e = new Od.w("SHOULD_BUFFER", 3);

    /* renamed from: f, reason: collision with root package name */
    public static final Od.w f44824f = new Od.w("S_RESUMING_BY_RCV", 3);

    /* renamed from: g, reason: collision with root package name */
    public static final Od.w f44825g = new Od.w("RESUMING_BY_EB", 3);

    /* renamed from: h, reason: collision with root package name */
    public static final Od.w f44826h = new Od.w("POISONED", 3);

    /* renamed from: i, reason: collision with root package name */
    public static final Od.w f44827i = new Od.w("DONE_RCV", 3);

    /* renamed from: j, reason: collision with root package name */
    public static final Od.w f44828j = new Od.w("INTERRUPTED_SEND", 3);

    /* renamed from: k, reason: collision with root package name */
    public static final Od.w f44829k = new Od.w("INTERRUPTED_RCV", 3);

    /* renamed from: l, reason: collision with root package name */
    public static final Od.w f44830l = new Od.w("CHANNEL_CLOSED", 3);
    public static final Od.w m = new Od.w("SUSPEND", 3);
    public static final Od.w n = new Od.w("SUSPEND_NO_WAITER", 3);

    /* renamed from: o, reason: collision with root package name */
    public static final Od.w f44831o = new Od.w("FAILED", 3);

    /* renamed from: p, reason: collision with root package name */
    public static final Od.w f44832p = new Od.w("NO_RECEIVE_RESULT", 3);

    /* renamed from: q, reason: collision with root package name */
    public static final Od.w f44833q = new Od.w("CLOSE_HANDLER_CLOSED", 3);

    /* renamed from: r, reason: collision with root package name */
    public static final Od.w f44834r = new Od.w("CLOSE_HANDLER_INVOKED", 3);

    /* renamed from: s, reason: collision with root package name */
    public static final Od.w f44835s = new Od.w("NO_CLOSE_CAUSE", 3);

    public static final boolean a(InterfaceC3054m interfaceC3054m, Object obj, Kj.n nVar) {
        Od.w o3 = interfaceC3054m.o(obj, nVar);
        if (o3 == null) {
            return false;
        }
        interfaceC3054m.x(o3);
        return true;
    }
}
