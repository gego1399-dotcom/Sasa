package wc;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Objects;

/* renamed from: wc.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5098a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f57009a;

    /* renamed from: b, reason: collision with root package name */
    public final Status f57010b;

    public C5098a(Object obj, Status status) {
        this.f57009a = obj;
        this.f57010b = status;
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("status", this.f57010b).add("result", this.f57009a).toString();
    }
}
