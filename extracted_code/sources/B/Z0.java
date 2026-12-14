package B;

import Wk.AbstractC1043d;
import a.AbstractC1046a;
import android.os.WorkSource;
import com.google.android.gms.location.CurrentLocationRequest;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import uc.C4920c;

/* loaded from: classes3.dex */
public final class Z0 implements T0, Nj.a {

    /* renamed from: a, reason: collision with root package name */
    public int f1104a;

    public Z0(int i10) {
        switch (i10) {
            case 5:
                this.f1104a = 3;
                break;
            default:
                this.f1104a = 102;
                break;
        }
    }

    public CurrentLocationRequest c() {
        return new CurrentLocationRequest(10000L, 0, this.f1104a, Long.MAX_VALUE, false, 0, new WorkSource(null), null);
    }

    public C4920c d() {
        return new C4920c(this);
    }

    public int e() {
        return this.f1104a;
    }

    public void f(int i10) {
        if (i10 != 0) {
            if (i10 == 0) {
                i10 = 0;
            } else if (i10 != 2 && i10 != 1 && i10 != 23 && i10 != 3) {
                Locale locale = Locale.US;
                throw new IllegalArgumentException(j0.f.f(i10, "Invalid environment value "));
            }
        }
        this.f1104a = i10;
    }

    @Override // B.T0
    public int g() {
        return this.f1104a;
    }

    @Override // Nj.a
    public Object getValue(Object obj, Rj.x property) {
        AbstractC1043d thisRef = (AbstractC1043d) obj;
        Intrinsics.d(thisRef, "thisRef");
        Intrinsics.d(property, "property");
        return thisRef.f18049a.get(this.f1104a);
    }

    public void h(int i10) {
        AbstractC1046a.W(i10);
        this.f1104a = i10;
    }

    @Override // B.T0
    public int l() {
        return 0;
    }

    @Override // B.R0
    public AbstractC0159s p(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return abstractC0159s3;
    }

    @Override // B.R0
    public AbstractC0159s s(long j10, AbstractC0159s abstractC0159s, AbstractC0159s abstractC0159s2, AbstractC0159s abstractC0159s3) {
        return j10 < ((long) this.f1104a) * 1000000 ? abstractC0159s : abstractC0159s2;
    }
}
