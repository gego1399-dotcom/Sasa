package M0;

import android.view.MotionEvent;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import com.adjust.sdk.network.ErrorCodes;
import kotlin.jvm.functions.Function1;
import t0.InterfaceC4837r;
import z0.C5364b;

/* loaded from: classes3.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static final C0582a f10022a = new C0582a(1000);

    /* renamed from: b, reason: collision with root package name */
    public static final C0582a f10023b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0582a f10024c;

    /* renamed from: d, reason: collision with root package name */
    public static final StackTraceElement[] f10025d;

    static {
        new C0582a(ErrorCodes.IO_EXCEPTION);
        f10023b = new C0582a(1008);
        f10024c = new C0582a(1002);
        f10025d = new StackTraceElement[0];
    }

    public static final boolean a(w wVar) {
        return !wVar.f10033h && wVar.f10029d;
    }

    public static final boolean b(w wVar) {
        return (wVar.b() || !wVar.f10033h || wVar.f10029d) ? false : true;
    }

    public static final boolean c(w wVar) {
        return wVar.f10033h && !wVar.f10029d;
    }

    public static final boolean d(long j10, long j11) {
        return j10 == j11;
    }

    public static final boolean e(w wVar, long j10, long j11) {
        int i10 = wVar.f10034i == 1 ? 1 : 0;
        long j12 = wVar.f10028c;
        float intBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j12 & 4294967295L));
        float f6 = i10;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j11 >> 32)) * f6;
        float f10 = ((int) (j10 >> 32)) + intBitsToFloat3;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j11 & 4294967295L)) * f6;
        return (intBitsToFloat > f10) | (intBitsToFloat < (-intBitsToFloat3)) | (intBitsToFloat2 < (-intBitsToFloat4)) | (intBitsToFloat2 > ((int) (j10 & 4294967295L)) + intBitsToFloat4);
    }

    public static InterfaceC4837r f(InterfaceC4837r interfaceC4837r, C0582a c0582a) {
        return interfaceC4837r.d(new PointerHoverIconModifierElement(c0582a));
    }

    public static final long g(w wVar, boolean z5) {
        long e10 = C5364b.e(wVar.f10028c, wVar.f10032g);
        if (z5 || !wVar.b()) {
            return e10;
        }
        return 0L;
    }

    public static final void h(C0596o c0596o, long j10, Function1 function1, boolean z5) {
        R6.p pVar = c0596o.f10012b;
        MotionEvent motionEvent = pVar != null ? (MotionEvent) ((io.sentry.internal.debugmeta.b) pVar.f13782d).f49153c : null;
        if (motionEvent == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
        }
        int action = motionEvent.getAction();
        if (z5) {
            motionEvent.setAction(3);
        }
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        motionEvent.offsetLocation(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
        function1.invoke(motionEvent);
        motionEvent.offsetLocation(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
        motionEvent.setAction(action);
    }
}
