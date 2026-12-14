package xb;

import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;
import wb.f;

/* renamed from: xb.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5195b {

    /* renamed from: a, reason: collision with root package name */
    public HashMap f57506a;

    public final void a(String str, String str2) {
        Preconditions.checkNotNull(str, "Name should be non-null");
        this.f57506a.put(str, str2);
    }

    public final String toString() {
        return f.a(1, this.f57506a);
    }
}
