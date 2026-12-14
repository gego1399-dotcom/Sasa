package T2;

import Em.X;
import Rh.C;
import android.content.Intent;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.C0;
import bh.C1524b;
import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustThirdPartySharing;
import com.incognia.internal.fVX;
import com.oppwa.mobile.connect.core.nfc.exception.EmvCardParserException;
import com.oppwa.mobile.connect.core.nfc.ui.NfcCardReaderActivity;
import com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayViewModel;
import com.shakebugs.shake.internal.helpers.SpeedyLinearLayoutManager;
import dl.C3056n;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import tc.C4874j;

/* loaded from: classes3.dex */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15560a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15561b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15562c;

    public /* synthetic */ p(int i10, Object obj, Object obj2) {
        this.f15560a = i10;
        this.f15561b = obj;
        this.f15562c = obj2;
    }

    private final void a() {
        ((ActivityHandler) this.f15561b).lambda$trackThirdPartySharing$37((AdjustThirdPartySharing) this.f15562c);
    }

    private final void b() {
        com.google.firebase.messaging.r rVar = (com.google.firebase.messaging.r) this.f15561b;
        C4874j c4874j = (C4874j) this.f15562c;
        try {
            c4874j.b(rVar.a());
        } catch (Exception e10) {
            c4874j.a(e10);
        }
    }

    private final void c() {
        ((NfcCardReaderActivity) this.f15561b).a((EmvCardParserException) this.f15562c);
    }

    private final void d() {
        ((NfcCardReaderActivity) this.f15561b).a((Intent) this.f15562c);
    }

    private final void e() {
        CashAppPayViewModel.a((String) this.f15561b, (CashAppPayViewModel) this.f15562c);
    }

    private final void f() {
        SpeedyLinearLayoutManager.a((SpeedyLinearLayoutManager) this.f15561b, (SpeedyLinearLayoutManager.b) this.f15562c);
    }

    private final void g() {
        ((C4874j) this.f15561b).d((Yd.b) this.f15562c);
    }

    private final void h() {
        fVX.b((Function1) this.f15561b, (fVX) this.f15562c);
    }

    private final void i() {
        X x10 = (X) this.f15561b;
        C1524b c1524b = (C1524b) this.f15562c;
        bh.m mVar = (bh.m) x10.f4419c;
        d1.y yVar = new d1.y(13);
        String str = mVar.f23154b;
        String p10 = C.p("dev.flutter.pigeon.com.talabat.performance.kit.StabilityCallbackApi.onAppUnresponsive", str.length() > 0 ? ".".concat(str) : "");
        new X(mVar.f23153a, p10, (Sh.n) bh.m.f23152c.getValue(), null, 3).p(kotlin.collections.o.h(c1524b), new bh.l(yVar, p10, 0));
    }

    private final void j() {
        ((C3056n) this.f15561b).C((el.c) this.f15562c, Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x043a A[Catch: IllegalArgumentException -> 0x02d3, F -> 0x02d6, TryCatch #1 {IllegalArgumentException -> 0x02d3, blocks: (B:136:0x02b3, B:138:0x02d9, B:140:0x02dd, B:141:0x02e0, B:143:0x02e8, B:145:0x02f0, B:147:0x02fc, B:148:0x02fe, B:150:0x031a, B:152:0x033d, B:154:0x0345, B:155:0x0350, B:157:0x034b, B:158:0x0355, B:160:0x0359, B:162:0x035d, B:165:0x0370, B:167:0x0376, B:169:0x0388, B:172:0x038b, B:175:0x0393, B:176:0x039a, B:177:0x039b, B:179:0x03bb, B:180:0x03be, B:181:0x03c3, B:182:0x03c4, B:185:0x03d2, B:188:0x03dd, B:191:0x03f2, B:192:0x03f9, B:193:0x03fa, B:195:0x0402, B:197:0x0409, B:199:0x0411, B:200:0x0421, B:205:0x0431, B:207:0x043a, B:210:0x044b, B:211:0x0453, B:214:0x0416, B:215:0x041d, B:216:0x0405, B:217:0x0467, B:219:0x046c, B:223:0x0480, B:225:0x0486, B:228:0x0493, B:230:0x049b, B:232:0x04b6), top: B:126:0x02a1 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T2.p.run():void");
    }

    public /* synthetic */ p(Kl.m mVar, byte[] bArr, List list) {
        this.f15560a = 7;
        this.f15561b = mVar;
        this.f15562c = bArr;
    }

    public /* synthetic */ p(C0 c0, View view, Rect rect) {
        this.f15560a = 16;
        this.f15561b = view;
        this.f15562c = rect;
    }
}
