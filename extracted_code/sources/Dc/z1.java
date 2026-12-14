package dc;

import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class z1 extends wb.f {

    /* renamed from: a, reason: collision with root package name */
    public String f42315a;

    /* renamed from: b, reason: collision with root package name */
    public int f42316b;

    /* renamed from: c, reason: collision with root package name */
    public int f42317c;

    @Override // wb.f
    public final /* synthetic */ void b(wb.f fVar) {
        z1 z1Var = (z1) fVar;
        int i10 = this.f42316b;
        if (i10 != 0) {
            z1Var.f42316b = i10;
        }
        int i11 = this.f42317c;
        if (i11 != 0) {
            z1Var.f42317c = i11;
        }
        if (TextUtils.isEmpty(this.f42315a)) {
            return;
        }
        z1Var.f42315a = this.f42315a;
    }

    public final String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("language", this.f42315a);
        hashMap.put("screenColors", 0);
        hashMap.put("screenWidth", Integer.valueOf(this.f42316b));
        hashMap.put("screenHeight", Integer.valueOf(this.f42317c));
        hashMap.put("viewportWidth", 0);
        hashMap.put("viewportHeight", 0);
        return wb.f.a(0, hashMap);
    }
}
