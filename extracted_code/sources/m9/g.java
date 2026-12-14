package m9;

import android.net.Uri;
import com.checkout.components.interfaces.model.CallbackResult;
import com.checkout.components.interfaces.model.CardMetadata;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p9.C4574h;
import p9.C4575i;
import p9.InterfaceC4576j;
import s9.C4793b;
import s9.C4794c;
import u8.C4910c;
import xj.C5222f;

/* loaded from: classes3.dex */
public final class g implements P8.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51723a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f51724b;

    public g(K8.c logger) {
        Intrinsics.d(logger, "logger");
        this.f51724b = logger;
    }

    @Override // P8.b
    public final Object a(Object obj) {
        Object m66constructorimpl;
        switch (this.f51723a) {
            case 0:
                return b((C4219e) obj);
            default:
                String data = (String) obj;
                Intrinsics.d(data, "data");
                if (StringsKt.w1(data, "cko-redirect-reason=success", false)) {
                    return C4794c.f54860a;
                }
                if (!StringsKt.w1(data, "cko-redirect-reason=failure", false)) {
                    return null;
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    m66constructorimpl = Result.m66constructorimpl(Uri.parse(data).getQueryParameter("cko-decline-reason"));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m69exceptionOrNullimpl(m66constructorimpl) != null) {
                    ((C4910c) ((K8.c) this.f51724b)).h("Failed to parse cko-decline-reason", "redirect_decline_reason_parse_failed", "url=".concat(data), null);
                }
                return new C4793b((String) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl));
        }
    }

    public f b(C4219e data) {
        CardMetadata cardMetadata;
        CardMetadata cardMetadata2;
        Intrinsics.d(data, "data");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C5222f c5222f = new C5222f();
        for (StoredCardInstrument storedCardInstrument : data.f51716b) {
            String instrumentReference = storedCardInstrument.getInstrumentReference();
            if (instrumentReference != null && linkedHashSet.add(instrumentReference) && (cardMetadata2 = (CardMetadata) ((P9.m) this.f51724b).a(storedCardInstrument)) != null) {
                c5222f.put(instrumentReference, cardMetadata2);
            }
        }
        C5222f b7 = c5222f.b();
        LinkedHashMap A9 = y.A(data.f51717c);
        String str = data.f51715a;
        InterfaceC4576j c4575i = new C4575i(str);
        boolean z5 = false;
        while (!A9.containsKey(str) && (cardMetadata = (CardMetadata) b7.get(str)) != null) {
            CallbackResult callbackResult = (CallbackResult) data.f51718d.invoke(cardMetadata);
            if (!(callbackResult instanceof CallbackResult.Rejected)) {
                break;
            }
            A9.put(str, ((CallbackResult.Rejected) callbackResult).getErrorMessage());
            str = (String) data.f51719e.invoke(A9);
            z5 = true;
            if (str == null || A9.containsKey(str)) {
                c4575i = C4574h.f53945a;
                break;
            }
            c4575i = new C4575i(str);
        }
        return new f(y.y(A9), c4575i, z5);
    }

    public g(P9.m mVar) {
        this.f51724b = mVar;
    }
}
