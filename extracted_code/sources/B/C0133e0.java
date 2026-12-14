package B;

import P.C0652a0;
import android.content.Context;
import androidx.room.C1406k;
import androidx.work.CoroutineWorker;
import com.google.android.recaptcha.internal.C2378a4;
import com.google.android.recaptcha.internal.C2449i3;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import com.shakebugs.shake.internal.C2744h;
import com.shakebugs.shake.internal.C2749i0;
import com.shakebugs.shake.internal.C2752j;
import com.shakebugs.shake.internal.C2757k0;
import com.shakebugs.shake.internal.C2806x1;
import com.shakebugs.shake.internal.c3;
import com.shakebugs.shake.internal.e6;
import com.shakebugs.shake.internal.g8;
import com.shakebugs.shake.internal.i3;
import com.shakebugs.shake.internal.y3;
import com.shakebugs.shake.internal.z4;
import d4.C2862a;
import de.C2959j;
import h1.C3524c;
import io.ktor.utils.io.InterfaceC3796t;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: B.e0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0133e0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1168j;

    /* renamed from: k, reason: collision with root package name */
    public int f1169k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1170l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0133e0(Object obj, int i10, Continuation continuation, int i11) {
        super(2, continuation);
        this.f1168j = i11;
        this.f1170l = obj;
        this.f1169k = i10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f1168j) {
            case 0:
                return new C0133e0((C0143j0) this.f1170l, continuation, 0);
            case 1:
                return new C0133e0((D.E) this.f1170l, continuation, 1);
            case 2:
                return new C0133e0((D.K) this.f1170l, continuation, 2);
            case 3:
                return new C0133e0((D.d0) this.f1170l, continuation, 3);
            case 4:
                return new C0133e0((K.s) this.f1170l, this.f1169k, continuation, 4);
            case 5:
                return new C0133e0((Y.i) this.f1170l, continuation, 5);
            case 6:
                return new C0133e0((M0.O) this.f1170l, continuation, 6);
            case 7:
                return new C0133e0((CoroutineWorker) this.f1170l, continuation, 7);
            case 8:
                return new C0133e0((Y.f) this.f1170l, continuation, 8);
            case 9:
                return new C0133e0((C0652a0) this.f1170l, continuation, 9);
            case 10:
                return new C0133e0((Context) this.f1170l, continuation, 10);
            case 11:
                return new C0133e0((InterfaceC3796t) this.f1170l, continuation, 11);
            case 12:
                return new C0133e0((Ti.c) this.f1170l, this.f1169k, continuation, 12);
            case 13:
                return new C0133e0((C2959j) this.f1170l, continuation, 13);
            case 14:
                return new C0133e0((C1406k) this.f1170l, continuation, 14);
            case 15:
                return new C0133e0((C2449i3) this.f1170l, continuation, 15);
            case 16:
                return new C0133e0((C2378a4) this.f1170l, continuation, 16);
            case 17:
                return new C0133e0((c3) this.f1170l, continuation, 17);
            case 18:
                return new C0133e0((e6) this.f1170l, continuation, 18);
            case 19:
                return new C0133e0((g8) this.f1170l, continuation, 19);
            case 20:
                return new C0133e0((C2744h) this.f1170l, continuation, 20);
            case 21:
                return new C0133e0((C2749i0) this.f1170l, continuation, 21);
            case 22:
                return new C0133e0((i3) this.f1170l, continuation, 22);
            case 23:
                return new C0133e0((C2752j) this.f1170l, continuation, 23);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new C0133e0((C2757k0) this.f1170l, continuation, 24);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new C0133e0((C2806x1) this.f1170l, continuation, 25);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return new C0133e0((y3) this.f1170l, continuation, 26);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new C0133e0((z4) this.f1170l, continuation, 27);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return new C0133e0((C2862a) this.f1170l, continuation, 28);
            default:
                return new C0133e0((C3524c) this.f1170l, continuation, 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1168j) {
            case 13:
                break;
        }
        return ((C0133e0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0634  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:358:0x0632 -> B:352:0x0623). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:360:0x064e -> B:350:0x0651). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 1830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0133e0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0133e0(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1168j = i10;
        this.f1170l = obj;
    }
}
