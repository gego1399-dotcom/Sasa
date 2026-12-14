package dc;

import android.text.TextUtils;
import com.huawei.hms.push.AttributionReporter;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class x1 extends wb.f {

    /* renamed from: a, reason: collision with root package name */
    public String f42295a;

    /* renamed from: b, reason: collision with root package name */
    public String f42296b;

    /* renamed from: c, reason: collision with root package name */
    public String f42297c;

    /* renamed from: d, reason: collision with root package name */
    public String f42298d;

    @Override // wb.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void b(x1 x1Var) {
        if (!TextUtils.isEmpty(this.f42295a)) {
            x1Var.f42295a = this.f42295a;
        }
        if (!TextUtils.isEmpty(this.f42296b)) {
            x1Var.f42296b = this.f42296b;
        }
        if (!TextUtils.isEmpty(this.f42297c)) {
            x1Var.f42297c = this.f42297c;
        }
        if (TextUtils.isEmpty(this.f42298d)) {
            return;
        }
        x1Var.f42298d = this.f42298d;
    }

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("appName", this.f42295a);
        hashMap.put(AttributionReporter.APP_VERSION, this.f42296b);
        hashMap.put("appId", this.f42297c);
        hashMap.put("appInstallerId", this.f42298d);
        return wb.f.a(0, hashMap);
    }
}
