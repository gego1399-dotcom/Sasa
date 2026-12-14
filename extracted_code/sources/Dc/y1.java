package dc;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.sentry.protocol.User;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class y1 extends wb.f {

    /* renamed from: a, reason: collision with root package name */
    public String f42301a;

    /* renamed from: b, reason: collision with root package name */
    public String f42302b;

    /* renamed from: c, reason: collision with root package name */
    public String f42303c;

    /* renamed from: d, reason: collision with root package name */
    public String f42304d;

    /* renamed from: e, reason: collision with root package name */
    public String f42305e;

    /* renamed from: f, reason: collision with root package name */
    public String f42306f;

    /* renamed from: g, reason: collision with root package name */
    public String f42307g;

    /* renamed from: h, reason: collision with root package name */
    public String f42308h;

    /* renamed from: i, reason: collision with root package name */
    public String f42309i;

    /* renamed from: j, reason: collision with root package name */
    public String f42310j;

    @Override // wb.f
    public final /* synthetic */ void b(wb.f fVar) {
        y1 y1Var = (y1) fVar;
        if (!TextUtils.isEmpty(this.f42301a)) {
            y1Var.f42301a = this.f42301a;
        }
        if (!TextUtils.isEmpty(this.f42302b)) {
            y1Var.f42302b = this.f42302b;
        }
        if (!TextUtils.isEmpty(this.f42303c)) {
            y1Var.f42303c = this.f42303c;
        }
        if (!TextUtils.isEmpty(this.f42304d)) {
            y1Var.f42304d = this.f42304d;
        }
        if (!TextUtils.isEmpty(this.f42305e)) {
            y1Var.f42305e = this.f42305e;
        }
        if (!TextUtils.isEmpty(this.f42306f)) {
            y1Var.f42306f = this.f42306f;
        }
        if (!TextUtils.isEmpty(this.f42307g)) {
            y1Var.f42307g = this.f42307g;
        }
        if (!TextUtils.isEmpty(this.f42308h)) {
            y1Var.f42308h = this.f42308h;
        }
        if (!TextUtils.isEmpty(this.f42309i)) {
            y1Var.f42309i = this.f42309i;
        }
        if (TextUtils.isEmpty(this.f42310j)) {
            return;
        }
        y1Var.f42310j = this.f42310j;
    }

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("name", this.f42301a);
        hashMap.put("source", this.f42302b);
        hashMap.put(Constants.MEDIUM, this.f42303c);
        hashMap.put("keyword", this.f42304d);
        hashMap.put(RemoteMessageConst.Notification.CONTENT, this.f42305e);
        hashMap.put(User.JsonKeys.ID, this.f42306f);
        hashMap.put("adNetworkId", this.f42307g);
        hashMap.put("gclid", this.f42308h);
        hashMap.put("dclid", this.f42309i);
        hashMap.put("aclid", this.f42310j);
        return wb.f.a(0, hashMap);
    }
}
