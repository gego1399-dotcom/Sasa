package F3;

import C2.P;
import dc.C2912h0;
import k3.o;
import k3.r;
import k3.s;
import k3.y;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c implements h {

    /* renamed from: a, reason: collision with root package name */
    public long f4903a;

    /* renamed from: b, reason: collision with root package name */
    public long f4904b;

    /* renamed from: c, reason: collision with root package name */
    public Object f4905c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4906d;

    public c(String str) {
        JSONObject jSONObject = new JSONObject(str);
        JSONArray jSONArray = jSONObject.getJSONArray("upgrades");
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = jSONArray.getString(i10);
        }
        this.f4905c = jSONObject.getString("sid");
        this.f4906d = strArr;
        this.f4903a = jSONObject.getLong("pingInterval");
        this.f4904b = jSONObject.getLong("pingTimeout");
    }

    @Override // F3.h
    public long f(o oVar) {
        long j10 = this.f4904b;
        if (j10 < 0) {
            return -1L;
        }
        long j11 = -(j10 + 2);
        this.f4904b = -1L;
        return j11;
    }

    @Override // F3.h
    public y m() {
        P4.y.x(this.f4903a != -1);
        return new r((s) this.f4905c, this.f4903a, 0);
    }

    @Override // F3.h
    public void p(long j10) {
        long[] jArr = (long[]) ((C2912h0) this.f4906d).f42119b;
        this.f4904b = jArr[P.f(jArr, j10, true)];
    }
}
