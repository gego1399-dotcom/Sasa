package za;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class d implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final String f59084a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f59085b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f59086c;

    /* renamed from: d, reason: collision with root package name */
    public final String f59087d;

    public d(boolean z5, boolean z6, String str, String str2) {
        this.f59084a = str;
        this.f59085b = z5;
        this.f59086c = z6;
        this.f59087d = str2;
    }

    private final Object readResolve() throws JSONException, ObjectStreamException {
        return new e(this.f59085b, this.f59086c, this.f59084a, this.f59087d);
    }
}
