package za;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* renamed from: za.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5409a implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final String f59077a;

    /* renamed from: b, reason: collision with root package name */
    public final String f59078b;

    public C5409a(String str, String str2) {
        this.f59077a = str;
        this.f59078b = str2;
    }

    private final Object readResolve() throws ObjectStreamException {
        return new C5410b(this.f59077a, this.f59078b);
    }
}
