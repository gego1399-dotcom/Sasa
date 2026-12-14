package K2;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.util.SparseArray;
import hd.l0;
import hd.q0;
import z2.C5379e;

/* renamed from: K2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0537b {

    /* renamed from: c, reason: collision with root package name */
    public static final C0537b f8968c = new C0537b(hd.J.H(C0536a.f8964d));

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f8969d;

    /* renamed from: e, reason: collision with root package name */
    public static final q0 f8970e;

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f8971a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public final int f8972b;

    static {
        Object[] objArr = {2, 5, 6};
        P4.y.o(3, objArr);
        f8969d = hd.J.y(3, objArr);
        Ll.g gVar = new Ll.g(4, 2);
        gVar.g(5, 6);
        gVar.g(17, 6);
        gVar.g(7, 6);
        gVar.g(30, 10);
        gVar.g(18, 6);
        gVar.g(6, 8);
        gVar.g(8, 8);
        gVar.g(14, 8);
        f8970e = gVar.d(true);
    }

    public C0537b(l0 l0Var) {
        for (int i10 = 0; i10 < l0Var.f46304d; i10++) {
            C0536a c0536a = (C0536a) l0Var.get(i10);
            this.f8971a.put(c0536a.f8965a, c0536a);
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f8971a.size(); i12++) {
            i11 = Math.max(i11, ((C0536a) this.f8971a.valueAt(i12)).f8966b);
        }
        this.f8972b = i11;
    }

    public static l0 a(int i10, int[] iArr) {
        hd.E z5 = hd.J.z();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i11 : iArr) {
            z5.b(new C0536a(i11, i10));
        }
        return z5.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f6, code lost:
    
        if (r0.equals("Xiaomi") == false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static K2.C0537b b(android.content.Context r10, android.content.Intent r11, z2.C5379e r12, android.media.AudioDeviceInfo r13) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.C0537b.b(android.content.Context, android.content.Intent, z2.e, android.media.AudioDeviceInfo):K2.b");
    }

    public static C0537b c(Context context, C5379e c5379e, AudioDeviceInfo audioDeviceInfo) {
        return b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c5379e, audioDeviceInfo);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ca, code lost:
    
        if (r9 != 5) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair d(androidx.media3.common.b r14, z2.C5379e r15) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.C0537b.d(androidx.media3.common.b, z2.e):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0537b)) {
            return false;
        }
        C0537b c0537b = (C0537b) obj;
        return C2.P.n(this.f8971a, c0537b.f8971a) && this.f8972b == c0537b.f8972b;
    }

    public final int hashCode() {
        return (C2.P.o(this.f8971a) * 31) + this.f8972b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f8972b + ", audioProfiles=" + this.f8971a + "]";
    }
}
