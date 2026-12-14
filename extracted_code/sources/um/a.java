package um;

import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes4.dex */
public abstract class a implements h {

    /* renamed from: a, reason: collision with root package name */
    public final String f56476a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f56477b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public HashMap f56478c = new HashMap();

    public a(String str) {
        this.f56476a = str;
    }

    public final long a() {
        long j10 = 0;
        for (long j11 : E1()) {
            j10 += j11;
        }
        return j10;
    }

    @Override // um.h
    public String getName() {
        return this.f56476a;
    }
}
