package defpackage;

import com.braze.requests.b;
import com.braze.requests.d;
import com.braze.requests.f;
import com.braze.requests.framework.g;
import com.braze.storage.f1;
import com.braze.storage.h0;
import com.braze.storage.k2;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23248a;

    public /* synthetic */ c(int i10) {
        this.f23248a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f23248a) {
            case 0:
                return new g(0);
            case 1:
                return b.d();
            case 2:
                return d.b();
            case 3:
                return d.d();
            case 4:
                return f.d();
            case 5:
                return f.l();
            case 6:
                return f.m();
            case 7:
                return new g(1);
            case 8:
                return com.braze.requests.framework.d.a();
            case 9:
                return com.braze.requests.framework.d.b();
            case 10:
                return com.braze.requests.framework.d.c();
            case 11:
                return g.j();
            case 12:
                return g.e();
            case 13:
                return g.f();
            case 14:
                return g.b();
            case 15:
                return new g(2);
            case 16:
                return new g(3);
            case 17:
                return Unit.INSTANCE;
            case 18:
                return Boolean.TRUE;
            case 19:
                return com.braze.storage.b.b();
            case 20:
                return f1.a();
            case 21:
                return f1.b();
            case 22:
                return h0.a();
            case 23:
                return h0.b();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return k2.R();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return k2.N();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return k2.O();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return k2.P();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return k2.S();
            default:
                return k2.h();
        }
    }
}
