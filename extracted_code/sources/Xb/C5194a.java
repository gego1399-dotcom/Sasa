package xb;

import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;
import java.util.Map;
import wb.f;

/* renamed from: xb.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5194a {

    /* renamed from: a, reason: collision with root package name */
    public HashMap f57505a;

    public final void a(String str, String str2) {
        Preconditions.checkNotNull(str, "Name should be non-null");
        this.f57505a.put(str, str2);
    }

    public final HashMap b(String str) {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f57505a.entrySet()) {
            String valueOf = String.valueOf(str);
            String valueOf2 = String.valueOf((String) entry.getKey());
            hashMap.put(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), (String) entry.getValue());
        }
        return hashMap;
    }

    public final String toString() {
        return f.a(1, this.f57505a);
    }
}
